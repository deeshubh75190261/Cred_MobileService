package com.credentek.fantailp.commonagentservice;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpSession;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.tools.ant.DirectoryScanner;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import com.credentek.fantailp.common.Files;
import com.credentek.fantailp.common.SecureFileVault;
import com.credentek.fantailp.common.SendDownloadLinkOnEmail;
import com.credentek.fantailp.common.Sequence;
import com.credentek.fantailp.common.Utils;
import com.credentek.fantailp.common.WebResponse;
import com.credentek.fantailp.commonagentdao.FileTransferDao;
import com.credentek.fantailp.commonagentdao.SecureFileVaultDao;
import com.credentek.fantailp.entity.Com_Alert_Template_Mst;
import com.credentek.fantailp.entity.Ftp_Wbp_File_Dtl;
import com.credentek.fantailp.entity.Ftp_Webportal_File_Upload_Dtl;
import com.credentek.fantailp.model.CommonRequestModel;


@Service
public class SendDownloadByAPIServiceImpl implements SendDownloadByAPIService {

	protected Logger log = LogManager.getLogger(SendDownloadByAPIServiceImpl.class);

	@Autowired
	private ServletContext servletContext;

	@Autowired
	private Environment env;

	@Autowired
	private SecureFileVaultDao secureFileVaultDao;

	@Autowired
	private FileTransferDao fileTransferDao;

