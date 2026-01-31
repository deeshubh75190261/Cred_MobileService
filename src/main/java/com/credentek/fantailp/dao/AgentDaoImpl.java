package com.credentek.fantailp.dao;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.persistence.*;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.json.JSONObject;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.credentek.fantailp.common.Utils;
import com.credentek.fantailp.entity.Com_Alert_Template_Mst;
import com.credentek.fantailp.entity.Com_Gen_Param_Mst;
import com.credentek.fantailp.entity.Ftp_Agent_HeartBeat;
import com.credentek.fantailp.entity.Ftp_Agent_Mst;
import com.credentek.fantailp.entity.Ftp_Cust_Service_Request;
import com.credentek.fantailp.entity.Ftp_Service_Request;
import com.credentek.fantailp.entity.Ftp_User_Mapping;
import com.credentek.fantailp.entity.Ftp_User_Mst;
import com.credentek.fantailp.model.FtpUserMapModel;
import com.credentek.fantailp.model.FtpUserMstModel;
import com.credentek.fantailp.model.NotificationModel;

@Repository
@Transactional
@SuppressWarnings({ "null", "unchecked" })
public class AgentDaoImpl implements AgentDao {

	protected Logger log = LogManager.getLogger(AgentDaoImpl.class);

	@PersistenceContext
	EntityManager entityManager;

	@Override
	public List<Ftp_Agent_Mst> getAgentInfo(String agentId) {
		log.info("Inside getAgentInfo");
		Session session = null;
		Query query = null;
		List<Ftp_Agent_Mst> ftpAgentMstLst = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);
			
			/*String hql = " FROM Ftp_Agent_Mst ";
			if (agentId != null && !"".equals(agentId)) {
				hql += " WHERE AGENT_SERVER_ID=:agentId";
			}*/

