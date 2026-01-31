package com.credentek.fantailp.commonagentdao;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.credentek.fantailp.common.GlobalDataArea;
import com.credentek.fantailp.common.SecureFileVault;
import com.credentek.fantailp.entity.Com_Alert_Template_Mst;
import com.credentek.fantailp.entity.Ftp_Wbp_File_Dtl;
import com.credentek.fantailp.entity.Ftp_Webportal_File_Upload_Dtl;

@Repository
@Transactional
public class SecureFileVaultDaoImpl implements SecureFileVaultDao {

	protected Logger log = LogManager.getLogger(SecureFileVaultDaoImpl.class);

	@PersistenceContext
	private EntityManager entityManager;

	@Autowired
	private GlobalDataArea globalDataArea;

	@Override
	public SecureFileVault getSecureVaultFileUploadPath(SecureFileVault secureFileVault) {
		log.info("Inside SecureFileVaultDaoImpl's getSecureVaultFileUploadPath: SERVER_IP="
				+ secureFileVault.getSecureVaultIp());
		Session session = null;
		Query query = null;
		List<Object[]> secureVaultDtlsList = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "SELECT SECURE_VAULT_PATH, SECURE_VAULT_ID FROM Web_Portal_Master WHERE SERVER_IP =:SERVER_IP";
			query = session.createQuery(hql);
			if (secureFileVault.getSecureVaultIp() != null) {
				query.setParameter("SERVER_IP", secureFileVault.getSecureVaultIp());
				secureVaultDtlsList = query.getResultList();
			}
			for (Object col[] : secureVaultDtlsList) {
				secureFileVault.setSecureVaultPath(String.valueOf(col[0]));
				secureFileVault.setSecureVaultId(Long.parseLong(String.valueOf(col[1])));
			}

		} catch (Exception e) {
			log.info("ERROR: SecureFileVaultDaoImpl's getSecureVaultFileUploadPath:", e);
		} catch (Throwable th) {
			log.info("ERROR: SecureFileVaultDaoImpl's getSecureVaultFileUploadPath:", th);
		}
		return secureFileVault;
	}

	@Override
	public String getSMSUserName() {
		log.info("Inside SecureFileVaultDaoImpl's getSMSUserName: ");
		Session session = null;
		Query query = null;
		String smsUserName = null;
		List SMSUserNameList = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "SELECT PARAMETER_VALUE FROM Com_Gen_Param_Mst WHERE PARAMETER_NAME ='SMTP_SENDER_EMAIL_ID'";
			query = session.createQuery(hql);
			SMSUserNameList = query.getResultList();

			if (SMSUserNameList.size() > 0) {
				smsUserName = String.valueOf(SMSUserNameList.get(0));
			}
		} catch (Exception e) {
			log.info("ERROR: SecureFileVaultDaoImpl's getSMSUserName:", e);
		} catch (Throwable th) {
			log.info("ERROR: SecureFileVaultDaoImpl's getSMSUserName:", th);
		}
		return smsUserName;
	}

	@Override
	public String getSMSAPIKey() {
		log.info("Inside SecureFileVaultDaoImpl's getSMSAPIKey: ");
		Session session = null;
		Query query = null;
		String smsAPIKey = null;
		List smsAPIKeyList = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "SELECT PARAMETER_VALUE FROM Com_Gen_Param_Mst WHERE PARAMETER_NAME ='SMS_KEY'";
			query = session.createQuery(hql);
			smsAPIKeyList = query.getResultList();

			if (smsAPIKeyList.size() > 0) {
				smsAPIKey = String.valueOf(smsAPIKeyList.get(0));
			}
		} catch (Exception e) {
			log.info("ERROR: SecureFileVaultDaoImpl's getSMSAPIKey:", e);
		} catch (Throwable th) {
			log.info("ERROR: SecureFileVaultDaoImpl's getSMSAPIKey:", th);
		}
		return smsAPIKey;
	}

	@Override
	public String getSMSSenderName() {
		log.info("Inside SecureFileVaultDaoImpl's getSMSSenderName: ");
		Session session = null;
		Query query = null;
		String smsSenderName = null;
		List smsSenderNameList = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "SELECT PARAMETER_VALUE FROM Com_Gen_Param_Mst WHERE PARAMETER_NAME ='SMS_SENDER_NAME'";
			query = session.createQuery(hql);
			smsSenderNameList = query.getResultList();

			if (smsSenderNameList.size() > 0) {
				smsSenderName = String.valueOf(smsSenderNameList.get(0));
			}
		} catch (Exception e) {
			log.info("ERROR: SecureFileVaultDaoImpl's getSMSSenderName:", e);
		} catch (Throwable th) {
			log.info("ERROR: SecureFileVaultDaoImpl's getSMSSenderName:", th);
		}
		return smsSenderName;
	}

	@Override
	public void connectSMSGateway(String user, String apikey, String mobile, String senderid, String message,
			String type) {
		log.info("[" + "UserID" + "]" + " :Inside ConnectSMSGateway of secureFileVaultDaoImpl");
		// log.info("["+session.getAttribute("userID").toString()+"]"+" :Inside
		// ConnectSMSGateway of secureFileVaultDaoImpl");
		GlobalDataArea m_gd = globalDataArea.getGlobalDataArea();
		URLConnection myURLConnection = null;
		URL myURL = null;
		BufferedReader reader = null;

		// encoding message
		String encoded_message = URLEncoder.encode(message);

		// Send SMS API
		String mainUrl = "https://smshorizon.co.in/api/sendsms.php?";

		// Prepare parameter string
		StringBuilder sbPostData = new StringBuilder(mainUrl);
		sbPostData.append("user=" + user);
		sbPostData.append("&apikey=" + apikey);
		sbPostData.append("&message=" + encoded_message);
		sbPostData.append("&mobile=" + mobile);
		sbPostData.append("&senderid=" + senderid);
		sbPostData.append("&type=" + type);

		// final string
		mainUrl = sbPostData.toString();

		try {
			// prepare connection
			myURL = new URL(mainUrl);
			myURL = new URL(mainUrl);
			if (!"".equals(m_gd.getM_proxyHost()) && m_gd.getM_proxyPort() > 0) {
				InetAddress address = InetAddress.getByName(m_gd.getM_proxyHost());
				Proxy webProxy = new Proxy(Proxy.Type.HTTP,
						new InetSocketAddress(address.getHostAddress(), m_gd.getM_proxyPort()));
				myURLConnection = (HttpURLConnection) myURL.openConnection(webProxy);
			} else {
				myURLConnection = (HttpURLConnection) myURL.openConnection();
			}
			// myURLConnection = myURL.openConnection();
			myURLConnection.connect();
			reader = new BufferedReader(new InputStreamReader(myURLConnection.getInputStream()));
			// reading response
			String response;
			while ((response = reader.readLine()) != null)
				log.info("[" + "UserID" + "]" + " :Response from URL : " + response);
			// log.info("["+session.getAttribute("userID").toString()+"]"+" :Response from
			// URL : " +response);
			reader.close();
		} catch (IOException e) {
			log.error(e.getMessage());
		}
	}

	@Override
	public boolean getEmailTemplateText(String string, String l_module, String l_functionCode, String l_eventID,
			Com_Alert_Template_Mst ptrComAlertTemplateMstStruct) {
		log.info("Inside SecureFileVaultDaoImpl's getEmailTemplateText: ");
		Session session = null;
		Query query = null;
		List<Com_Alert_Template_Mst> alertTemplateList = null;
		boolean result = false;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "FROM Com_Alert_Template_Mst  WHERE ALERT_TEMPLATE_ID =:ALERT_TEMPLATE_ID AND FUNCTION_CODE=:FUNCTION_CODE";
			query = session.createQuery(hql);
			alertTemplateList = query.getResultList();

			for (Com_Alert_Template_Mst com_alert_Obj : alertTemplateList) {
				ptrComAlertTemplateMstStruct.setBANK_ID(com_alert_Obj.getBANK_ID());
				// m_alertTemplateID
				// i++;
				ptrComAlertTemplateMstStruct.setALERT_TEMPLATE_ID(com_alert_Obj.getALERT_TEMPLATE_ID());
				// m_smsTemplateText
				// i++;
				ptrComAlertTemplateMstStruct.setSMS_TEMPLATE_TEXT(com_alert_Obj.getSMS_TEMPLATE_TEXT());
				// m_languageCode
				// i++;
				ptrComAlertTemplateMstStruct.setLANGUAGE_CODE(com_alert_Obj.getLANGUAGE_CODE());
				// m_languageDesc
				// i++;
				ptrComAlertTemplateMstStruct.setLANGUAGE_DESC(com_alert_Obj.getLANGUAGE_DESC());
				// m_module
				// i++;
				ptrComAlertTemplateMstStruct.setMODULE(com_alert_Obj.getMODULE());
				// m_emailTemplateText
				// i++;
				ptrComAlertTemplateMstStruct.setEMAIL_TEMPLATE_TEXT(com_alert_Obj.getEMAIL_TEMPLATE_TEXT());
				// m_alertTemplateDesc
				// i++;
				ptrComAlertTemplateMstStruct.setALERT_TEMPLATE_DESC(com_alert_Obj.getALERT_TEMPLATE_DESC());
				// m_functionCode
				// i++;
				ptrComAlertTemplateMstStruct.setFUNCTION_CODE(com_alert_Obj.getFUNCTION_CODE());

				// i++;
				// m_doNotSendSms
				ptrComAlertTemplateMstStruct.setDO_NOT_SEND_SMS(com_alert_Obj.getDO_NOT_SEND_SMS());
				// i++;
				// m_doNotSendEmail
				ptrComAlertTemplateMstStruct.setDO_NOT_SEND_EMAIL(com_alert_Obj.getDO_NOT_SEND_EMAIL());
				// m_emailSubjectText
				// i++;
				ptrComAlertTemplateMstStruct.setEMAIL_SUBJECT_TEXT(com_alert_Obj.getEMAIL_SUBJECT_TEXT());
				// i++;
				// m_activeFlag
				ptrComAlertTemplateMstStruct.setACTIVE_FLAG(com_alert_Obj.getACTIVE_FLAG());
				result = true;
			}

		} catch (Exception e) {
			log.info("ERROR: SecureFileVaultDaoImpl's getEmailTemplateText:", e);
		} catch (Throwable th) {
			log.info("ERROR: SecureFileVaultDaoImpl's getEmailTemplateText:", th);
		}
		return result;
	}

	@Override
	@Transactional
	public void saveUploadFileDtl(Ftp_Webportal_File_Upload_Dtl saveUploadFileDtlObj) {
		log.info("Inside SecureFileVaultDaoImpl's saveUploadFileDtl: ", saveUploadFileDtlObj);
		Session session = null;
		try {
			session = entityManager.unwrap(Session.class);
			session.save(saveUploadFileDtlObj);
		} catch (Exception e) {
			log.info("ERROR: SecureFileVaultDaoImpl's getSMSAPIKey:", e);
		} catch (Throwable th) {
			log.info("ERROR: SecureFileVaultDaoImpl's getSMSAPIKey:", th);
		}
	}

	@Override
	@Transactional
	public void saveWbpfiledtl(Ftp_Wbp_File_Dtl wbpfiledtlObj) {
		log.info("Inside SecureFileVaultDaoImpl's saveWbpfiledtl: ", wbpfiledtlObj);
		Session session = null;
		try {
			session = entityManager.unwrap(Session.class);
			session.save(wbpfiledtlObj);
		} catch (Exception e) {
			log.info("ERROR: SecureFileVaultDaoImpl's saveWbpfiledtl:", e);
		} catch (Throwable th) {
			log.info("ERROR: SecureFileVaultDaoImpl's saveWbpfiledtl:", th);
		}

	}

	@Override
	public String getSMTPUserName() {
		log.info("Inside SecureFileVaultDaoImpl's getSMTPUserName: ");
		Session session = null;
		Query query = null;
		String SMTPUserName = "";
		List SMTPUserNameList = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "SELECT PARAMETER_VALUE FROM Com_Gen_Param_Mst WHERE PARAMETER_NAME ='SMTP_SENDER_EMAIL_ID'";
			query = session.createQuery(hql);
			SMTPUserNameList = query.getResultList();

			if (SMTPUserNameList.size() > 0) {
				SMTPUserName = String.valueOf(SMTPUserNameList.get(0));
			}
		} catch (Exception e) {
			log.info("ERROR: SecureFileVaultDaoImpl's getSMTPUserName:", e);
		} catch (Throwable th) {
			log.info("ERROR: SecureFileVaultDaoImpl's getSMTPUserName:", th);
		}
		return SMTPUserName;
	}

	@Override
	public String getSMTPPassword() {
		log.info("Inside SecureFileVaultDaoImpl's getSMTPPassword: ");
		Session session = null;
		Query query = null;
		String SMTPPassword = "";
		List SMTPUserNameList = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "SELECT PARAMETER_VALUE FROM Com_Gen_Param_Mst WHERE PARAMETER_NAME ='SMTP_PASSWORD'";
			query = session.createQuery(hql);
			SMTPUserNameList = query.getResultList();

			if (SMTPUserNameList.size() > 0) {
				SMTPPassword = String.valueOf(SMTPUserNameList.get(0));
			}
		} catch (Exception e) {
			log.info("ERROR: SecureFileVaultDaoImpl's getSMTPPassword:", e);
		} catch (Throwable th) {
			log.info("ERROR: SecureFileVaultDaoImpl's getSMTPPassword:", th);
		}
		return SMTPPassword;
	}

	@Override
	public String getSenderEamilName() {
		log.info("Inside SecureFileVaultDaoImpl's getSenderEamilName: ");
		Session session = null;
		Query query = null;
		String senderEmailName = "";
		List senderEamilNameList = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "SELECT PARAMETER_VALUE FROM Com_Gen_Param_Mst WHERE PARAMETER_NAME ='SENDER_EMAIL_NAME'";
			query = session.createQuery(hql);
			senderEamilNameList = query.getResultList();

			if (senderEamilNameList.size() > 0) {
				senderEmailName = String.valueOf(senderEamilNameList.get(0));
			}
		} catch (Exception e) {
			log.info("ERROR: SecureFileVaultDaoImpl's getSenderEamilName:", e);
		} catch (Throwable th) {
			log.info("ERROR: SecureFileVaultDaoImpl's getSenderEamilName:", th);
		}
		return senderEmailName;
	}

	@Override
	@Transactional
	public boolean updatePassword(String encrypt, String passwordFlag, String folderName) {
		log.info("Inside SecureFileVaultDaoImpl's updatePassword: Folder_Name=" + folderName);
		boolean updatePasswordStatus = false;
		int updatedRecordsCount = 0;
		Session session = null;
		Query query = null;
		if (folderName!= null) {
			try {
				session = entityManager.unwrap(Session.class);
				String hql = "UPDATE Ftp_Webportal_File_Upload_Dtl SET PASSWORD=:PASSWORD, PASSWORD_FLAG =:PASSWORD_FLAG WHERE FOLDER_NAME=:FOLDER_NAME";
				query = session.createQuery(hql);
				query.setParameter("PASSWORD", encrypt);
				query.setParameter("PASSWORD_FLAG", passwordFlag);
				query.setParameter("FOLDER_NAME", folderName);

				updatedRecordsCount = query.executeUpdate();
				if (updatedRecordsCount > 0) {
					updatePasswordStatus = true;
				}
				log.info(updatedRecordsCount + ", records successfully updated.");
			} catch (Exception e) {
				log.info("ERROR: SecureFileVaultDaoImpl's updatePassword:", e);
			} catch (Throwable th) {
				log.info("ERROR: SecureFileVaultDaoImpl's updatePassword:", th);
			}
		}
		return updatePasswordStatus;
	}

}