	@Override
	public String sendDownloadByAPI(CommonRequestModel commonRequestModel) {
		log.info("Inside SendDownloadByAPIServiceImpl's sendDownloadByAPI: ");
		Map<String, Object> responseMap = new HashMap<>();
		String response = null;
		WebResponse l_webObj = new WebResponse();
		SecureFileVault secureFileVault = new SecureFileVault();

		StringBuffer folderName = new StringBuffer(Integer.toHexString(this.hashCode()) + new Date().getTime());
		List<Files> files = new ArrayList<>();
		String allFiles = "";
		String slashChar = "";
		String toEmail = "";
		String fromEmail = "";
		String l_result = "";
		String dwnldLink = "";
		String messageBody = "";
		String imgExt = "";
		int size = 0;
		int totalSize = 0;
		String l_password = "";
		String l_emailMsg = "";
		String fileName = "";
		String mobNo = "";
		String secureVaultIP = env.getProperty("vaultIP");

		String l_password_Flag = "";
		String l_compressedFileFlag = "N";
		String l_compressFileName = "";
		String l_tempcontent = "";
		String l_tempfileName = "";
		String l_emailTemplateText = "";
		String l_emailSubjectText = "";
		String l_tagData[] = new String[5];
		boolean l_recFound;
		char l_doNotSendEmail = ' ';
		StringBuffer sb2 = new StringBuffer();
		String l_tempuploadedFilePath = "";
		String uploadedFilePath = "";

		String os = System.getProperty("os.name").toUpperCase();
		if (os.contains("WINDOW") == true) {
			slashChar = "\\";
		} else {
			slashChar = "/";
		}

		try {
			secureFileVault.setSecureVaultIp(secureVaultIP);
			secureFileVault = secureFileVaultDao.getSecureVaultFileUploadPath(secureFileVault);
			if (l_webObj.getM_errCode() == "1009") {
				log.info("Error Message ::" + l_webObj.getM_errMsg());
				if (l_webObj.getM_data() == null) {
					l_webObj.setM_data("FAILED");
				}
				responseMap.put("m_errMsg", l_webObj.getM_errMsg());
				responseMap.put("m_errCode", l_webObj.getM_errCode());
				responseMap.put("m_stTime", l_webObj.getM_stTime());
				responseMap.put("m_endTime", l_webObj.getM_endTime());
				responseMap.put("m_data", l_webObj.getM_data());
				response = responseMap.toString();
			} else {
				if (commonRequestModel != null) {
					toEmail = commonRequestModel.getToEmail();
					fromEmail = commonRequestModel.getFromEmail();
					l_emailMsg = commonRequestModel.getEmailMsg();
					l_emailMsg = l_emailMsg.replaceAll("[\\\t|\\\n|\\\r|\\' ']", "");
					mobNo = commonRequestModel.getMobileNo();
					files = commonRequestModel.getFiles();
					l_password_Flag = commonRequestModel.getFilePasswordFlag();
					l_password = commonRequestModel.getFilePassword();
					l_compressedFileFlag = commonRequestModel.getCompressedFileFlag();
					l_compressFileName = commonRequestModel.getCompressedFileName();
					secureFileVault.setSenderEmailId(fromEmail);
					secureFileVault.setMobileNo(mobNo);
					secureFileVault.setToEmail(toEmail);

					if ("Y".equals(l_password_Flag) && "".equals(l_password) && !"".equals(mobNo)) {
						String messageTEXT = "";
						String type = "txt";
						String user = secureFileVaultDao.getSMSUserName();
						String apikey = secureFileVaultDao.getSMSAPIKey();
						String senderid = secureFileVaultDao.getSMSSenderName();
						l_password = generatePass(mobNo);
						secureFileVault.setPasswordFlag(l_password_Flag);
						secureFileVault.setFilePassword(l_password);
						messageTEXT = "Please use OTP " + l_password + " to download the files from Secure Vault link";

						secureFileVaultDao.connectSMSGateway(user, apikey, mobNo, senderid, messageTEXT, type);
					}
				}
			}
			l_tempuploadedFilePath = secureFileVault.getSecureVaultPath() + slashChar + "TEMP" + slashChar;
			File f = new File(l_tempuploadedFilePath);
			if (!f.exists()) {
				log.warn("Temp Directory not exists!! Hence creating the directory!!");
				f.mkdir();
			}

			f = null;

			for (int i = 0; i < files.size(); i++) {
				Files fileDtls = files.get(i);
				if (fileDtls != null) {
					l_tempcontent = fileDtls.getFileContent();
					l_tempfileName = fileDtls.getFileName();
					try {
						FileWriter fw = new FileWriter(l_tempuploadedFilePath + slashChar + l_tempfileName);
						if ("fantailp.p12".equals(l_tempfileName)) {
							final FileOutputStream stream = new FileOutputStream(
									l_tempuploadedFilePath + l_tempfileName);
							String key_passwd = Utils.safeString(l_tempcontent.split("\\::")[0]);
							StringBuffer sb = new StringBuffer();
							byte[] secKey = key_passwd.getBytes(StandardCharsets.ISO_8859_1);
							for (byte b : secKey) {
								sb.append(String.format("%2x", b & 0xff));

							}
							key_passwd = sb.toString();
						} else {
							fw.write(l_tempcontent);
							fw.close();
						}
					} catch (Exception e) {
						log.error("error in writing file");
					}
					f = new File(l_tempuploadedFilePath + slashChar + l_tempfileName);
					size = (int) f.length();
					totalSize = totalSize + size;
					allFiles += l_tempfileName + "," + size + ",";
					secureFileVault.setTotalfileSize1(String.valueOf(totalSize));
				}
			}
			uploadedFilePath = secureFileVault.getSecureVaultPath() + slashChar + folderName + slashChar;
			DirectoryScanner scanner = new DirectoryScanner();
			String wildcard[] = { "*.*" };
			if (wildcard.length == 1) {
				scanner.setIncludes(wildcard);
			} else {
				scanner.setIncludes(wildcard);
			}
			scanner.setBasedir(l_tempuploadedFilePath);
			scanner.setCaseSensitive(false);
			scanner.scan();
			String[] includedFiles = scanner.getIncludedFiles();
			if (!"".equals(l_compressedFileFlag) && "Y".equals(l_compressedFileFlag)) {
				File dir = new File(l_tempuploadedFilePath);
				String zipName = l_compressFileName;
				String zipDirName = l_tempuploadedFilePath + l_compressFileName;
				zipDirectory(dir, zipDirName);
				f = new File(zipDirName);
				totalSize = (int) f.length();
				size = totalSize;
				File destdir = new File(uploadedFilePath);
				try {
					FileUtils.moveToDirectory(f, destdir, true);
				} catch (IOException e) {
					log.error("DEST Path not Exists ");
				}

				allFiles = zipName + "," + size;

				if (f.exists()) {
					f.delete();
					f = null;
				}
				if (destdir.exists()) {
					destdir.delete();
					destdir = null;
				}
			} else {
				for (int j = 0; j < includedFiles.length; j++) {
					f = new File(l_tempuploadedFilePath + includedFiles[j]);
					File destdir = new File(uploadedFilePath);
					FileUtils.moveToDirectory(f, destdir, true);
				}
			}

			// Delete the temp files
			for (int j = 0; j < includedFiles.length; j++) {
				File listFile = new File(l_tempuploadedFilePath + includedFiles[j]);

				if (!listFile.delete()) {
					log.error("Unable to delete file: " + listFile);
				}
			}

			if (response != null && !"".equals(response)) {
				String l_functionCode = "SU";
				String l_eventID = "EXP-803";
				String l_module = "FANTAILP";
				Com_Alert_Template_Mst com_alert_temp_mst3 = new Com_Alert_Template_Mst();
				l_recFound = secureFileVaultDao.getEmailTemplateText("1", l_module, l_functionCode, l_eventID,
						com_alert_temp_mst3);
				if (l_recFound) {
					l_doNotSendEmail = com_alert_temp_mst3.getDO_NOT_SEND_EMAIL().charAt(0);
					l_emailTemplateText = com_alert_temp_mst3.getEMAIL_TEMPLATE_TEXT();
					l_emailSubjectText = com_alert_temp_mst3.getEMAIL_SUBJECT_TEXT();
				}
				if ((l_recFound == true) && (l_doNotSendEmail == 'N')) {
					String l_arr[] = allFiles.split(",");
					for (int i = 0; i < l_arr.length; i = i + 2) {
						size = Integer.parseInt(l_arr[i + 1]);
						totalSize = totalSize + size;
						fileName = l_arr[i];
						imgExt = fileName.split("\\.")[fileName.split("\\.").length - 1];
						sb2.append("<tr><td style=\"border: 1px solid #e91e63; text-align:center;\">");
						switch (imgExt.toUpperCase()) {
						case "PNG":
							try {
								imgExt = "jpg";
								break;
							} catch (Exception e) {
								log.error("Exception::", e);
							}
						case "JPEG":
							try {
								imgExt = "jpg";
								break;
							} catch (Exception e) {
								log.error("", e);
							}
						case "JPG":
							try {
								imgExt = "jpg";
								break;
							} catch (Exception e) {
								log.error("", e);
							}
						case "EXE":
							try {
								imgExt = "zip";
								break;
							} catch (Exception e) {
								log.error("Exception::", e);
							}
						case "TXT":
							try {
								imgExt = "txt";
								break;
							} catch (Exception e) {
								log.error("Exception::", e);
							}
						case "TEXT":
							try {
								imgExt = "txt";
								break;
							} catch (Exception e) {
								log.error("Exception:: ", e);
							}
						case "CSV":
							try {
								imgExt = "xls";
								break;
							} catch (Exception e) {
								log.error("Exception::", e);
							}
						case "XLS":
							try {
								imgExt = "xls";
								break;
							} catch (Exception e) {
								log.error("Exception::", e);
							}
						case "XLSX":
							try {
								imgExt = "xls";
								break;
							} catch (Exception e) {
								log.error("Exception::", e);
							}
						case "ZIP":
							try {
								imgExt = "zip";
								break;
							} catch (Exception e) {
								log.error("Exception::", e);
							}
						case "PDF":
							try {
								imgExt = "pdf";
								break;
							} catch (Exception e) {
								log.error("Exception::", e);
							}
						case "JAR":
							try {
								imgExt = "zip";
								break;
							} catch (Exception e) {
								log.error("Exception::", e);
							}
						case "WAR":
							try {
								imgExt = "zip";
								break;
							} catch (Exception e) {
								log.error("Exception::", e);
							}
						default:
							log.info("In Default case ");
							imgExt = "txt";
							break;
						}
						sb2.append(
								"<div style=\"float:left;height:30px;\"><img height=\"30px\" src=\"https://www.credentek.com/images/reimg/"
										+ imgExt + ".png\" /> </div>");
						sb2.append("<div style=\"float:left;height:30px;vertical-align: middle; line-height:30px;\">"
								+ fileName + "</div>");
						sb2.append("</td><td style=\"border: 1px solid #e91e63;text-align: center;\">" + size
								+ "</td></tr>");
					}
					log.info(totalSize);
					double allFileSizeMB = (totalSize / 1024 * 1024);
					String dbFileSizeLmt = fileTransferDao.getFileSizeLimit("secureFileVault");
					double FileSizeLmt = Double.parseDouble(dbFileSizeLmt);
					if (FileSizeLmt <= allFileSizeMB / (1024 * 1024)) {
						log.info("File Size Limit Exceeded");
						response = "fileSize|File size limit exceeded, maximum " + dbFileSizeLmt + "MB size is allowed";
						// return response;
					}
					secureFileVault.setSecureVaultIp(secureVaultIP);
					uploadedFilePath = secureFileVault.getSecureVaultPath() + "/" + folderName + "/";
					saveUploadFileDtl(allFiles, uploadedFilePath, folderName.toString(),
							secureFileVault.getPasswordFlag(), secureFileVault.getFilePassword(), secureFileVault);
					String USERNAME = secureFileVaultDao.getSMTPUserName();
					String PASSWORD = secureFileVaultDao.getSMTPPassword();
					String smtpSenderName = secureFileVaultDao.getSenderEamilName();
					if (isValid(toEmail)) {
						// log.info("Valid email id");
					} else {
						l_webObj.setM_errCode("1");
						l_webObj.setM_errMsg("error" + "toEmail");
						// return "SUCCESS";
					}
					if (mobNo.matches(".*[a-z].*") || mobNo.matches(".*[A-Z].*")) {
						l_webObj.setM_errCode("1");
						l_webObj.setM_errMsg("error" + " Mob. no.");
						// return "SUCCESS";
					}
					if (fileName.equals("") || "".equals(fileName)) {
						l_webObj.setM_errCode("1");
						l_webObj.setM_errMsg("error" + " Please attach file");
						// return "SUCCESS";
					}
					if (l_emailMsg != null || !"".equals(l_emailMsg)) {
						messageBody = l_emailMsg;
					}
					secureFileVault.setFolderName(folderName.toString());
					if (secureFileVault.getFilePassword() != null
							&& !"".equals(secureFileVault.getFilePassword().trim())) {
						boolean updatePasswordStatus = secureFileVaultDao.updatePassword(
								encrypt(secureFileVault.getFolderName(), secureFileVault.getFilePassword()),
								secureFileVault.getPasswordFlag(), secureFileVault.getFolderName());
					}
					dwnldLink = env.getProperty("warServerPath") + "/" + servletContext.getServletContextName()
							+ "/secureFileVaultDownload.action?id=" + "" + folderName;
					l_tagData[0] = fromEmail;
					l_tagData[1] = messageBody;
					l_tagData[2] = "Download link is valid for next 7 days.";
					l_tagData[3] = dwnldLink;
					l_tagData[4] = sb2.toString();

					String l_tagName = "";
					for (int i = 0; i < 5; i++) {
						if (l_tagData[i] != null && l_tagData[i].length() > 0 && i != 11) {
							l_tagName = "Val_" + i;
							l_emailSubjectText = l_emailSubjectText.replaceAll(l_tagName,
									java.util.regex.Matcher.quoteReplacement(l_tagData[i]));

							l_emailTemplateText = l_emailTemplateText.replaceAll(l_tagName,
									java.util.regex.Matcher.quoteReplacement(l_tagData[i]));
						}
					}

					JSONObject json = new JSONObject();
					json.put("SMTP_HOST", commonRequestModel.getSmtpHost());
					json.put("SMTP_AUTH", commonRequestModel.getSmtpAuth());
					json.put("SMTP_TLS_ENABLED", commonRequestModel.getSmtpTlsEnabled());
					json.put("SMTP_PORT", commonRequestModel.getSmtpPort());
					l_result = SendDownloadLinkOnEmail.sendEmail(toEmail, smtpSenderName, USERNAME, PASSWORD, "",
							l_emailSubjectText, l_emailTemplateText, json);
				}
				log.info("l_result " + l_result);
				if ("success".equalsIgnoreCase(l_result)) {
					response = "SUCCESS";

				} else {
					response = "ERROR " + l_result;
				}
			}

		} catch (Exception ex) {
			log.info("Exception : Inside ZipDirectoryServiceImpl's zipDirectory: ", ex);
		}

		return response;
	}

