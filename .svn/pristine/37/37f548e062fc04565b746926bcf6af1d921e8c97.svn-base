package com.credentek.fantailp.passiveagentdao;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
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
import com.credentek.fantailp.entity.Ftp_Agent_HeartBeat;
import com.credentek.fantailp.entity.Ftp_Agent_Heartbeats_Audit_Trial;
import com.credentek.fantailp.entity.Ftp_Agent_Mst;
import com.credentek.fantailp.entity.Ftp_Agent_Rls_Version_Dtl;
import com.credentek.fantailp.entity.Ftp_Agent_Upgrade_Log;
import com.credentek.fantailp.entity.Ftp_File_Upload_Dtl;
import com.credentek.fantailp.entity.Ftp_Pending_File_Dtl;
import com.credentek.fantailp.entity.Ftp_Service_Request;

@Repository
@Transactional
public class PassiveAgentDaoImpl implements PassiveAgentDao {

	protected Logger log = LogManager.getLogger(PassiveAgentDaoImpl.class);

	@PersistenceContext
	private EntityManager entityManager;

	@Override
	public List<Object[]> getParameterValue() {
		log.info("Inside PassiveAgentDaoImpl's getParameterValue: ");
		Session session = null;
		Query query = null;
		List<Object[]> comGenParamMstDtlsList = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "SELECT PARAMETER_NAME,PARAMETER_VALUE FROM Com_Gen_Param_Mst WHERE ACTIVE_FLAG='Y'";
			query = session.createQuery(hql);

			comGenParamMstDtlsList = query.getResultList();
		} catch (Exception e) {
			log.info("ERROR: PassiveAgentDaoImpl's getParameterValue:", e);
		} catch (Throwable th) {
			log.info("ERROR: PassiveAgentDaoImpl's getParameterValue:", th);
		}
		return comGenParamMstDtlsList;
	}

	@Override
	public List getLatestRequestNumber(long startSequence, long endSequence) {
		log.info("Inside PassiveAgentDaoImpl's getLatestRequestNumber: StartSequence=" + startSequence
				+ ", EndSequence=" + endSequence);
		Session session = null;
		Query query = null;
		List requestNumberList = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "SELECT MAX(REQUEST_NO) FROM Ftp_Service_Request WHERE REQUEST_NO > :REQUEST_NO and REQUEST_NO < :REQUEST_NO1";
			query = session.createQuery(hql);
			query.setParameter("REQUEST_NO", startSequence);
			query.setParameter("REQUEST_NO1", endSequence);
			requestNumberList = query.getResultList();
		} catch (Exception e) {
			log.info("ERROR: PassiveAgentDaoImpl's getLatestRequestNumber:", e);
		} catch (Throwable th) {
			log.info("ERROR: PassiveAgentDaoImpl's getLatestRequestNumber:", th);
		}
		return requestNumberList;
	}

	@Override
	public List executeComProcessAlertDtlQuery(long alertSequence, long endAlertSequence) {
		log.info("Inside PassiveAgentDaoImpl's executeComProcessAlertDtlQuery: AlertSequence=" + alertSequence
				+ ", EndAlertSequence=" + endAlertSequence);
		Session session = null;
		Query query = null;
		List requestNumberList = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "SELECT MAX(ALERT_ID) FROM Com_Process_Alert_Dtl WHERE ALERT_ID > :ALERT_ID AND ALERT_ID < :ALERT_ID1 ";
			query = session.createQuery(hql);
			query.setParameter("ALERT_ID", alertSequence);
			query.setParameter("ALERT_ID1", endAlertSequence);
			requestNumberList = query.getResultList();
		} catch (Exception e) {
			log.info("ERROR: PassiveAgentDaoImpl's executeComProcessAlertDtlQuery:", e);
		} catch (Throwable th) {
			log.info("ERROR: PassiveAgentDaoImpl's executeComProcessAlertDtlQuery:", th);
		}
		return requestNumberList;
	}

	@Override
	public List<Ftp_Agent_Mst> getFtpAgentInfo(String machineName) {
		log.info("Inside PassiveAgentDaoImpl's getFtpAgentInfo: MachineName=" + machineName);
		Session session = null;
		Query query = null;
		List<Ftp_Agent_Mst> ftpAgentMstList = null;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "FROM Ftp_Agent_Mst WHERE MACHINE_NAME =:MACHINE_NAME";
			query = session.createQuery(hql);

			query.setParameter("MACHINE_NAME", machineName);
			ftpAgentMstList = query.getResultList();
		} catch (Exception e) {
			log.info("ERROR: PassiveAgentDaoImpl's getFtpAgentInfo", e);
		} catch (Throwable th) {
			log.info("ERROR: PassiveAgentDaoImpl's getFtpAgentInfo", th);
		}

		return ftpAgentMstList;
	}

	@Override
	public List<Object[]> getFtpAgentRlsVersionDtlsInfo(String apFlag, String versionId) {
		log.info("Inside PassiveAgentDaoImpl's getFtpAgentRlsVersionDtlsInfo, ApFlag = " + apFlag + ", VersionID = "
				+ versionId);
		Session session = null;
		Query query = null;
		List<Object[]> ftpAgentRlsVersionInfoList = null;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "SELECT FILE_NAME, DOWNLOAD_LINK, FILE_BYTE_SIZE FROM Ftp_Agent_Rls_Version_Dtl WHERE AP_FLAG =:AP_FLAG AND NEW_AGENT_VERSION =:NEW_AGENT_VERSION";
			query = session.createQuery(hql);

			query.setParameter("AP_FLAG", apFlag);
			query.setParameter("NEW_AGENT_VERSION", versionId);
			ftpAgentRlsVersionInfoList = query.getResultList();
		} catch (Exception e) {
			log.info("ERROR: PassiveAgentDaoImpl's getFtpAgentInfo", e);
		} catch (Throwable th) {
			log.info("ERROR: PassiveAgentDaoImpl's getFtpAgentInfo", th);
		}

		return ftpAgentRlsVersionInfoList;
	}

	@Override
	public List<Object[]> getFLSHData(String machineName) {
		log.info("Inside PassiveAgentDaoImpl's getFLSHData: MachineName=" + machineName);
		Session session = null;
		Query query = null;
		List<Object[]> ftpServiceRequestDtlsList = null;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "SELECT REQUEST_NO,PROCESSING_STATUS,INSTRUCTION_ID FROM Ftp_Service_Request WHERE PROCESSING_STATUS IN ('C','E','A','X') AND FLSH_COMPLETE_FLAG IS null AND SOURCE_MACHINE_NAME =?0 OR DEST_MACHINE_NAME=?1";
			query = session.createQuery(hql);
			query.setParameter(0, machineName);
			query.setParameter(1, machineName);
			ftpServiceRequestDtlsList = query.getResultList();
		} catch (Exception e) {
			log.info("ERROR: PassiveAgentDaoImpl's getFLSHData", e);
		} catch (Throwable th) {
			log.info("ERROR: PassiveAgentDaoImpl's getFLSHData", th);
		}
		return ftpServiceRequestDtlsList;
	}

	@Override
	@Transactional
	public void updateFtpServiceRequestDtls(long l_request_no) {
		log.info("Inside PassiveAgentDaoImpl's updateFtpServiceRequestDtls: REQUEST NO.=" + l_request_no);
		Session session = null;
		Query query = null;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "UPDATE Ftp_Service_Request SET FLSH_COMPLETE_FLAG ='Y' WHERE REQUEST_NO=?0";
			query = session.createQuery(hql);
			query.setParameter(0, l_request_no);
			int updatedRecordsCount = query.executeUpdate();
			log.info(updatedRecordsCount+" records updated successfully");
		} catch (Exception e) {
			log.info("ERROR: PassiveAgentDaoImpl's updateFtpServiceRequestDtls", e);
		} catch (Throwable th) {
			log.info("ERROR: PassiveAgentDaoImpl's updateFtpServiceRequestDtls", th);
		}
	}

	@Override
	public List<Object[]> getFtpAgentHeartbeatsTotalRecordCount(String machineName) {
		log.info("Inside PassiveAgentDaoImpl's getFtpAgentHeartbeatsTotalRecordCount: " + machineName);
		Session session = null;
		Query query = null;
		List<Object[]> ftpAgentHeartbeatsList = null;
		if (machineName.equalsIgnoreCase("null")) {
			machineName = "";
		}
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "SELECT COUNT(*) FROM Ftp_Agent_HeartBeat WHERE MACHINE_NAME = ?0";
			query = session.createQuery(hql);

			query.setParameter(0, machineName);
			ftpAgentHeartbeatsList = query.getResultList();
		} catch (Exception e) {
			log.info("ERROR: PassiveAgentDaoImpl's getFtpAgentHeartbeatsTotalRecordCount, ", e);
		} catch (Throwable th) {
			log.info("ERROR: PassiveAgentDaoImpl's getFtpAgentHeartbeatsTotalRecordCount, ", th);
		}
		return ftpAgentHeartbeatsList;
	}

	@Override
	@Transactional
	public String saveFtpAgentHeartbeatsDtls(Ftp_Agent_HeartBeat ftpAgentHeartbeatsObj) {
		log.info("Inside PassiveAgentDaoImpl's saveFtpAgentHeartbeatsDtls: ");
		Session session = null;
		String response = "";
		if (ftpAgentHeartbeatsObj != null) {
			try {
				session = entityManager.unwrap(Session.class);
				session.saveOrUpdate(ftpAgentHeartbeatsObj);
				response="SUCCESS";
			} catch (Exception e) {
				log.error("ERROR: PassiveAgentDaoImpl's saveFtpAgentHeartbeatsDtls, ", e);
				response="ERROR";
			} catch (Throwable th) {
				log.error("ERROR: PassiveAgentDaoImpl's saveFtpAgentHeartbeatsDtls, ", th);
				response="ERROR";
			}
		}
		return response;
	}

	@Override
	public String getTokenFromDB(String machineName) {
		log.info("Inside getTokenFromDB: MachineName=" + machineName);
		Session session = null;
		Query query = null;
		String token = "";
		List<String> tokenList = new ArrayList<String>();
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "SELECT TOKEN_INFO FROM Ftp_Agent_Mst where  MACHINE_NAME = ?0 ";
			query = session.createQuery(hql);

			query.setParameter(0, machineName);
			tokenList = query.getResultList();
			if (tokenList.size() > 0) {
				if (tokenList.get(0) != null && !"null".equals(tokenList.get(0))) {
					token = String.valueOf(tokenList.get(0));
				}
			}
		} catch (Exception e) {
			log.info("ERROR: getTokenFromDB:", e);
		} catch (Throwable th) {
			log.info("ERROR: getTokenFromDB:", th);
		}
		return token;
	}

	@Override
	public List<Object[]> getScheduledInstrMstDtls(long p_instrID) {
		log.info("Inside PassiveAgentDaoImpl's getScheduledInstrMstDtls: InstructionID=" + p_instrID);
		Session session = null;
		Query query = null;
		List<Object[]> scheduledInstrMstDtlsList = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "SELECT INSTRUCTION_ID, SOURCE_MACHINE_IP, SOURCE_FOLDER, DEST_MACHINE_IP, DEST_FOLDER, TRANSFER_OPTION, START_DATE, START_TIME, SPECIFIC_END_DATE, END_DATE, FREQUENCY_TYPE, FREQUENCY_VALUE, TIMEOUT_PERIOD, FILE_OPTION, FILE_OPTION_VALUE, TRANSFER_ON_HOLIDAY, INITIAL_RESOURCE_CHECK, MIN_DEST_DISK_SPACE, MIN_NETWORK_BANDWIDTH, TRANSFER_MODE, ENCRYPT_DATA, NO_OF_CHUNKS, CHUNK_SIZE, MAX_THREADS, CHUNK_RETRY_COUNT, FILE_RETRY_COUNT, GENERATE_ALERT, RESOURCE_CHK_FAIL_ALERT, RESOURCE_FAIL_ALERT_TO, FILE_TRANSFER_FAIL_ALERT, FILE_TRF_FAIL_ALERT_TO, TRANSFER_TIMEOUT_ALERT, FILE_TRANSFER_SUCCESS_ALERT, FILE_TRF_SUCCESS_ALERT_TO, EMPTY_FILE_TRF_FLAG, NEXT_EXECUTION_DATE, WORK_IN_PROCESS, DEST_FILE_NAME, LAST_REQUEST_NO ,SOURCE_MACHINE_NAME, DEST_MACHINE_NAME, SOURCE_FILE_NAME, MOVE_SOURCE_FILE_FLAG, MAKER_CD, INCLUDE_SUB_DIRECTORIES, REQUEST_RETRIED_COUNT, FILE_OVERWRITE_FLAG, TRANSFER_TIMEOUT_ALERT_TO, FTP_DEST_CAN_ID, FILE_RETRY_FAIL_ALERT, FILE_RETRY_FAIL_ALERT_TO,coalesce(PRE_SCRIPT,''), coalesce(POST_SCRIPT,''), coalesce(PRE_SCRIPT_EXECUTION_STATUS,'N'), BANK_ID, PRE_SCRIPT_FLAG, POST_SCRIPT_FLAG, PRE_SCRIPT_TIMEOUT, PRTCL_TIMEOUT , ENC_AT_REST_PUBLIC_KEY,ENC_AT_REST_PRIVATE_KEY,ENC_AT_REST_PASSPHRASE,ENC_AT_REST_TYPE,PRESCRIPT_CHECKSUM,POSTSCRIPT_CHECKSUM,DECRYPT_AT_REST_FLAG,ENCRYPT_AT_REST_FLAG,START_EXECUTION_TIME, END_EXECUTION_TIME, INCREMENTAL_FLAG FROM Ftp_Scheduled_Instr_Mst WHERE INSTRUCTION_ID = ?0";
			query = session.createQuery(hql);

			query.setParameter(0, p_instrID);
			scheduledInstrMstDtlsList = query.getResultList();

		} catch (Exception e) {
			log.info("ERROR: PassiveAgentDaoImpl's getScheduledInstrMstDtls:", e);
		} catch (Throwable th) {
			log.info("ERROR: PassiveAgentDaoImpl's getScheduledInstrMstDtls:", th);
		}
		return scheduledInstrMstDtlsList;
	}

	@Override
	@Transactional
	public void saveFtpServiceRequest(Ftp_Service_Request serviceRequest) {
		log.info("Inside PassiveAgentDaoImpl's saveFtpServiceRequest:");
		Session session = null;
		try {
			session = entityManager.unwrap(Session.class);
			session.save(serviceRequest);
			log.info(serviceRequest+", saved successfully.");
		} catch (Exception e) {
			log.info("ERROR: PassiveAgentDaoImpl's saveFtpServiceRequest:", e);
		} catch (Throwable th) {
			log.info("ERROR: PassiveAgentDaoImpl's saveFtpServiceRequest:", th);
		}
	}

	@Override
	@Transactional
	public boolean updateFtpScheduledInstrMstDtls(Date outDate, long p_instrId) {
		log.info("Inside PassiveAgentDaoImpl's updateFtpScheduledInstrMstDtls, OutDate=" + outDate + ", InstructionID="
				+ p_instrId);
		boolean updateStatus = false;
		Session session = null;
		Query query = null;
		int i = 0;
		int updatedRecordsCount = 0;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "UPDATE Ftp_Scheduled_Instr_Mst SET NEXT_EXECUTION_DATE =?0 WHERE INSTRUCTION_ID =?1";
			query = session.createQuery(hql);
			query.setParameter(0, outDate);
			i++;
			query.setParameter(1, p_instrId);
			i++;

			updatedRecordsCount=query.executeUpdate();
			if (updatedRecordsCount > 0) {
				updateStatus = true;
			}
			log.info(updatedRecordsCount+", records updated successfully.");
		} catch (Exception e) {
			log.info("ERROR: PassiveAgentDaoImpl's updateFtpScheduledInstrMstDtls: for field NO.+", i, e);
		} catch (Throwable th) {
			log.info("ERROR: PassiveAgentDaoImpl's updateFtpScheduledInstrMstDtls: for field NO.+", i, th);
		}
		return updateStatus;
	}

	@Override
	public List<Object[]> getFtpScheduledInstrDtlsList(String machineName) {
		log.info("Inside PassiveAgentDaoImpl's getFtpScheduledInstrDtlsList: MachineName=" + machineName);
		Session session = null;
		Query query = null;
		List<Object[]> ftpScheduledInstrDtlsList = null;
		if (machineName.equalsIgnoreCase("null")) {
			machineName = "";
		}
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "SELECT INSTRUCTION_ID , SOURCE_MACHINE_IP, SOURCE_FOLDER, DEST_MACHINE_IP, DEST_FOLDER, START_DATE, START_TIME, END_DATE, FREQUENCY_TYPE, FREQUENCY_VALUE, FILE_OPTION_VALUE, ENCRYPT_DATA, NO_OF_CHUNKS, CHUNK_SIZE, MAX_THREADS, CHUNK_RETRY_COUNT, FILE_RETRY_COUNT, NEXT_EXECUTION_DATE, DEST_FILE_NAME, SOURCE_MACHINE_NAME, DEST_MACHINE_NAME, SOURCE_FILE_NAME, MOVE_SOURCE_FILE_FLAG, INCLUDE_SUB_DIRECTORIES, FILE_OVERWRITE_FLAG, coalesce(PRE_SCRIPT,''), coalesce(POST_SCRIPT,''), coalesce(PRE_SCRIPT_EXECUTION_STATUS,'N'), BANK_ID, PRE_SCRIPT_FLAG, POST_SCRIPT_FLAG, ENC_AT_REST_PUBLIC_KEY,ENC_AT_REST_PRIVATE_KEY,ENC_AT_REST_PASSPHRASE,ENC_AT_REST_TYPE,DECRYPT_AT_REST_FLAG,ENCRYPT_AT_REST_FLAG,START_EXECUTION_TIME, END_EXECUTION_TIME, SCHEDULE_TYPE, INCREMENTAL_FLAG FROM Ftp_Scheduled_Instr_Mst WHERE ACTIVE_FLAG = 'Y' and END_DATE > ?0 and (SOURCE_MACHINE_NAME =?1 OR DEST_MACHINE_NAME =?2)";
			query = session.createQuery(hql);

			query.setParameter(0, new Date());
			query.setParameter(1, machineName);
			query.setParameter(2, machineName);
			ftpScheduledInstrDtlsList = query.getResultList();
		} catch (Exception e) {
			log.info("ERROR: PassiveAgentDaoImpl's getFtpScheduledInstrDtlsList, ", e);
		} catch (Throwable th) {
			log.info("ERROR: PassiveAgentDaoImpl's getFtpScheduledInstrDtlsList, ", th);
		}
		return ftpScheduledInstrDtlsList;
	}

	@Override
	public List<Object[]> getFtpAgentDtlsList(String sourceMachineName) {
		log.info("Inside PassiveAgentDaoImpl's getFtpAgentDtlsList: MachineName=" + sourceMachineName);
		Session session = null;
		Query query = null;
		List<Object[]> ftpAgentDtlsList = null;
		if (sourceMachineName.equalsIgnoreCase("null")) {
			sourceMachineName = "";
		}
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "SELECT AGENT_VERSION,AGENT_PORT_NO, ENCRYPTION_KEY, FQDN_FLAG, FQDN_NAME, MACHINE_IP_DR_FLAG, MACHINE_IP_DR, NETWORK_TYPE, DMZ_NETWORK_FLAG, DMZ_IP, DMZ_FQDN, DMZ_INTERNAL_IP, BIN_AREA_PATH, MACHINE_OS FROM Ftp_Agent_Mst WHERE MACHINE_NAME = ?0";
			query = session.createQuery(hql);

			query.setParameter(0, sourceMachineName);
			ftpAgentDtlsList = query.getResultList();
		} catch (Exception e) {
			log.info("ERROR: PassiveAgentDaoImpl's getFtpAgentDtlsList, ", e);
		} catch (Throwable th) {
			log.info("ERROR: PassiveAgentDaoImpl's getFtpAgentDtlsList, ", th);
		}
		return ftpAgentDtlsList;
	}

	@Override
	public List<Object[]> getFtpScriptDtlsList(String scriptId) {
		log.info("Inside PassiveAgentDaoImpl's getFtpScriptDtlsList: ScriptId=" + scriptId);
		Session session = null;
		Query query = null;
		List<Object[]> ftpAgentDtlsList = null;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "SELECT SCRIPT_ID, SCRIPT, SCRIPT_LENGTH, SCRIPT_MD5, SCRIPT_CMD_FLAG, CMD_LINE_PARAMETER, SCRIPT_FILE_NAME, RETRY_COUNT, RETRY_INTERVAL, CONNECTION_TIMEOUT,SOURCE_MACHINE_NAME, SCRIPT_NAME,PARENT_ACTIVITY_ID,parentActivityType FROM Ftp_Script_Mst WHERE AUTH_STATUS = 'A' AND ACTIVE_FLAG = 'Y' AND SCRIPT_ID =:SCRIPT_ID";
			query = session.createQuery(hql);

			if (!scriptId.equalsIgnoreCase("null")) {
				query.setParameter("SCRIPT_ID", Long.valueOf(scriptId));
			} else {
				query.setParameter("SCRIPT_ID", Long.valueOf("0"));
			}

			ftpAgentDtlsList = query.getResultList();
		} catch (Exception e) {
			log.info("ERROR: PassiveAgentDaoImpl's getFtpScriptDtlsList, ", e);
		} catch (Throwable th) {
			log.info("ERROR: PassiveAgentDaoImpl's getFtpScriptDtlsList, ", th);
		}
		return ftpAgentDtlsList;
	}

	@Override
	public List getFtpServiceRequestDtlsList(long instructionId) {
		log.info("Inside PassiveAgentDaoImpl's getFtpServiceRequestDtlsList: InstructionId=" + instructionId);
		Session session = null;
		Query query = null;
		List ftpServiceRequestDtlsList = null;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "SELECT MAX(REQUEST_NO) FROM Ftp_Service_Request WHERE INSTRUCTION_ID =:INSTRUCTION_ID";
			query = session.createQuery(hql);

			query.setParameter("INSTRUCTION_ID", instructionId);
			ftpServiceRequestDtlsList = query.getResultList();
		} catch (Exception e) {
			log.info("ERROR: PassiveAgentDaoImpl's getFtpServiceRequestDtlsList, ", e);
		} catch (Throwable th) {
			log.info("ERROR: PassiveAgentDaoImpl's getFtpServiceRequestDtlsList, ", th);
		}
		return ftpServiceRequestDtlsList;
	}

	@Override
	public List<Long> getFtpGlobalParamDtlsList(String parameterName) {
		log.info("Inside PassiveAgentDaoImpl's getFtpGlobalParamDtlsList: ParameterName=" + parameterName);
		Session session = null;
		Query query = null;
		List<Long> ftpGlobalParamDtlsList = null;
		if (parameterName.equalsIgnoreCase("null")) {
			parameterName = "";
		}
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "SELECT PARAMETER_VALUE FROM Ftp_Global_Param_Mst WHERE PARAMETER_NAME =:PARAMETER_NAME";
			query = session.createQuery(hql);

			query.setParameter("PARAMETER_NAME", parameterName);
			ftpGlobalParamDtlsList = query.getResultList();
		} catch (Exception e) {
			log.info("ERROR: PassiveAgentDaoImpl's getFtpGlobalParamDtlsList, ", e);
		} catch (Throwable th) {
			log.info("ERROR: PassiveAgentDaoImpl's getFtpGlobalParamDtlsList, ", th);
		}
		return ftpGlobalParamDtlsList;
	}

	@Override
	@Transactional
	public void updateFtpScheduledInstrMstDetails(String machineName) {
		log.info("Inside PassiveAgentDaoImpl's updateFtpScheduledInstrMstDetails: MachineName=" + machineName);
		Session session = null;
		Query query = null;
		int updatedRecordsCount = 0;
		if (machineName.equalsIgnoreCase("null")) {
			machineName = "";
		}
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "UPDATE Ftp_Scheduled_Instr_Mst SET ACTIVE_FLAG = 'N' WHERE ACTIVE_FLAG = 'Y' and END_DATE < ?0 AND (SOURCE_MACHINE_NAME =?1 OR DEST_MACHINE_NAME =?2)";
			query = session.createQuery(hql);

			query.setParameter(0, new Date());
			query.setParameter(1, machineName);
			query.setParameter(2, machineName);
			updatedRecordsCount = query.executeUpdate();
			log.info(updatedRecordsCount + ", records updated successfully.");
		} catch (Exception e) {
			log.info("ERROR: PassiveAgentDaoImpl's updateFtpScheduledInstrMstDetails, ", e);
		} catch (Throwable th) {
			log.info("ERROR: PassiveAgentDaoImpl's updateFtpScheduledInstrMstDetails, ", th);
		}
	}

	@Override
	@Transactional
	public boolean updateAgentInfo(Integer cpu_count, double memory_size, double free_disk_space, String agentVersion,
			String agent_binpath, String agent_name, String agent_javaPath, String agent_javaVersion,
			String encryptKeyLen, String encKeyProvider, String encKeyFlag, String encType, String versionDate) {
		log.info("Inside the PassiveAgentDaoImpl's updateAgentInfo: MachineName="+agent_name);
		boolean updateQueryStatus = false;
		int updatedRecordsCount = 0;
		Session session = null;
		Query query = null;
		String hql = "";
		Date verDate = Utils.stringToDate(versionDate, "dd-MMM-yyyy");
		try {
			session = entityManager.unwrap(Session.class);
			hql = "UPDATE Ftp_Agent_Mst set CPU_COUNT=?1,MEMORY_SIZE=?2,FREE_DISK_SPACE=?3,AGENT_VERSION=?4,BIN_AREA_PATH=?5,JAVA_PATH=?6,"
					+ "JAVA_VERSION=?7,ENCRYPTION_LENGTH=?8,KEY_PROVIDER=?9,KEY_ENC_FLAG=?10,ENCRYPTION_TYPE=?11,NEXT_VERSION_DATE=?12 "
					+ "where MACHINE_NAME=?13";
			query = session.createQuery(hql);
			query.setParameter(1, cpu_count);
			query.setParameter(2, memory_size);
			query.setParameter(3, free_disk_space);
			query.setParameter(4, agentVersion);
			query.setParameter(5, agent_binpath);
			query.setParameter(6, agent_javaPath);
			query.setParameter(7, agent_javaVersion);
			query.setParameter(8, encryptKeyLen);
			query.setParameter(9, encKeyProvider);
			query.setParameter(10, encKeyFlag);
			query.setParameter(11, encType);
			query.setParameter(12, verDate);
			query.setParameter(13, agent_name);

			updatedRecordsCount = query.executeUpdate();
			if (updatedRecordsCount > 0) {
				updateQueryStatus = true;
			}
			log.info(updatedRecordsCount + ", records updated successfully.");
		} catch (Exception e) {
			log.info("ERROR: PassiveAgentDaoImpl's updateAgentInfo, ", e);
		} catch (Throwable th) {
			log.info("ERROR: PassiveAgentDaoImpl's updateAgentInfo, ", th);
		}
		return updateQueryStatus;
	}

	@Override
	@Transactional
	public boolean UpdateFilesDtlStatus(String filename, long fileSize, long fileCnt, long requestId) {
		log.info("Inside the PassiveAgentDaoImpl's UpdateFilesDtlStatus: RequestId="+requestId);
		boolean updateStatus = false;
		int updatedRecordsCount = 0;
		String errorMsg = "";
		Session session = null;
		Query query = null;
		int i = 0;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "UPDATE Ftp_Service_Request SET FLSH_COMPLETE_FLAG ='Y', RESP_FILE_NAME = ?0, RESP_FILE_SIZE = ?1, RESP_FILE_COUNT = ?2 WHERE REQUEST_NO =?3";
			query = session.createQuery(hql);
			query.setParameter(0, filename);
			i++;
			query.setParameter(1, fileSize);
			i++;
			query.setParameter(2, fileCnt);
			i++;
			query.setParameter(3, requestId);
			i++;
			updatedRecordsCount = query.executeUpdate();
			if (updatedRecordsCount > 0) {
				updateStatus = true;
				errorMsg = String.format("REQID[%d] : File Details updated Successfully", requestId);
				log.info(errorMsg);
			}
			log.info(updatedRecordsCount + ", records updated successfully.");
		} catch (Exception e) {
			errorMsg = String.format(
					"Exception while Updating Entries at table FTP_FILE_UPLOAD_DTL. ErrMsg=%s, Field No = %d. ",
					e.getMessage(), i);
			log.error(errorMsg);
		} catch (Throwable th) {
			errorMsg = String.format(
					"Exception while Updating Entries at table FTP_FILE_UPLOAD_DTL. ErrMsg=%s, Field No = %d. ",
					th.getMessage(), i);
			log.error(errorMsg);
		}
		return updateStatus;
	}

	@Override
	public List getFtpFileUploadDtlTotalRecordCount(long p_requestNO, long p_chunkNo) {
		log.info("Inside StatProcessingDaoImpl's getFtpFileUploadDtlTotalRecordCount: Request NO.=" + p_requestNO
				+ ", Chunk No.=" + p_chunkNo);
		Session session = null;
		Query query = null;
		List ftpFileUploadDtlTotalRecordList = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "SELECT COUNT(*) FROM Ftp_File_Upload_Dtl WHERE REQUEST_NO=:REQUEST_NO AND CHUNK_NO=:CHUNK_NO";
			query = session.createQuery(hql);
			query.setParameter("REQUEST_NO", p_requestNO); // REQUEST_NO
			query.setParameter("CHUNK_NO", p_chunkNo); // CHUNK_NO
			ftpFileUploadDtlTotalRecordList = query.getResultList();
		} catch (Exception e) {
			log.info("ERROR: StatProcessingDaoImpl's getFtpFileUploadDtlTotalRecordCount:", e);
		} catch (Throwable th) {
			log.info("ERROR: StatProcessingDaoImpl's getFtpFileUploadDtlTotalRecordCount:", th);
		}
		return ftpFileUploadDtlTotalRecordList;
	}

	@Override
	@Transactional
	public void saveFileUploadDtlObj(Ftp_File_Upload_Dtl fileUploadDtlObj) {
		log.info("Inside StatProcessingDaoImpl's saveFileUploadDtlObj: " + fileUploadDtlObj);
		Session session = null;
		try {
			session = entityManager.unwrap(Session.class);
			session.save(fileUploadDtlObj);
			log.info(fileUploadDtlObj + ", saved successfully.");
		} catch (Exception e) {
			log.info("ERROR: StatProcessingDaoImpl's saveFileUploadDtlObj:", e);
		} catch (Throwable th) {
			log.info("ERROR: StatProcessingDaoImpl's saveFileUploadDtlObj:", th);
		}
	}

	@Override
	@Transactional
	public boolean updateFileUploadDtlQuery1(long p_chunkSize, String p_sourceTimeCutStTime,
			String p_sourceTimeCutEndTime, String p_sourceTimeXmitStTime, String p_sourceTimeXmitEndTime,
			long p_sourceByteXmit, long p_sourceThreadID, double p_sourceChunkPercentage, String m_sourceChunkStatus,
			String m_errorCD, int p_srcChunkRetryCnt, long p_requestNO, long p_chunkNo) {
		log.info("Inside StatProcessingDaoImpl's updateFileUploadDtlQuery1: RequestNO="+p_requestNO+", ChunkNO="+p_chunkNo);
		boolean updateStatus = false;
		int updateRecordsCount = 0;
		Session session = null;
		Query query = null;
		int i = 0;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "UPDATE Ftp_File_Upload_Dtl SET CHUNK_SIZE=:CHUNK_SIZE, SRC_CUT_START_TIME=:SRC_CUT_START_TIME, SRC_CUT_END_TIME=:SRC_CUT_END_TIME, "
					+ "SRC_TRF_START_TIME=:SRC_TRF_START_TIME, SRC_TRF_END_TIME=:SRC_TRF_END_TIME, SRC_BYTES_SENT=:SRC_BYTES_SENT, SRC_THREAD_ID=:SRC_THREAD_ID,"
					+ "SRC_BYTES_SENT_PCT=:SRC_BYTES_SENT_PCT, SRC_FILE_TRF_STATUS=:SRC_FILE_TRF_STATUS, SRC_EXCEPTION_CD=:SRC_EXCEPTION_CD, "
					+ "SRC_CHUNK_RETRY_CNT=:SRC_CHUNK_RETRY_CNT WHERE REQUEST_NO=:REQUEST_NO AND CHUNK_NO=:CHUNK_NO";
			query = session.createQuery(hql);
			query.setParameter("CHUNK_SIZE", p_chunkSize); // CHUNK_SIZE
			i++;
			query.setParameter("SRC_CUT_START_TIME", p_sourceTimeCutStTime); // SRC_CUT_START_TIME
			i++;
			query.setParameter("SRC_CUT_END_TIME", p_sourceTimeCutEndTime); // SRC_CUT_END_TIME
			i++;
			query.setParameter("SRC_TRF_START_TIME", p_sourceTimeXmitStTime); // SRC_TRF_START_TIME
			i++;
			query.setParameter("SRC_TRF_END_TIME", p_sourceTimeXmitEndTime); // SRC_TRF_END_TIME
			i++;
			query.setParameter("SRC_BYTES_SENT", p_sourceByteXmit); // SRC_BYTES_SENT
			i++;
			query.setParameter("SRC_THREAD_ID", p_sourceThreadID); // SRC_THREAD_ID
			i++;
			query.setParameter("SRC_BYTES_SENT_PCT", p_sourceChunkPercentage); // SRC_BYTES_SENT_PCT
			i++;
			query.setParameter("SRC_FILE_TRF_STATUS", m_sourceChunkStatus); // SRC_FILE_TRF_STATUS
			i++;
			query.setParameter("SRC_EXCEPTION_CD", m_errorCD); // SRC_EXCEPTION_CD
			i++;
			query.setParameter("SRC_CHUNK_RETRY_CNT", p_srcChunkRetryCnt); // SRC_CHUNK_RETRY_CNT
			i++;
			query.setParameter("REQUEST_NO", p_requestNO); // REQUEST_NO
			i++;
			query.setParameter("CHUNK_NO", p_chunkNo); // CHUNK_NO
			i++;

			updateRecordsCount = query.executeUpdate();
			if (updateRecordsCount > 0) {
				updateStatus = true;
			}
			log.info(updateRecordsCount + ", records updated successfully.");
		} catch (Exception e) {
			log.info("ERROR: StatProcessingDaoImpl's updateFileUploadDtlQuery1: for InputField="+i, e);
		} catch (Throwable th) {
			log.info("ERROR: StatProcessingDaoImpl's updateFileUploadDtlQuery1: for InputField="+i, th);
		}
		return updateStatus;
	}

	@Override
	@Transactional
	public boolean updateFileUploadDtlQuery2(long p_chunkSize, String p_destTimeRecStTime, String p_destTimeRecEndTime,
			String p_destTimeMergeStTime, String p_destTimeMergeEndTime, long p_destByteRecv, long p_destThreadID,
			double p_destChunkPercentage, String m_destChunkStatus, String m_errorCD, int p_srcChunkRetryCnt,
			long p_requestNO, long p_chunkNo) {
		log.info("Inside StatProcessingDaoImpl's updateFileUploadDtlQuery2: RequestNO="+p_requestNO+", ChunkNO="+p_chunkNo);
		boolean updateStatus = false;
		int updateRecordsCount = 0;
		Session session = null;
		Query query = null;
		String token = "";
		int i = 0;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "UPDATE Ftp_File_Upload_Dtl SET CHUNK_SIZE=:CHUNK_SIZE, DEST_RCV_START_TIME=:DEST_RCV_START_TIME, DEST_RCV_END_TIME=:DEST_RCV_END_TIME, "
					+ "DEST_MRG_START_TIME=:DEST_MRG_START_TIME, DEST_MRG_END_TIME=:DEST_MRG_END_TIME, DEST_BYTES_RECEIVED=:DEST_BYTES_RECEIVED, DEST_THREAD_ID=:DEST_THREAD_ID,"
					+ "DEST_BYTES_RECEIVED_PCT=:DEST_BYTES_RECEIVED_PCT, DEST_FILE_TRF_STATUS=:DEST_FILE_TRF_STATUS, DEST_EXCEPTION_CD=:DEST_EXCEPTION_CD,"
					+ "SRC_CHUNK_RETRY_CNT=:SRC_CHUNK_RETRY_CNT WHERE REQUEST_NO=:REQUEST_NO AND CHUNK_NO=:CHUNK_NO";
			query = session.createQuery(hql);
			query.setParameter("CHUNK_SIZE", p_chunkSize); // CHUNK_SIZE
			i++;
			query.setParameter("DEST_RCV_START_TIME", p_destTimeRecStTime); // DEST_RCV_START_TIME
			i++;
			query.setParameter("DEST_RCV_END_TIME", p_destTimeRecEndTime); // DEST_RCV_END_TIME
			i++;
			query.setParameter("DEST_MRG_START_TIME", p_destTimeMergeStTime); // DEST_MRG_START_TIME
			i++;
			query.setParameter("DEST_MRG_END_TIME", p_destTimeMergeEndTime); // DEST_MRG_END_TIME
			i++;
			query.setParameter("DEST_BYTES_RECEIVED", p_destByteRecv); // DEST_BYTES_RECEIVED
			i++;
			query.setParameter("DEST_THREAD_ID", p_destThreadID); // DEST_THREAD_ID
			i++;
			query.setParameter("DEST_BYTES_RECEIVED_PCT", p_destChunkPercentage); // DEST_BYTES_RECEIVED_PCT
			i++;
			query.setParameter("DEST_FILE_TRF_STATUS", m_destChunkStatus); // DEST_FILE_TRF_STATUS
			i++;
			query.setParameter("DEST_EXCEPTION_CD", m_errorCD); // DEST_EXCEPTION_CD
			i++;
			query.setParameter("SRC_CHUNK_RETRY_CNT", p_srcChunkRetryCnt); // SRC_CHUNK_RETRY_CNT
			i++;
			query.setParameter("REQUEST_NO", p_requestNO); // REQUEST_NO
			i++;
			query.setParameter("CHUNK_NO", p_chunkNo); // CHUNK_NO
			i++;
			
			updateRecordsCount = query.executeUpdate();
			if (updateRecordsCount > 0) {
				updateStatus = true;
			}
			log.info(updateRecordsCount + ", records updated successfully.");
		} catch (Exception e) {
			log.info("ERROR: StatProcessingDaoImpl's updateFileUploadDtlQuery2: for InputField="+i, e);
		} catch (Throwable th) {
			log.info("ERROR: StatProcessingDaoImpl's updateFileUploadDtlQuery2: for InputField="+i, th);
		}
		return updateStatus;
	}

	@Override
	public List<String> getPubKeyFromDB(String machineName) {
		log.info("Inside StatProcessingDaoImpl's getPubKeyFromDB: MachineName=" + machineName);
		Session session = null;
		Query query = null;
		List<String> publicKeyFromDBList = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "SELECT ENCRYPTION_KEY FROM Ftp_Agent_Mst where  MACHINE_NAME = ?0";
			query = session.createQuery(hql);

			query.setParameter(0, machineName);
			publicKeyFromDBList = query.getResultList();

		} catch (Exception e) {
			log.info("ERROR: PassiveAgentDaoImpl's getPubKeyFromDB:", e);
		} catch (Throwable th) {
			log.info("ERROR: PassiveAgentDaoImpl's getPubKeyFromDB:", th);
		}
		return publicKeyFromDBList;
	}

	@Override
	@Transactional
	public String storeToken(String publicKey, String machineName) {
		log.info("Inside StatProcessingDaoImpl's storeToken: MachineName=" + machineName + ", Public Key=" + publicKey);
		Session session = null;
		Query query = null;
		String tokenStoreStatus = null;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "UPDATE Ftp_Agent_Mst set TOKEN_INFO =:TOKEN_INFO  where  MACHINE_NAME =:MACHINE_NAME";
			query = session.createQuery(hql);
			query.setParameter("TOKEN_INFO", publicKey);
			query.setParameter("MACHINE_NAME", machineName);
			
			int recordUpdateCount = query.executeUpdate();
			if(recordUpdateCount>0) {
				log.info("Token Updated for " + recordUpdateCount + " records");
				tokenStoreStatus = "Token Stored in database Successfully..";
			}
		} catch (Exception e) {
			log.info("ERROR: Exception while Selecting Entries at table FTP_AGENT_MST.  ErrMsg=", e.getMessage());
		} catch (Throwable th) {
			log.info("ERROR: PassiveAgentDaoImpl's storeToken:", th);
		}
		return tokenStoreStatus;
	}

	@Override
	public List<Ftp_Agent_Mst> getAgentDtl(String machineName) {
		log.info("Inside getAgentDtl: MachineName=" + machineName );
		List<Ftp_Agent_Mst> lst = new ArrayList();
		Session session =null;
		Query query = null;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "FROM Ftp_Agent_Mst WHERE MACHINE_NAME=:machineName";
			query = session.createQuery(hql);
			
			query.setParameter("machineName", machineName);
			
			lst = query.getResultList();
			
		} catch (Exception e) {
			log.info("ERROR: Inside getAgentDtl.  ErrMsg=", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside getAgentDtl:", th);
		}
		return lst;
	}

	@Override
	public String updateMGVesion(String agentName, String mgUpgrdVersion) {
		log.info("Inside updateMGVesion=" + agentName);
		String result = "";
		try {
			Session session = null;
			Query query = null;

			session = entityManager.unwrap(Session.class);
			String hql = "UPDATE Ftp_Agent_Mst set mgConsoleVersion =:mgUpgrdVersion  where  MACHINE_NAME =:agentName";
			query = session.createQuery(hql);
			query.setParameter("agentName", agentName);
			query.setParameter("mgUpgrdVersion", mgUpgrdVersion);

			int cnt = query.executeUpdate();

			result = cnt + " Recoed update successfully.";
		} catch (Exception e) {
			log.info("ERROR: Inside updateMGVesion.", e);
			result = "error";
		} catch (Throwable th) {
			log.info("ERROR: Inside updateMGVesion:", th);
			result = "error";
		}
		return result;
	}

	@Override
	public List<Ftp_Agent_Rls_Version_Dtl> fetchDirPath(long agentServerId, String version, String module) {
		log.info("Inside fetchDirPath.");
		Session session = null;
		Query query = null;
		List<Ftp_Agent_Rls_Version_Dtl> resLst = new ArrayList<>();
		try {

			session = entityManager.unwrap(Session.class);

			String hql = "FROM Ftp_Agent_Rls_Version_Dtl WHERE AGENT_SERVER_ID=:agentID AND NEW_AGENT_VERSION=:version AND MODULE=:module";
			query = session.createQuery(hql);

			query.setParameter("agentID", agentServerId);
			query.setParameter("version", version);
			query.setParameter("module", module);

			resLst = query.getResultList();

		} catch (Exception e) {
			log.info("ERROR: Inside fetchDirPath.", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside fetchDirPath:", th);
		}
		return resLst;
	}

	@Override
	public void updateAgentMst(String agentID, String vesion) {
		log.info("Inside updateMGVesion=" + agentID);
		String result = "";
		try {
			Session session = null;
			Query query = null;

			session = entityManager.unwrap(Session.class);
			String hql = "UPDATE Ftp_Agent_Mst set nxtMGConsoleVer =:mgUpgrdVersion ,nxtMGUgrdDate=:date where  AGENT_SERVER_ID =:agentID";
			query = session.createQuery(hql);
			query.setParameter("agentID", Utils.safeLong(agentID));
			query.setParameter("mgUpgrdVersion", vesion);
			query.setParameter("date", new Date());

			int cnt = query.executeUpdate();

			result = cnt + " Recoed update successfully.";
			log.info(result);
		} catch (Exception e) {
			log.info("ERROR: Inside updateMGVesion.", e);
			result = "error";
		} catch (Throwable th) {
			log.info("ERROR: Inside updateMGVesion:", th);
			result = "error";
		}
	}

	@Override
	public void updateAgentAuditTrail(String agentName, String status, String remark, String downloadVersion,
			String donwloadURL,String module) {
		log.info("Inside updateAgentAuditTrail=" + agentName);
		try {
			Session session=null;
			session = entityManager.unwrap(Session.class);
			
			Ftp_Agent_Upgrade_Log agentLog = new Ftp_Agent_Upgrade_Log();
			
			agentLog.setMachine_name(agentName);
			agentLog.setStatus(status);
			agentLog.setInserted_date(new Date());
			agentLog.setModule(module);
			//agentLog.setDownload_url(donwloadURL);
			agentLog.setRemarks(remark);
			
			//session.save(agentLog);
			
			String sqlStatement = session.save(agentLog).toString();
			log.debug("SQL Statement: {}", sqlStatement);

		} catch (Exception e) {
			log.info("ERROR: Inside updateAgentAuditTrail.", e);

		} catch (Throwable th) {
			log.info("ERROR: Inside updateAgentAuditTrail:", th);
		}

	}

	@Override
	public List<String[]> getSourceAndDestNameFromScheduleMst(String machine_IP, String machineName) {
		log.info("Inside getSourceAndDestNameFromScheduleMst=" + machineName);
		List<String[]> lst = new ArrayList<>();
		try {
			Session session=null;
			session = entityManager.unwrap(Session.class);
			
			String hql = "SELECT SOURCE_MACHINE_NAME,DEST_MACHINE_NAME FROM Ftp_Scheduled_Instr_Mst WHERE SOURCE_MACHINE_IP=:machineIP AND SOURCE_MACHINE_NAME=:machineName AND ACTIVE_FLAG='Y'";
			Query query = session.createQuery(hql);
			
			query.setParameter("machineIP", machine_IP);
			query.setParameter("machineName", machineName);

			lst = query.getResultList();

		} catch (Exception e) {
			log.info("ERROR: Inside getSourceAndDestNameFromScheduleMst.", e);

		} catch (Throwable th) {
			log.info("ERROR: Inside getSourceAndDestNameFromScheduleMst:", th);
		}
		
		return lst;
	}
	
	@Override
	public long getActiveAgentTotalSchduled(String machineName) {

		Session session = null;
		Query query = null;
		String sql1 = null;
		String sql2 = null;
		String sql3 = null;
		String sql4 = null;
		long sqlCount1 = 0;
		long sqlCount2 = 0;
		long sqlCount3 = 0;
		long sqlCount4 = 0;
		long totalSqlCount = 0;
		List<Object[]> list = null;
		try {

			session = entityManager.unwrap(Session.class);

			sql1 = "FROM Ftp_Schedule_Email_Download_Mst WHERE machineName=:machineName AND nextExecutionDate <= :NEXT_EXECUTION_DATE AND nextExecutionDate <= endDate AND workInProcess <> 'Y' AND activeFlag = 'Y' ORDER BY nextExecutionDate";
			query = session.createQuery(sql1);
			query.setParameter("machineName", machineName);
			query.setParameter("NEXT_EXECUTION_DATE", new Timestamp(new Date().getTime()));
			list = query.getResultList();
			sqlCount1 = Utils.safeLong(list.size());

			sql2 = "FROM Ftp_Schedule_Email_Upload_Mst WHERE machineName=:machineName AND nextExecutionDate <= :NEXT_EXECUTION_DATE AND nextExecutionDate <= endDate AND workInProcess <> 'Y' AND activeFlag = 'Y' ORDER BY nextExecutionDate";
			query = session.createQuery(sql2);
			query.setParameter("machineName", machineName);
			query.setParameter("NEXT_EXECUTION_DATE", new Timestamp(new Date().getTime()));
			list = query.getResultList();
			sqlCount2 = Utils.safeLong(list.size());

			sql3 = "FROM Ftp_Scheduled_Inster_Mst WHERE SOURCE_MACHINE_NAME=:machineName AND NEXT_EXECUTION_DATE <= :NEXT_EXECUTION_DATE AND NEXT_EXECUTION_DATE <= END_DATE AND WORK_IN_PROCESS <> 'Y' AND ACTIVE_FLAG = 'Y' AND AP_MODE = 'Y' ORDER BY NEXT_EXECUTION_DATE,REQUEST_RETRIED_COUNT";
			query = session.createQuery(sql3);
			query.setParameter("machineName", machineName);
			query.setParameter("NEXT_EXECUTION_DATE", new Timestamp(new Date().getTime()));
			list = query.getResultList();
			sqlCount3 = Utils.safeLong(list.size());

			sql4 = "FROM Ftp_Script_Mst WHERE SOURCE_MACHINE_NAME=:machineName AND nextExecutionDate <= :NEXT_EXECUTION_DATE AND nextExecutionDate <= END_DATE AND WORK_IN_PROCESS <> 'Y' AND ACTIVE_FLAG = 'Y' ORDER BY nextExecutionDate";
			query = session.createQuery(sql4);
			query.setParameter("machineName", machineName);
			query.setParameter("NEXT_EXECUTION_DATE", new Timestamp(new Date().getTime()));
			list = query.getResultList();
			sqlCount4 = Utils.safeLong(list.size());

			totalSqlCount = sqlCount1 + sqlCount2 + sqlCount3 + sqlCount4;

		} catch (Exception e) {
			log.error("Exception in getActiveAgentTotalSchulded : ", e);
		} finally {
			if (session.isOpen()) {
				session.close();
				entityManager.close();
			}
		}

		return totalSqlCount;
	}

	@Override
	public String saveFtpAgentHeartbeatsAuditTrial(Ftp_Agent_Heartbeats_Audit_Trial ftpAgentHeartBeatsAuditTrialObj) {

		log.info("Inside PassiveAgentDaoImpl's saveFtpAgentHeartbeatsAuditTrial : " );
		Session session = null;
		String response = "";
		if (ftpAgentHeartBeatsAuditTrialObj != null) {
			try {
				session = entityManager.unwrap(Session.class);
				session.save(ftpAgentHeartBeatsAuditTrialObj);
				response = "SUCCESS";
			} catch (Exception e) {
				log.info("ERROR: PassiveAgentDaoImpl's saveFtpAgentHeartbeatsAuditTrial, ", e);
				response = "ERROR";
			} catch (Throwable th) {
				log.info("ERROR: PassiveAgentDaoImpl's saveFtpAgentHeartbeatsAuditTrial, ", th);
				response = "ERROR";
			} finally {
				if (session.isOpen()) {
					session.close();
					entityManager.close();
				}
			}
		}
		return response;

	}

	@Override
	public List<Object[]> getAgentDataByName(String machineName) {
		
		log.info("Inside getAgentDataByName = " + machineName);
		List<Object[]> list = new ArrayList<>();
		try {
			Session session=null;
			session = entityManager.unwrap(Session.class);
			
			String hql = "SELECT AGENT_SERVER_ID,MACHINE_IP,MACHINE_NAME,MACHINE_OS,AGENT_PORT_NO,AGENT_VERSION,BANK_ID FROM Ftp_Agent_Mst WHERE MACHINE_NAME=:machineName";
			Query query = session.createQuery(hql);
			query.setParameter("machineName", machineName);
			list = query.getResultList();

		} catch (Exception e) {
			log.info("ERROR: Inside getSourceAndDestNameFromScheduleMst.", e);

		} catch (Throwable th) {
			log.info("ERROR: Inside getSourceAndDestNameFromScheduleMst:", th);
		}
		
		return list;
	}

	@Override
	public String saveFileListDtl(List<Ftp_Pending_File_Dtl> fileList) {

		log.info("Inside PassiveAgentDaoImpl's saveFileListDtl() : ");
		Session session = null;
		String response = "";
		if (!fileList.isEmpty()) {
			try {
				session = entityManager.unwrap(Session.class);
				for (Ftp_Pending_File_Dtl fileDetail : fileList) {
					session.save(fileDetail);
				}
				response = "SUCCESS";
			} catch (Exception e) {
				log.info("ERROR: PassiveAgentDaoImpl's saveFileListDtl() ", e);
				response = "ERROR";
			} catch (Throwable th) {
				log.info("ERROR: PassiveAgentDaoImpl's saveFileListDtl() ", th);
				response = "ERROR";
			} finally {
				if (session.isOpen()) {
					session.close();
					entityManager.close();
				}
			}
		}
		return response;
	}

}
