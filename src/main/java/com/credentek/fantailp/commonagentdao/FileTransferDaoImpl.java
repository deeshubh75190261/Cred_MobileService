package com.credentek.fantailp.commonagentdao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.credentek.fantailp.common.Utils;
import com.credentek.fantailp.entity.Ftp_File_Upload_Dtl;
import com.credentek.fantailp.entity.Ftp_Service_Request;

@Repository
@Transactional
public class FileTransferDaoImpl implements FileTransferDao {

	protected Logger log = LogManager.getLogger(FileTransferDaoImpl.class);

	@PersistenceContext
	private EntityManager entityManager;

	@Override
	public String getFileSizeLimit(String fileUploadDownloadLimit) {
		log.info("Inside FileTransferDaoImpl's getFileSizeLimit: " + fileUploadDownloadLimit);
		Session session = null;
		Query query = null;
		List filesDtlsList = new ArrayList<>();
		String fileSize = "";
		String hql = "";
		try {
			session = entityManager.unwrap(Session.class);
			if (fileUploadDownloadLimit.equalsIgnoreCase("uploadeFile")) {
				hql = "SELECT PARAMETER_VALUE FROM Com_Gen_Param_Mst WHERE PARAMETER_NAME ='FILE_UPLOAD_DOWNLOAD_LMT'";// Upload
			} else if (fileUploadDownloadLimit.equalsIgnoreCase("secureFileVault")) {
				hql = "SELECT PARAMETER_VALUE2 FROM Com_Gen_Param_Mst WHERE PARAMETER_NAME ='FILE_UPLOAD_DOWNLOAD_LMT'";// secureFileVaultUpload
			} else {
				hql = "SELECT PARAMETER_VALUE1 FROM Com_Gen_Param_Mst WHERE PARAMETER_NAME ='FILE_UPLOAD_DOWNLOAD_LMT'";// Download
			}
			query = session.createQuery(hql);
			filesDtlsList = query.getResultList();
			if (filesDtlsList.size() > 0) {
				fileSize = String.valueOf(filesDtlsList.get(0));
			}
		} catch (Exception e) {
			log.info("ERROR: SecureFileVaultDaoImpl's getSecureVaultFileUploadPath:", e);
		} catch (Throwable th) {
			log.info("ERROR: SecureFileVaultDaoImpl's getSecureVaultFileUploadPath:", th);
		}
		return fileSize;
	}

	@Override
	public String fetchDownloadDetails(String newVersion, String apFlag) {
		log.info("Inside FileTransferDaoImpl's fetchDownloadDetails: NewVserion=" + newVersion + ", ApFlag=" + apFlag);
		Session session = null;
		Query query = null;
		List<Object[]> ftpAgentRlsVersionDetailsList = new ArrayList<>();
		String details = "";
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "select FILE_BYTE_SIZE, FILE_NAME, SOURCE_FILE_PATH from Ftp_Agent_Rls_Version_Dtl where NEW_AGENT_VERSION =:NEW_VER and AP_FLAG=:AP_FLAG";
			query = session.createQuery(hql);
			query.setParameter("NEW_VER", newVersion);
			query.setParameter("AP_FLAG", apFlag);
			ftpAgentRlsVersionDetailsList = query.getResultList();
			if (ftpAgentRlsVersionDetailsList.size() > 0) {
				for (Object[] obj : ftpAgentRlsVersionDetailsList) {
					details = obj[0] + "~" + obj[1] + "~" + obj[2];
				}
			}
		} catch (Exception ex) {
			log.info("ERROR: FileTransferDaoImpl's fetchDownloadDetails:", ex);
		}
		return details;
	}

	// File Upload API Dao method
	@Override
	public List getUserPasswordList(String userId) {
		log.info("Inside FileTransferDaoImpl's getUserPasswordList: User_Name=" + userId);
		Session session = null;
		Query query = null;
		List ftpSecurePartnerMstDtlsList = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "select User_Password from Ftp_Secure_Partner_Mst where User_Name=:user_name";
			query = session.createQuery(hql);
			query.setParameter("user_name", userId);
			ftpSecurePartnerMstDtlsList = query.getResultList();
		} catch (Exception ex) {
			log.info("ERROR: FileTransferDaoImpl's getUserPasswordList: ", ex);
		}
		return ftpSecurePartnerMstDtlsList;
	}

	@Override
	public List getHomeDirPathList(String userId) {
		log.info("Inside FileTransferDaoImpl's getHomeDirPathList: User_Name=" + userId);
		Session session = null;
		Query query = null;
		List ftpSecurePartnerMstDtlsList = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "select Home_Dir_Path from Ftp_Secure_Partner_Mst where User_Name=:User_Name";
			query = session.createQuery(hql);
			query.setParameter("User_Name", userId);
			ftpSecurePartnerMstDtlsList = query.getResultList();
		} catch (Exception ex) {
			log.info("ERROR: FileTransferDaoImpl's getHomeDirPathList: ", ex);
		}
		return ftpSecurePartnerMstDtlsList;
	}

	@Override
	public long getLatestRequestNo() {
		log.info("Inside FileTransferDaoImpl's getLatestRequestNo: ");
		Session session = null;
		Query query = null;
		List ftpSecurePartnerMstDtlsList = new ArrayList<>();
		long requestNo = 0;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "SELECT max(Request_No) from Ftp_File_Upload_Dtl";
			query = session.createQuery(hql);
			ftpSecurePartnerMstDtlsList = query.getResultList();
			if (ftpSecurePartnerMstDtlsList.size() > 0) {
				requestNo = Utils.safeLong(ftpSecurePartnerMstDtlsList.get(0));
			}
		} catch (Exception ex) {
			log.info("ERROR: FileTransferDaoImpl's getLatestRequestNo: ", ex);
		}
		return requestNo;
	}

	@Override
	@Transactional
	public void saveFileUploadDtlObj(Ftp_File_Upload_Dtl fileUploadDtlObj) {
		log.info("Inside FileTransferDaoImpl's saveFileUploadDtlObj: ", fileUploadDtlObj);
		Session session = null;
		try {
			session = entityManager.unwrap(Session.class);
			session.save(fileUploadDtlObj);
		} catch (Exception ex) {
			log.info("ERROR: FileTransferDaoImpl's saveFileUploadDtlObj: ", ex);
		}
	}

	@Override
	public String getServerIP(String userId) {
		log.info("Inside FileTransferDaoImpl's getServerIP: USER_NAME=" + userId);
		Session session = null;
		Query query = null;
		List serverIPList = new ArrayList<>();
		String serverIP = null;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "SELECT SERVER_IP FROM Web_Portal_Master WHERE MAKER_CD=:USER_NAME";
			query = session.createQuery(hql);
			query.setParameter("USER_NAME", userId);
			serverIPList = query.getResultList();
			if (serverIPList.size() > 0) {
				serverIP = serverIPList.get(0).toString();
			}
		} catch (Exception ex) {
			log.info("ERROR: FileTransferDaoImpl's getServerIP: ", ex);
		}
		return serverIP;
	}

	@Override
	@Transactional
	public void saveFtpServiceRequestObj(Ftp_Service_Request ftpServiceRequestObj) {
		log.info("Inside FileTransferDaoImpl's saveFtpServiceRequestObj: ", ftpServiceRequestObj);
		Session session = null;
		try {
			session = entityManager.unwrap(Session.class);
			session.save(ftpServiceRequestObj);
		} catch (Exception ex) {
			log.info("ERROR: FileTransferDaoImpl's saveFtpServiceRequestObj: ", ex);
		}

	}

}