	public String encrypt(String folderName, String filePassword) {
		String stext = rightPad(filePassword, 16, (char) 0);
		String skey = rightPad(folderName, 16, (char) 0);
		String encryptedText = "";
		String temp = "";
		String temp1 = "";

		int i = 0, j = 0, t = 0, a = 0, b = 0;

		for (; j < 16; j++) {
			i = asciiVal(stext.substring(j, j + 1)) + asciiVal(skey.substring(j, j + 1)); // combination of
			// ascii value of
			// encrypted char &
			// key char
			i = i % 126;
			temp = temp + (char) i;
			// log.info("temp : "+temp+" i: "+i);
		}

		for (i = 0; i < 16; i++) {
			t = asciiVal(temp.substring(i, i + 1));
			a = t % 16;
			b = (t - a) / 16;
			// log.info("b: "+b);
			if (b < 10) {
				temp1 = String.valueOf((char) (b + 48));
			} else {
				temp1 = String.valueOf((char) (b - 10 + 65));

			}
			// log.info("temp1: "+temp1+"a: "+a);
			if (a < 10) {
				temp1 = temp1 + (char) (a + 48);

				// log.info("temp1: "+temp1);

			} else {
				temp1 = temp1 + (char) (a - 10 + 65);
			}
			// log.info("temp1: "+a);
			encryptedText = encryptedText + temp1;
		}
		// log.info("Encrypted form of string: "+encryptedText);
		return encryptedText;
	}

