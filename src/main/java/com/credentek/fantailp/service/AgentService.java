package com.credentek.fantailp.service;

import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.http.ResponseEntity;

import com.credentek.fantailp.entity.Ftp_Agent_Mst;
import com.credentek.fantailp.entity.Ftp_User_Mst;
import com.credentek.fantailp.model.AgentHeartBeatModel;
import com.credentek.fantailp.model.AgentModel;
import com.credentek.fantailp.model.CustSerReqModel;
import com.credentek.fantailp.model.FileDetailsModel;
import com.credentek.fantailp.model.FtpUserMapModel;
import com.credentek.fantailp.model.FtpUserMstModel;
import com.credentek.fantailp.model.NotificationModel;

public interface AgentService {

	public AgentModel getAgentInfo(String agentId);

	public List<AgentModel> getAgentlist(String userID, String userAgentRoll);

	public List<AgentModel> getHeartBeatDetails(AgentHeartBeatModel agentList);
	
	public String getSRRequestDetails(String agentName, String userID, String title, String description);

	public List<CustSerReqModel> getPendingSRList(String userID);

	public List<NotificationModel> getNotificationTopic(String userID);

	public String updateNotificationTopic(List<NotificationModel> inputData);

	public List<Ftp_Agent_Mst> getFileList(String agentId);

	String getFileAuthorizationStatus(String userId, String pin, List<Long> fileIdList);

	ResponseEntity<String> generateAndSavePin(String userID) ;


}
