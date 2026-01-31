package com.credentek.fantailp.commonagentservice;
import java.io.FileOutputStream;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.sql.Timestamp;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.io.FileSystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.credentek.fantailp.commonagentdao.FileTransferDao;
import com.credentek.fantailp.entity.Ftp_File_Upload_Dtl;
import com.credentek.fantailp.entity.Ftp_Service_Request;
import com.credentek.fantailp.model.CommonRequestModel;

@Service
public class FileUploadServiceImpl implements FileUploadService {

	protected Logger log = LogManager.getLogger(FileUploadServiceImpl.class);

	@Autowired
	private FileTransferDao fileTransferDao;

	@Override
	public Map<String, Object> fileUploadAPI(CommonRequestModel commonRequestModel) {
		log.info("Inside FileUploadServiceImpl's fileUploadAPI: ");
		Map<String, Object> responseMap = new HashMap<String, Object>();
		String dB_password = null;
		long freeSpace = 0;
		long requestNo = 0;
		String time = "";
		String randomKey1 = "q>e9&t!U)*PZ25~!";
		byte[] b1 = randomKey1.getBytes();
		SecretKeySpec p_secretKey = new SecretKeySpec(b1, "AES");
//		Crypt crypt = new Crypt();
		try {
			if (commonRequestModel != null) {
				String userId = commonRequestModel.getUserId();
				String filename = commonRequestModel.getFilename();
				String fileContent = commonRequestModel.getFileContent();
				List ftpSecurePartnerMstDtlsList = fileTransferDao.getUserPasswordList(userId);
				if (!ftpSecurePartnerMstDtlsList.isEmpty()) {
					dB_password = ftpSecurePartnerMstDtlsList.get(0).toString();
				/*	long len = dB_password.length() * 10;*/
					String inputPassword = commonRequestModel.getPassword();
					/*String l_dec_password = "";
					String enc_param = "";
					l_dec_password = crypt.DecryptString(dB_password, dB_password.length(), enc_param, len,
							p_secretKey);
					String decryptedPassword = decryptPass(inputPassword);*/

					if (inputPassword.equals(dB_password)) {
						log.info("l_jsonObject------" + commonRequestModel.getFilename() + ", "
								+ commonRequestModel.getFileContent() + ", " + commonRequestModel.getUserId() + ", "
								+ commonRequestModel.getPassword());
						ftpSecurePartnerMstDtlsList = fileTransferDao.getHomeDirPathList(userId);
						if (!ftpSecurePartnerMstDtlsList.isEmpty()) {
							String homeDirPath = ftpSecurePartnerMstDtlsList.get(0).toString();
							String filePath = homeDirPath + filename;
							freeSpace = handleFree(homeDirPath);
							if (freeSpace > 98000) {
								/*byte[] decodedBytes = Base64.decodeBase64(fileContent.getBytes());*/
								FileOutputStream fileOutputStream = new FileOutputStream(filePath, true);
							/*	log.info("decodedBytes ::::::" + decodedBytes.toString());*/
								fileOutputStream.write(fileContent.getBytes());
								fileOutputStream.flush();
								fileOutputStream.close();
								requestNo = fileTransferDao.getLatestRequestNo() + 1;
								time = (new Timestamp(new Date().getTime())).toString();
								String tm = time.substring(11, 19);
								String tm1 = time.substring(11, 16);
								Ftp_File_Upload_Dtl fileUploadDtlObj = new Ftp_File_Upload_Dtl();
								fileUploadDtlObj.setRequest_No(requestNo);// Req_NO; /**/
								fileUploadDtlObj.setChunkNumber(Long.parseLong("1"));// CHUNK_NO;
								fileUploadDtlObj.setChunkSize(Long.parseLong("1024")); // CHUNK_SIZE;
								fileUploadDtlObj.setSourceCutStartTime(tm); // Cut_start_time
								fileUploadDtlObj.setSourceCutEndTime(tm); // Cut_end_time
								fileUploadDtlObj.setSourceTrfStartTime(tm); // trf_start_time
								fileUploadDtlObj.setSourceTrfEndTime(tm); // trf_end_time
								fileUploadDtlObj.setSourceBytesSent(Long.parseLong("1024")); // Bytes Sent
								fileUploadDtlObj.setSourceThreadID(Long.parseLong("102")); // Thread_ID
								fileUploadDtlObj.setSourceBytesSentPCT(Double.valueOf("1024")); // bytes sent %
								fileUploadDtlObj.setSourceFileTrfStatus("F"); // File_Status
								fileUploadDtlObj.setSrcChunkRetryCnt(0);
								fileUploadDtlObj.setSourceExceptionCode("EXP-400");
								fileUploadDtlObj.setDestinationRcvStartTime(tm); // Cut_start_time
								fileUploadDtlObj.setDestinationRcvEndTime(tm); // Cut_end_time
								fileUploadDtlObj.setDestinationMrgStartTime(tm); // trf_start_time
								fileUploadDtlObj.setDestinationMrgEndTime(tm); // trf_end_time
								fileUploadDtlObj.setDestinationBytesReceived(Long.valueOf(10256)); // Bytes Sent
								fileUploadDtlObj.setDestinationThreadID(Long.valueOf(10)); // Thread_ID
								fileUploadDtlObj.setDestinationBytesReceivedPCT(Double.valueOf("100")); // bytes rcv %
								fileUploadDtlObj.setDestinationFileTrfStatus("C"); // File_Status
								fileUploadDtlObj.setDestinationExceptionCode("EXP-400");
								fileUploadDtlObj.setLastTransmitBytes(10256);
								fileUploadDtlObj.setLastReceivredBytes(10256);
								fileTransferDao.saveFileUploadDtlObj(fileUploadDtlObj);

								String serverIP = fileTransferDao.getServerIP(userId);
								Ftp_Service_Request ftpServiceRequestObj = new Ftp_Service_Request();
								ftpServiceRequestObj.setBANK_ID("1");
								ftpServiceRequestObj.setREQUEST_NO(requestNo); /**/
								ftpServiceRequestObj.setPROCESSING_STATUS("C");
								ftpServiceRequestObj.setSOURCE_MACHINE_IP(userId);
								ftpServiceRequestObj.setSOURCE_MACHINE_NAME(userId);
								ftpServiceRequestObj.setDEST_MACHINE_IP("192.168.0.195");
								ftpServiceRequestObj.setDEST_MACHINE_NAME(serverIP);
								ftpServiceRequestObj.setDEST_FILE_NAME(filename);
								ftpServiceRequestObj.setEXCEPTION_CD("EXP-400");
								ftpServiceRequestObj.setSTART_DATE(new Timestamp(new Date().getTime()));
								ftpServiceRequestObj.setDECRYPT_AT_REST_FLAG("false");
								ftpServiceRequestObj.setDEST_FOLDER(filePath);
								ftpServiceRequestObj.setENCRYPT_AT_REST_FLAG("false");
								ftpServiceRequestObj.setENC_AT_REST_SIGN_FLAG("N");
								ftpServiceRequestObj.setENCRYPT_DATA("Y");
								ftpServiceRequestObj.setFILE_OPTION("S");
								ftpServiceRequestObj.setFILE_OPTION_VALUE(filename);
								ftpServiceRequestObj.setFILE_OVERWRITE_FLAG("Y");
								ftpServiceRequestObj.setFILE_TRANSFER_FAIL_ALERT("Y");
								ftpServiceRequestObj.setFILE_TRANSFER_SUCCESS_ALERT("Y");
								ftpServiceRequestObj.setFILE_TRF_FAIL_ALERT_TO("3");
								ftpServiceRequestObj.setFILE_TRF_SUCCESS_ALERT_TO("3");
								ftpServiceRequestObj.setFTP_DEST_CAN_ID(Long.valueOf(545));
								ftpServiceRequestObj.setGENERATE_ALERT("Y");
								ftpServiceRequestObj.setLAST_UPDATE_TIME(new Timestamp(new Date().getTime()));
								ftpServiceRequestObj.setMOVE_SOURCE_FILE_FLAG("N");
								ftpServiceRequestObj.setREQUEST_EXECUTION_TIME(new Timestamp(new Date().getTime()));
								ftpServiceRequestObj.setRESP_FILE_COUNT(Long.valueOf(1));
								ftpServiceRequestObj.setRESP_FILE_NAME(filename);
								ftpServiceRequestObj.setUSER_ID(userId);
								ftpServiceRequestObj.setTRANSFER_TIMEOUT_ALERT("Y");
								ftpServiceRequestObj.setEND_DATE(new Timestamp(new Date().getTime()));
								ftpServiceRequestObj.setFILE_SIZE(Long.valueOf(100));
								ftpServiceRequestObj.setINSTRUCTION_ID(Long.valueOf(0));
								ftpServiceRequestObj.setPRE_SCRIPT_EXECUTION_STATUS("N");
								ftpServiceRequestObj.setPRE_SCRIPT_RESPONSE("NOT APPLICABLE");
								ftpServiceRequestObj.setPROCESSING_END_TIME(new Timestamp(new Date().getTime()));
								ftpServiceRequestObj.setPRTCL_TIMEOUT(Long.valueOf(3));
								ftpServiceRequestObj.setREJECT_FILE_COUNT("0");
								ftpServiceRequestObj.setRESOURCE_FAIL_ALERT_TO("3");
								ftpServiceRequestObj.setRESP_FILE_SIZE(Long.valueOf(0));
								ftpServiceRequestObj.setSOURCE_FOLDER(filePath);
								ftpServiceRequestObj.setSTART_TIME(tm1);
								ftpServiceRequestObj.setSTAT_IN_PROCESS("N");
								ftpServiceRequestObj.setSTAT_RETRIED_COUNT(Long.valueOf(0));
								ftpServiceRequestObj.setTRANSFER_OPTION("I");
								ftpServiceRequestObj.setTRANSFER_TIMEOUT_ALERT_TO("3");
								fileTransferDao.saveFtpServiceRequestObj(ftpServiceRequestObj);
								responseMap.put("Message", "FILE UPLOAD SUCCESSFULLY");
								responseMap.put("Code", "000");
								responseMap.put("Status", "OK");
								log.info("File Uploaded successfuly");
							} else {
								responseMap.put("message", "NO FREE SPACE AVAILABLE/FILE SIZE EXCEEDS MAXIMUM LIMIT");
								responseMap.put("Code", "003");
								responseMap.put("Status", "error");
								log.info("No free space available and file size exceeds maximum limit");
							}
						}
					} else {
						responseMap.put("message", "PASSWORD INCORRECT");
						responseMap.put("Code", "001");
						responseMap.put("Status", "error");
						log.info("Password does not match");
					}
				} else {
					responseMap.put("message", "USERNAME INCORRECT");
					responseMap.put("Code", "002");
					responseMap.put("Status", "error");
					log.info("Username does not match");
				}
			}
		} catch (Exception ex) {
			responseMap.put("message", ex.toString());
			log.error("Exception : ", ex);
		}

		return responseMap;
	}