	// Right padding with padchar upto size
	private static String rightPad(String str, int size, char padChar) {
		if (str == null) {
			return null;
		}
		int pads = size - str.length();
		if (pads <= 0) {
			return str; // returns original String when possible
		}
		if (pads > size) {
			return rightPad(str, size, padChar);
		}
		return str.concat(padding(pads, padChar));
	}

	// repetation of padchar
	private static String padding(int repeat, char padChar) throws IndexOutOfBoundsException {
		if (repeat < 0) {
			throw new IndexOutOfBoundsException("Cannot pad a negative amount: " + repeat);
		}
		final char[] buf = new char[repeat];
		for (int i = 0; i < buf.length; i++) {
			buf[i] = padChar;
		}
		return new String(buf);
	}

	private String generatePass(String mobNo) {
		log.info("[" + "userID"+ "]"+ " :In generatePass() of secureFileVaultDaoImpl");
//		log.info("[" + session.getAttribute("userID").toString() + "]"+ " :In generatePass() of secureFileVaultDaoImpl");
		final Random generator = new Random();
		String returnpass = "";
		int l_file_password = (100000 + generator.nextInt(900000));
		returnpass = String.valueOf(l_file_password);
//		log.info("[" + session.getAttribute("userID").toString() + "]" + " :Your Password is ======> " + returnpass);
		return returnpass;
	}