			String hql = " FROM Ftp_Agent_Mst WHERE AGENT_SERVER_ID=:agentId";
			query = session.createQuery(hql);
			if (agentId != null && !"".equals(agentId)) {
				query.setParameter("agentId", Utils.safeLong(agentId));
				ftpAgentMstLst = query.getResultList();
			}

		} catch (Exception e) {
			log.info("ERROR: Inside getAgentInfo", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside getAgentInfo", th);
		}

		return ftpAgentMstLst;
	}

	@Override
	public List<Ftp_Agent_Mst> getAgentlist() {
		log.info("Inside getAgentInfo");
		Session session = null;
		Query query = null;
		List<Ftp_Agent_Mst> ftpUserMstLst = null;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = " FROM Ftp_Agent_Mst WHERE ACTIVE_FLAG='Y'";
			query = session.createQuery(hql);

			ftpUserMstLst = query.getResultList();

		} catch (Exception e) {
			log.info("ERROR: Inside getAgentInfo", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside getAgentInfo", th);
		}

		return ftpUserMstLst;
	}

	@Override
	public List<Ftp_Agent_Mst> getRMAgentlist(String agentCode) {
		log.info("Inside getRMAgentlist");
		Session session = null;
		Query query = null;
		List<Ftp_Agent_Mst> ftpUserMstLst = null;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = " FROM Ftp_Agent_Mst WHERE rmUserCd=:rmUserCd AND ACTIVE_FLAG='Y'";
			query = session.createQuery(hql);
			query.setParameter("rmUserCd", agentCode);

			ftpUserMstLst = query.getResultList();

		} catch (Exception e) {
			log.info("ERROR: Inside getRMAgentlist", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside getRMAgentlist", th);
		}

		return ftpUserMstLst;
	}

	@Override
	public List<Ftp_Agent_Mst> getClientAgentlist(String agentCode) {
		log.info("Inside getClientAgentlist");
		Session session = null;
		Query query = null;
		List<Ftp_Agent_Mst> ftpUserMstLst = null;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = " FROM Ftp_Agent_Mst WHERE clientUserCd=:clientUserCd AND ACTIVE_FLAG='Y'";
			query = session.createQuery(hql);
			query.setParameter("clientUserCd", agentCode);

			ftpUserMstLst = query.getResultList();

		} catch (Exception e) {
			log.info("ERROR: Inside getClientAgentlist", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside getClientAgentlist", th);
		}

		return ftpUserMstLst;
	}

	@Override
	public List<Ftp_Service_Request> getFileNameByRequestNo(String requestNo) {
		log.info("Inside getFileNameByRequestNo");
		Session session = null;
		Query query = null;
		List<Ftp_Service_Request> ftpUserMstLst = null;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = " FROM Ftp_Service_Request WHERE REQUEST_NO=:requestNo";
			query = session.createQuery(hql);
			query.setParameter("requestNo", Utils.safeLong(requestNo));

			ftpUserMstLst = query.getResultList();

		} catch (Exception e) {
			log.info("ERROR: Inside getFileNameByRequestNo", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside getFileNameByRequestNo", th);
		}

		return ftpUserMstLst;
	}

	@Override
	public String getHeartBeatStatus(String machineName) {
		log.info("Inside getHeartBeatStatus");
		Session session = null;
		String status = null;
		Query query = null;
		List<Ftp_Agent_HeartBeat> ftpAgenthearBeatLst = null;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = " FROM Ftp_Agent_HeartBeat WHERE MACHINE_NAME=:agentId";
			query = session.createQuery(hql);

			query.setParameter("agentId", machineName);

			ftpAgenthearBeatLst = query.getResultList();

			for (Ftp_Agent_HeartBeat hBeat : ftpAgenthearBeatLst) {
				status = hBeat.getAGENT_HEARTBEAT_STATUS();
			}

			log.info("Heart Beat Status : AgentId: " + machineName + " status: " + status);
		} catch (Exception e) {
			log.info("ERROR: Inside getHeartBeatStatus", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside getHeartBeatStatus", th);
		}

		return status;
	}

	@Override
	public List<Ftp_User_Mapping> fetchFtpUserMapping(String userId) {
		log.info("Inside fetchFtpUserMapping");
		Session session = null;
		Query query = null;
		List<Ftp_User_Mapping> ftpUserMappingtLst = null;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = " FROM Ftp_User_Mapping WHERE userId=:userId";
			query = session.createQuery(hql);

			query.setParameter("userId", userId);

			ftpUserMappingtLst = query.getResultList();

		} catch (Exception e) {
			log.info("ERROR: Inside fetchFtpUserMapping", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside fetchFtpUserMapping", th);
		}

		return ftpUserMappingtLst;
	}

	@Override
	public List<Ftp_User_Mapping> fetchFtpUserMapByMachineName(String userId, String machineName) {
		log.info("Inside fetchFtpUserMapByMachineName");
		Session session = null;
		Query query = null;
		List<Ftp_User_Mapping> ftpUserMappingtLst = null;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = " FROM Ftp_User_Mapping WHERE userId=:userId AND machineName=:machineName";
			query = session.createQuery(hql);

			query.setParameter("userId", userId);
			query.setParameter("machineName", machineName);

			ftpUserMappingtLst = query.getResultList();

		} catch (Exception e) {
			log.info("ERROR: Inside fetchFtpUserMapByMachineName", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside fetchFtpUserMapByMachineName", th);
		}

		return ftpUserMappingtLst;
	}

	@Override
	public void updateUserMap(int mapId, String fileError, String fileSuccess, String agentDown) {
		log.info("Inside updateUserMap : MapId:" + mapId);
		Session session = null;
		Query query = null;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "UPDATE Ftp_User_Mapping SET notifyFileError=:notifyFileError, notifyFileSucess=:notifyFileSucess,"
					+ "notifyAgentDown=:notifyAgentDown WHERE mapId=:mapId";
			query = session.createQuery(hql);

			query.setParameter("mapId", mapId);
			query.setParameter("notifyFileError", fileError);
			query.setParameter("notifyFileSucess", fileSuccess);
			query.setParameter("notifyAgentDown", agentDown);

			query.executeUpdate();

		} catch (Exception e) {
			log.info("ERROR: Inside updateUserMap", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside updateUserMap", th);
		}
	}

	@Override
	public void insertUserMap(int mapId, String machineName, String fileError, String fileSuccess, String agentDown) {
		log.info("Inside insertUserMap");
		Session session = null;
		Ftp_User_Mapping userMap = new Ftp_User_Mapping();
		try {
			session = entityManager.unwrap(Session.class);

			session.save(userMap);

		} catch (Exception e) {
			log.info("ERROR: Inside insertUserMap", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside insertUserMap", th);
		}
	}

	@Override
	public List<Ftp_Agent_HeartBeat> fetchAgentHeartBeat(String machineName) {
		log.info("Inside fetchAgentHeartBeat");
		Session session = null;
		Query query = null;
		List<Ftp_Agent_HeartBeat> agentHeartBeatLst = null;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = " FROM Ftp_Agent_HeartBeat WHERE MACHINE_NAME=:machineName";
			query = session.createQuery(hql);

			query.setParameter("machineName", machineName);

			agentHeartBeatLst = query.getResultList();

		} catch (Exception e) {
			log.info("ERROR: Inside fetchAgentHeartBeat", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside fetchAgentHeartBeat", th);
		}

		return agentHeartBeatLst;
	}

	@Override
	public List<Ftp_Service_Request> fetchFtpServiceRequest(String sourceMachine, Date startDate, Date endDate) {
		log.info("Inside fetchAgentHeartBeat");
		Session session = null;
		Query query = null;
		List<Ftp_Service_Request> serviceReqLst = null;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = " FROM Ftp_Service_Request WHERE SOURCE_MACHINE_NAME=:machineName and REQUEST_EXECUTION_TIME BETWEEN:requestExectaionTime AND :endTime";
			query = session.createQuery(hql);

			query.setParameter("machineName", sourceMachine);
			query.setParameter("requestExectaionTime", startDate);
			query.setParameter("endTime", endDate);

			serviceReqLst = query.getResultList();

		} catch (Exception e) {
			log.info("ERROR: Inside fetchAgentHeartBeat", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside fetchAgentHeartBeat", th);
		}

		return serviceReqLst;
	}

	@Override
	public List<Ftp_Service_Request> fetchFtpServiceRequestByDestMachine(String destinationMachine,
			Date formatedStartDate, Date formatedEndDate) {
		log.info("Inside fetchFtpServiceRequestByDestMachine");
		Session session = null;
		Query query = null;
		List<Ftp_Service_Request> serviceReqLst = null;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = " FROM Ftp_Service_Request WHERE DEST_MACHINE_NAME=:machineName and REQUEST_EXECUTION_TIME BETWEEN:requestExectaionTime AND :endTime";
			query = session.createQuery(hql);

			query.setParameter("machineName", destinationMachine);
			query.setParameter("requestExectaionTime", formatedStartDate);
			query.setParameter("endTime", formatedEndDate);

			serviceReqLst = query.getResultList();

		} catch (Exception e) {
			log.info("ERROR: Inside fetchFtpServiceRequestByDestMachine", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside fetchFtpServiceRequestByDestMachine", th);
		}

		return serviceReqLst;
	}

	@Override
	public List<Ftp_Service_Request> getServiceDetailsByReqNo(String requestNo) {
		log.info("Inside getServiceDetailsByReqNo");
		Session session = null;
		Query query = null;
		List<Ftp_Service_Request> serviceReqLst = new ArrayList<>();
		;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = " FROM Ftp_Service_Request WHERE requestNo=:requestNo";
			query = session.createQuery(hql);

			query.setParameter("requestNo", Utils.safeLong(requestNo));

			serviceReqLst = query.getResultList();

		} catch (Exception e) {
			log.info("ERROR: Inside getServiceDetailsByReqNo", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside getServiceDetailsByReqNo", th);
		}

		return serviceReqLst;
	}

	@Override
	public String insertCustServiceRequest(String agentName, String userID, String title, String description) {
		log.info("Inside insertCustServiceRequest: userId :-" + userID + " agentName :-" + agentName);

		Date reqDate = new Date();
		String srStatus = "I";
		String bankId = "1";
		String requestId = "";

		Session session = null;

		try {
			session = entityManager.unwrap(Session.class);

			Ftp_Cust_Service_Request ftpCustServReq = new Ftp_Cust_Service_Request();
			ftpCustServReq.setBANK_ID(bankId);
			ftpCustServReq.setMACHINE_NAME(agentName);
			ftpCustServReq.setREQUEST_DATE(reqDate);
			;
			ftpCustServReq.setSERVICE_REQUEST_DESCRIPTION(description);
			ftpCustServReq.setSERVICE_REQUEST_STATUS(srStatus);
			ftpCustServReq.setSERVICE_REQUEST_TITLE(title);
			ftpCustServReq.setUSER_ID(userID);
			ftpCustServReq.setCLOSE_DATE(null);
			ftpCustServReq.setASSIGNEE(null);
			ftpCustServReq.setREMARK(null);

			session.save(ftpCustServReq);

			requestId = String.valueOf(ftpCustServReq.getSERVICE_REQUEST_ID());

		} catch (Exception e) {
			log.info("ERROR: Inside insertCustServiceRequest", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside insertCustServiceRequest", th);
		}

		return requestId;
	}

	@Override
	public List<Ftp_Cust_Service_Request> fetchCustomerServiceReqLst(long serReqId) {
		log.info("Inside getServiceDetailsByReqNo");
		Session session = null;
		Query query = null;
		List<Ftp_Cust_Service_Request> serviceReqLst = new ArrayList<>();
		;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = " FROM Ftp_Cust_Service_Request WHERE SERVICE_REQUEST_ID=:requestID";
			query = session.createQuery(hql);

			query.setParameter("requestID", (int) Utils.safeLong(serReqId));

			serviceReqLst = query.getResultList();

		} catch (Exception e) {
			log.info("ERROR: Inside getServiceDetailsByReqNo", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside getServiceDetailsByReqNo", th);
		}

		return serviceReqLst;
	}

	@SuppressWarnings({ "null", "unchecked" })
	@Override
	public boolean getEmailTemplateText(String string, String module, String functionCode, String eventID,
			Com_Alert_Template_Mst comAlertTempMstObj) {
		log.info("Inside GetEmailTemplateText: eventId :-" + eventID + " functionCode :-" + functionCode);
		boolean result = false;
		Session session = null;
		Query query = null;
		List<Com_Alert_Template_Mst> resultLst = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);
			String sql = "FROM Com_Alert_Template_Mst  WHERE ALERT_TEMPLATE_ID =:ALERT_TEMPLATE_ID AND FUNCTION_CODE=:FUNCTION_CODE";
			query = session.createQuery(sql);
			query.setParameter("ALERT_TEMPLATE_ID", eventID);
			query.setParameter("FUNCTION_CODE", functionCode);

			resultLst = query.getResultList();

			// query.setParameter(0, agentMst.getMACHINE_NAME());

			for (Com_Alert_Template_Mst com_alert_Obj : resultLst) {

				comAlertTempMstObj.setBANK_ID(com_alert_Obj.getBANK_ID());
				// m_alertTemplateID
				// i++;
				comAlertTempMstObj.setALERT_TEMPLATE_ID(com_alert_Obj.getALERT_TEMPLATE_ID());
				// m_smsTemplateText
				// i++;
				comAlertTempMstObj.setSMS_TEMPLATE_TEXT(com_alert_Obj.getSMS_TEMPLATE_TEXT());
				// m_languageCode
				// i++;
				comAlertTempMstObj.setLANGUAGE_CODE(com_alert_Obj.getLANGUAGE_CODE());
				// m_languageDesc
				// i++;
				comAlertTempMstObj.setLANGUAGE_DESC(com_alert_Obj.getLANGUAGE_DESC());
				// m_module
				// i++;
				comAlertTempMstObj.setMODULE(com_alert_Obj.getMODULE());
				// m_emailTemplateText
				// i++;
				comAlertTempMstObj.setEMAIL_TEMPLATE_TEXT(com_alert_Obj.getEMAIL_TEMPLATE_TEXT());
				// m_alertTemplateDesc
				// i++;
				comAlertTempMstObj.setALERT_TEMPLATE_DESC(com_alert_Obj.getALERT_TEMPLATE_DESC());
				// m_functionCode
				// i++;
				comAlertTempMstObj.setFUNCTION_CODE(com_alert_Obj.getFUNCTION_CODE());

				// i++;
				// m_doNotSendSms
				comAlertTempMstObj.setDO_NOT_SEND_SMS(com_alert_Obj.getDO_NOT_SEND_SMS());
				// i++;
				// m_doNotSendEmail
				comAlertTempMstObj.setDO_NOT_SEND_EMAIL(com_alert_Obj.getDO_NOT_SEND_EMAIL());
				// m_emailSubjectText
				// i++;
				comAlertTempMstObj.setEMAIL_SUBJECT_TEXT(com_alert_Obj.getEMAIL_SUBJECT_TEXT());
				// i++;
				// m_activeFlag
				comAlertTempMstObj.setACTIVE_FLAG(com_alert_Obj.getACTIVE_FLAG());
				result = true;

			}
		} catch (Exception e) {
			log.info("ERROR: Inside GetEmailTemplateText", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside GetEmailTemplateText", th);
		}
		return result;
	}

	@Override
	public String loadParamMst(String paramName) {
		log.info("Inside loadParamMst");
		Session session = null;
		Query query = null;
		String retValue = "";
		List<Com_Gen_Param_Mst> serviceReqLst = new ArrayList<>();
		;
		try {
			session = entityManager.unwrap(Session.class);
			String hql = " FROM Com_Gen_Param_Mst WHERE PARAMETER_NAME=:paramName";
			query = session.createQuery(hql);

			query.setParameter("paramName", paramName);

			serviceReqLst = query.getResultList();

			for (Com_Gen_Param_Mst gen : serviceReqLst) {
				retValue = gen.getPARAMETER_VALUE();
			}

		} catch (Exception e) {
			log.info("ERROR: Inside loadParamMst", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside loadParamMst", th);
		}

		return retValue;
	}

	@Override
	public JSONObject getSMTPdata() {
		log.info("Inside getSMTPdata");

		Session session = null;
		Query query = null;
		JSONObject json = new JSONObject();
		List<?> list = new ArrayList<>();
		try {

			session = entityManager.unwrap(Session.class);
			String hql = "SELECT PARAMETER_VALUE FROM Com_Gen_Param_Mst WHERE PARAMETER_NAME IN ('SMTP_HOST', 'SMTP_TLS_ENABLED', 'SMTP_PORT','SMTP_AUTH')";
			query = session.createQuery(hql);

			list = query.getResultList();
			if (list.size() > 0) {
				json.put("SMTP_HOST", String.valueOf(list.get(0)));
				json.put("SMTP_TLS_ENABLED", String.valueOf(list.get(1)));
				json.put("SMTP_AUTH", String.valueOf(list.get(2)));
				json.put("SMTP_PORT", String.valueOf(list.get(3)));
			}

		} catch (Exception e) {
			log.info("ERROR: Inside getSMTPdata", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside getSMTPdata", th);
		}
		return json;
	}

	@Override
	public List<Ftp_Cust_Service_Request> getCustReqLstByUserID(String userID) {
		log.info("Inside getCustReqLstByUserID");
		Session session = null;
		Query query = null;

		List<Ftp_Cust_Service_Request> serviceReqLst = new ArrayList<>();

		try {
			session = entityManager.unwrap(Session.class);
			String hql = " FROM Ftp_Cust_Service_Request WHERE USER_ID=:userId AND SERVICE_REQUEST_STATUS !='C' ORDER BY SERVICE_REQUEST_ID DESC";
			query = session.createQuery(hql);

			query.setParameter("userId", userID);

			serviceReqLst = query.getResultList();

		} catch (Exception e) {
			log.info("ERROR: Inside getCustReqLstByUserID", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside getCustReqLstByUserID", th);
		}

		return serviceReqLst;
	}

	@Override
	public String updateNotificationTopic(String userID, String notifyError, String notifySuccess,
			String notifyAgentDown) {
		Session session = null;
		Query query = null;
		String result = "";

		try {
			session = entityManager.unwrap(Session.class);

			String hql = "UPDATE Ftp_User_Mapping set ";

			if (!"".equals(notifyError)) {
				hql += " notifyFileError=:notifyFileError,";
			}
			if (!"".equals(notifySuccess)) {
				hql += " notifyFileSucess=:notifyFileSucess,";
			}
			if (!"".equals(notifyAgentDown)) {
				hql += " notifyAgentDown=:notifyAgentDown";
			}

			if (hql.endsWith(",")) {
				hql = hql.substring(0, hql.length() - 1);
			}

			hql += " where userId =:userId";
			query = session.createQuery(hql);

			if (!"".equals(notifyError)) {
				query.setParameter("notifyFileError", notifyError);
			}
			if (!"".equals(notifySuccess)) {
				query.setParameter("notifyFileSucess", notifySuccess);
			}
			if (!"".equals(notifyAgentDown)) {
				query.setParameter("notifyAgentDown", notifyAgentDown);
			}
			query.setParameter("userId", userID);

			int count = query.executeUpdate();

			result = (count > 0) ? (count + " Record Updated Successfully.") : (" Record Not Updated."); /**/

		} catch (Exception e) {
			log.info("ERROR: Inside insertFtp_User_Mapping", e);
		} catch (Throwable th) {
			log.info("ERROR: Inside insertFtp_User_Mapping", th);
		}
		return result;
	}

	@Override
	public void insertFtpUserMapping(String userID, String agentName, String fileError, String fileSuccess,
			String agentDown) {
		

	}

	@Override
	public String updateNotificationTopic(List<Ftp_User_Mapping> userMapLst) {
		log.info("ERROR: Inside updateNotificationTopic");
		Session session = null;
		String response = "Record Update Successfully!";
		try {
			session = entityManager.unwrap(Session.class);

			for (Ftp_User_Mapping userMap : userMapLst) {
				session.saveOrUpdate(userMap);
			}
			
		} catch (Exception e) {
			response = "Something Went Wrong!";
			log.info("ERROR: Inside updateNotificationTopic", e);
		} catch (Throwable th) {
			response = "Something Went Wrong!";
			log.info("ERROR: Inside updateNotificationTopic", th);
		}

		return response;
	}
	@Override
	public List<String> getUserEmail(String userID, String email) {
	    try {
	        List<String> userEmail = entityManager.createQuery(
	                "SELECT a.email FROM Ftp_User_Mst a WHERE a.user_id = :userID", String.class)
	                .setParameter("userID", userID)
	                .getResultList();

	        return userEmail;
	    } catch (Exception e) {
	        e.printStackTrace();
	        return null;
	    }
	}

	@Override
	public String updateExiFileDtls(Long fileId) {
	    log.info("Inside FileTransferDaoImpl's updateExiFileDtls: FileID=" + fileId);
	    Session session = null;
	    Query query = null;
	    try {
	        session = entityManager.unwrap(Session.class);
	        String hql = "UPDATE Ftp_Pending_File_Dtl SET authStatus='A' WHERE id=:fileId";
	        query = session.createQuery(hql);
	        query.setParameter("fileId", fileId);
	        int updatedFilesCount = query.executeUpdate();
	        if (updatedFilesCount > 0) {
	            log.info(updatedFilesCount + " records updated successfully.");
	            return "SUCCESS";
	        }
	    } catch (Exception ex) {
	        log.error("ERROR: FileTransferDaoImpl's updateExiFileDtls: ", ex);
	    }
	    return "FAILED";
	}

	@Override
	public List<Ftp_User_Mst> fetchExiFileDetails(String userId) {
		log.info("Inside FileTransferDaoImpl's fetchExiFileDetails: userId="+ userId);
		Session session = null;
		Query query = null;
		List<Ftp_User_Mst> userList = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);
			String hql = "FROM Ftp_User_Mst WHERE user_id=:userId";
			query = session.createQuery(hql);
			query.setParameter("userId", userId);
			userList = query.getResultList();
		}catch(Exception ex) {
			log.info("ERROR: FileTransferDaoImpl's fetchExiFileDetails: ", ex);
		}
		return userList;
	}
	
	@Override
    public List<Ftp_User_Mst> updateUserPin(String userID, String generatedPin) {
        try {
            List<Ftp_User_Mst> userList = entityManager.createQuery(
                    "SELECT a FROM Ftp_User_Mst a WHERE a.user_id = :userID", Ftp_User_Mst.class)
                    .setParameter("userID", userID)
                    .getResultList();

            for (Ftp_User_Mst user : userList) {
                
                int generatedPinInt = Integer.parseInt(generatedPin);
 
                user.setPIN(generatedPinInt);

                entityManager.merge(user);
            }

            return userList;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