	public long handleFree(String path) {
		long retStat = 0;
		try {
			retStat = FileSystemUtils.freeSpaceKb(path);
		} catch (Exception ex) {
			log.error("Error in Getting Free Space: " + path + " EXCEPTION = ", ex);
		} catch (Throwable th) {
			log.error("Exception ::", th);
		}
		return retStat;
	}

	public String decryptPass(String password) {
		try {
			String encryptedPasswordBase64 = password;

			// Private key in Base64 encoded format
			String privateKeyBase64 = "MIIEvAIBADANBgkqhkiG9w0BAQEFAASCBKYwggSiAgEAAoIBAQCLbYJmXVJl81Eea6lkpxFOzmg6k3FD9KEcOPc+IcNrPPKLVl9D/4dvZujmCQRx/6rybWjYBbnicPVhROJKHnI5UozhV+1o0ZpQM/NUWdPt3ATyQBL6rlZ+V17GFVenvwljYg8b5nD60MhCgzjaBAWbsg7Z5NmnSjeiOoCnudk2rm+bpNUW3Ny18t3lTTCiGNZ9JSCW0s3CFbyWYssZmVy6x7UyPEiAse23O4Gpi3EK/DqR0AjdBYZpxDQCuJTO9Sj1hqXbAPrePorYPRzHxMSJznvlOYJk/d/o5cT8cGKZOzWaDuDkQ2CmdzUQAf0XWua3xAiabu1dQ3Txp8LZsxRRAgMBAAECggEAaO3EKhdnUHR6AuPROn+ExgMOa67Umei7asrwPuEX+VeHzRb2YO0oVs1izuPQZZ6cXw+5zIEasHCEKmy1xEP/gGZAwcHzWGQNtvgx0rQ7ixF+43UXE3MqgrBsEbS0H/jkLtf4OO4G7qs7Wtr4aRKHyfGJva+9oWl4Tu2qLw/tiXk534V2L5T0Zg4zYf6NN1H2ustOj+kSSElZYOx7wZzl3rufF93mrVbD25DeOj2U9EYFOjAKcD2DhFiHbsjdb68wvpuBFiEgnlHYLfs4RmvlxuRsCMbovESgk6Y4mEnnredqL5MGOL0euAKay2EE/z76FYbBhyl6jg+mAkXzmac2RQKBgQD/xwD77PHSIUmMl+NRK4DaYs7bCsa1YgpDENAvs3nAqJ957MWVjTPzYALkgnJms6zKWj4QHqH5SMxM4kGOSiXgBh8P0iVP2eSxT5dSPetxi5Excb9e2FQYSbp36JSapALEXMbOofQdz0sc/kdG3ACxh9t4/u2eWxIUtrBsmwehXwKBgQCLjJQqBq8zR33HCtnh7Jk1oAc2qNyN9rtUgx5I4UunU2jOqb5wab1OVi3lhz9UYQBGj/Ul8jn8tEeCrx+5u6oqXpQQoBuVwnc5rZYUBvmfobp0YPkrDdJG2XrpWEw1Csqpv450lBV+aTsZyZJ5JhjzhQnXku+CYuqiZ32ISyS4TwKBgAgBL1uy/6Jm3kljG38X0HGFNBoQzUUx60ZMCWfkwwOvg0YqjchvYdfVAmIqXvAt4VN33Yddng4SJCqnzgto8KSBLImvNvG3zPtrlT3CqFKmXoXgnG+Yb5FPBWHpSnVIermweZxP3zbrnNssbgieq/riWJEB0WfqS7eQPBc6BtQbAoGAGNntHNrZ4oDtxj+Jc7Fly2X3QuWpeWKiE7fR8dqlVWQGOx+BeZVrEANK4yBFx+oKWYaTerF7YCRew8gaF0JzWF5FcfyBTRc3kj72hhSD6cisYsNOPDuW4eUi/WErGRsV4krpvJsOhNeKndoGyqpdMSjVCt3w50BkVo2ljlsLbAMCgYBUTN6FLuXrmv47pugy8F3Rs80X7ukZTP/fQAxI04QIl3RPFORPRkFSq+L1pLtkJYQ9vUdE2tsYlKFDDTt/q5wYkTqPxUOhfvRfFdkxoGobnxBJOVi35WdV7qxZU4lMhMzsjaWU1GQUytS9oNvcIWdyluFwAaTiCsve5LRBGUFm6g==";

			// Decode the private key from Base64
			byte[] privateKeyBytes = java.util.Base64.getDecoder().decode(privateKeyBase64);

			// Create a PKCS8EncodedKeySpec from the private key bytes
			PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(privateKeyBytes);

			// Generate an RSA private key using the key specification
			KeyFactory keyFactory = KeyFactory.getInstance("RSA");
			PrivateKey privateKey = keyFactory.generatePrivate(keySpec);

			// Create a Cipher instance for RSA
			Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");

			// Initialize the cipher in decryption mode with the private key
			cipher.init(Cipher.DECRYPT_MODE, privateKey);

			// Decode the encrypted data from Base64
			byte[] encryptedData = java.util.Base64.getDecoder().decode(encryptedPasswordBase64);

			// Decrypt the data
			byte[] decryptedData = cipher.doFinal(encryptedData);

			// Convert the decrypted data to a string
			String decryptedMessage = new String(decryptedData);

			System.out.println("Decrypted Message: " + decryptedMessage);
			return decryptedMessage;

		} catch (NoSuchAlgorithmException e) {
			log.error("NoSuchAlgorithmException", e);
			return "ERROR";
		} catch (InvalidKeySpecException e) {
			log.error("InvalidKeySpecException", e);
			return "ERROR";
		} catch (NoSuchPaddingException e) {
			log.error("NoSuchPaddingException", e);
			return "ERROR";
		} catch (InvalidKeyException e) {
			log.error("InvalidKeyException", e);
			return "ERROR";
		} catch (IllegalBlockSizeException e) {
			log.error("IllegalBlockSizeException", e);
			return "ERROR";
		} catch (BadPaddingException e) {
			log.error("BadPaddingException", e);
			return "ERROR";
		} catch (Exception e) {
			log.error("Exception", e);
			return "ERROR";
		}

	}


}