	// ascii value of string
	private static int asciiVal(String str) {
		int s = 0;
		for (int i = 0; i < str.length(); ++i) {
			char c = str.charAt(i);
			s = (int) c;
			// log.info("ascii val"+s+"char: "+c);
		}
		return s;
	}

	@Override
	public String zipDirectory(File file, String zipDirName) {
		log.info("Inside SendDownloadByAPIServiceImpl's zipDirectory: File=" + file.getAbsolutePath() + ", ZipDirName="
				+ zipDirName);
		String status = null;
		try {
			List<String> populateFilesList = populateFilesList(file);
			FileOutputStream fos = new FileOutputStream(zipDirName);
			ZipOutputStream zos = new ZipOutputStream(fos);
			for (String filePath : populateFilesList) {
				ZipEntry ze = new ZipEntry(filePath.substring(file.getAbsolutePath().length() + 1, filePath.length()));
				zos.putNextEntry(ze);
				FileInputStream fis = new FileInputStream(filePath);
				byte[] buffer = new byte[1024];
				int len;
				while ((len = fis.read(buffer)) > 0) {
					zos.write(buffer, 0, len);
				}
				zos.closeEntry();
				fis.close();
			}
			zos.close();
			fos.close();
			status = "Success";
		} catch (Exception ex) {
			status = "Fail";
			log.info("Exception :", ex);
		}
		return status;
	}

	public List<String> populateFilesList(File dir) {
		log.info("Inside SendDownloadByAPIServiceImpl's populateFilesList: File=" + dir.getAbsolutePath());
		List<String> filesListInDir = new ArrayList<String>();
		try {
			File[] files = dir.listFiles();
			for (File file : files) {
				if (file.isFile()) {
					filesListInDir.add(file.getAbsolutePath());
				}else { 
					populateFilesList(file); 
				}
				 
			}
		} catch (Exception e) {
			log.info("Exception::", e);
		}
		return filesListInDir;
	}

