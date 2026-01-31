package com.credentek.fantailp.dao;

import java.util.Date;
import java.util.List;

import org.json.JSONObject;

import com.credentek.fantailp.entity.Com_Alert_Template_Mst;
import com.credentek.fantailp.entity.Ftp_Agent_HeartBeat;
import com.credentek.fantailp.entity.Ftp_Agent_Mst;
import com.credentek.fantailp.entity.Ftp_Cust_Service_Request;
import com.credentek.fantailp.entity.Ftp_Service_Request;
import com.credentek.fantailp.entity.Ftp_User_Mapping;
import com.credentek.fantailp.entity.Ftp_User_Mst;
import com.credentek.fantailp.model.FtpUserMapModel;
import com.credentek.fantailp.model.NotificationModel;

public interface AgentDao {

	
	public List<Ftp_Agent_Mst> getAgentInfo(String agentid);

	public List<Ftp_Agent_Mst> getAgentlist();

	public List<Ftp_Service_Request> getFileNameByRequestNo(String requestNo);

	public String getHeartBeatStatus(String machineName);

	public List<Ftp_User_Mapping> fetchFtpUserMapping(String userId);

	public List<Ftp_User_Mapping> fetchFtpUserMapByMachineName(String userId, String machineName);

	public void updateUserMap(int mapId, String fileError, String fileSuccess, String agentDown);

	public void insertUserMap(int mapId, String machineName, String fileError, String fileSuccess, String agentDown);

	public List<Ftp_Agent_HeartBeat> fetchAgentHeartBeat(String machineName);

	public List<Ftp_Service_Request> fetchFtpServiceRequest(String sourceMachine, Date formatedStartDate, Date formatedEndDate);

	public List<Ftp_Service_Request> fetchFtpServiceRequestByDestMachine(String destinationMachine, Date formatedStartDate,
			Date formatedEndDate);

	public List<Ftp_Service_Request> getServiceDetailsByReqNo(String requestNo);

	public String insertCustServiceRequest(String agentName, String userID, String title, String description);

	public List<Ftp_Cust_Service_Request> fetchCustomerServiceReqLst(long serReqId);

	public boolean getEmailTemplateText(String string, String module, String functionCode, String eventID,
			Com_Alert_Template_Mst comAlertTempMstObj);

	public String loadParamMst(String paramValue);

	public JSONObject getSMTPdata();

	public List<Ftp_Cust_Service_Request> getCustReqLstByUserID(String userID);

	public void insertFtpUserMapping(String userID, String agentName, String fileError, String fileSuccess,
			String agentDown);

	public String updateNotificationTopic(String userID, String notifyError, String notifySuccess,
			String notifyAgentDown);

	public List<Ftp_Agent_Mst> getRMAgentlist(String agentCode);

	public List<Ftp_Agent_Mst> getClientAgentlist(String agentCode);

	public String updateNotificationTopic(List<Ftp_User_Mapping> userMapLst);

	List<Ftp_User_Mst> fetchExiFileDetails(String userId);

	String updateExiFileDtls(Long fileId);

	List<String> getUserEmail(String userID, String email);

	List<Ftp_User_Mst> updateUserPin(String userID, String generatedPin);
}