	public void saveUploadFileDtl(String p_uploadedFileName, String p_uploadedFilePath, String p_foldername,
			String p_passwordFlag, String p_filePassword, SecureFileVault p_secureVault) {
		Sequence m_sequence = new Sequence();
		long secureVaultID = 0;
		String fileMD5 = "";
		Ftp_Webportal_File_Upload_Dtl webPortalFileUploadObj = null;
		String sql = "";
		long id = 0;
		DateFormat formatter = null;
		Date date = null, date1 = null;
		String l_arr[] = p_uploadedFileName.split(",");
		try {
			for (int i = 0; i < l_arr.length; i = i + 2) {
				fileMD5 = getCheckSum(l_arr[i]);
				secureVaultID = m_sequence.getSequence("Ftp_Webportal_File_Upload_Dtl");
				SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				formatter = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				Calendar cal = Calendar.getInstance();
				date1 = formatter.parse(sdf.format(new Date(System.currentTimeMillis() + (1000 * 60 * 60 * 24))));
				webPortalFileUploadObj = new Ftp_Webportal_File_Upload_Dtl();
				webPortalFileUploadObj.setSECURE_VAULT_ID(secureVaultID);
				webPortalFileUploadObj.setSECURE_VAULT_PATH(p_uploadedFilePath);// p_secureVault.getSecureVaultPath()
				webPortalFileUploadObj.setFILE_NAME(l_arr[i]);
				webPortalFileUploadObj.setFILE_SIZE(l_arr[i + 1]);
				webPortalFileUploadObj.setFILE_PATH(p_uploadedFilePath);
				webPortalFileUploadObj.setFOLDER_NAME(p_foldername);
				webPortalFileUploadObj.setFILE_MD5(fileMD5);
				webPortalFileUploadObj.setFILE_UPLOAD_DATE(new Date());
				webPortalFileUploadObj.setPASSWORD_FLAG(p_passwordFlag);
				webPortalFileUploadObj.setPASSWORD(p_filePassword);
				webPortalFileUploadObj.setTOTAL_FILE_SIZE(p_secureVault.getTotalfileSize1());
				webPortalFileUploadObj.setSENDER_EMAIL_ID(p_secureVault.getSenderEmailId());
				webPortalFileUploadObj.setMOBILE_NO(p_secureVault.getMobileNo());
				webPortalFileUploadObj.setMAX_DOWNLOAD_LIMIT(1);
				webPortalFileUploadObj.setVALID_DATE(date1);
				webPortalFileUploadObj.setRECEIVER_EMAIL_ID(p_secureVault.getToEmail());
				secureFileVaultDao.saveUploadFileDtl(webPortalFileUploadObj);

				Ftp_Wbp_File_Dtl wbpfiledtlObj = new Ftp_Wbp_File_Dtl();
				id = m_sequence.getSequence("FTP_WBP_FILE_DTL");
				wbpfiledtlObj.setID(id);
				wbpfiledtlObj.setSECURE_VAULT_ID(secureVaultID);
				wbpfiledtlObj.setFILE_MD5(fileMD5);
				wbpfiledtlObj.setFILE_NAME(l_arr[i]);
				wbpfiledtlObj.setFILE_SIZE(Long.parseLong(l_arr[i + 1]));
				secureFileVaultDao.saveWbpfiledtl(wbpfiledtlObj);
			}
		} catch (Exception ex) {
			log.info("Exception : ", ex);
		}
	}

	public String getCheckSum(String strFile) {
		String strCheckValue = "";
		try {
			MessageDigest md = MessageDigest.getInstance("MD5");
			byte[] dataBytes = new byte[1024];
			int nread = 0;
			md.update(strFile.getBytes(), 0, strFile.length());
			byte[] mdbytes = md.digest();
			StringBuffer sb = new StringBuffer("");
			for (int i = 0; i < mdbytes.length; i++) {
				sb.append(Integer.toString((mdbytes[i] & 0xff) + 0x100, 16).substring(1));
			}
			strCheckValue = sb.toString();
		} catch (NoSuchAlgorithmException nsae) {
			log.info("NoSuchAlgorithmException :" + nsae);
		} catch (Exception e) {
			log.info("Exception :" + e);
		}
		return strCheckValue;
	}

	public boolean isValid(String email) {
		if (email == null)
			return false;

		String[] emailIds = email.split(",");
		String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\." + "[a-zA-Z0-9_+&*-]+)*@" + "(?:[a-zA-Z0-9-]+\\.)+[a-z"
				+ "A-Z]{2,7}$";

		Pattern pat = Pattern.compile(emailRegex);
		boolean l_result = true;
		for (int count = 0; count < emailIds.length; count++) {
			l_result = pat.matcher(emailIds[count]).matches();
			if (l_result == false) {
				break;
			}
		}
		return l_result;
	}

}
