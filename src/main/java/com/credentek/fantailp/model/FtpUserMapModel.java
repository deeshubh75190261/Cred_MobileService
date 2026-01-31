package com.credentek.fantailp.model;

import java.util.List;
import java.util.Map;

import org.json.JSONObject;
import org.springframework.stereotype.Component;

@Component
public class FtpUserMapModel {
	
	private String notifyFileError;
	
	private String notifyFileSuccess;
	
	private String notifyAgentDown;
	
	private String userID;
	
	private String mapID;
	
	private List<Map<String,String>> notificationTopicLst;
	
	private String machineName;

	public String getNotifyFileError() {
		return notifyFileError;
	}

	public void setNotifyFileError(String notifyFileError) {
		this.notifyFileError = notifyFileError;
	}

	public String getNotifyFileSuccess() {
		return notifyFileSuccess;
	}

	public void setNotifyFileSuccess(String notifyFileSuccess) {
		this.notifyFileSuccess = notifyFileSuccess;
	}

	public String getNotifyAgentDown() {
		return notifyAgentDown;
	}

	public void setNotifyAgentDown(String notifyAgentDown) {
		this.notifyAgentDown = notifyAgentDown;
	}

	public String getUserID() {
		return userID;
	}

	public void setUserID(String userID) {
		this.userID = userID;
	}

	public String getMapID() {
		return mapID;
	}

	public void setMapID(String mapID) {
		this.mapID = mapID;
	}

	public String getMachineName() {
		return machineName;
	}

	public void setMachineName(String machineName) {
		this.machineName = machineName;
	}

	public List<Map<String, String>> getNotificationTopicLst() {
		return notificationTopicLst;
	}

	public void setNotificationTopicLst(List<Map<String, String>> notificationTopicLst) {
		this.notificationTopicLst = notificationTopicLst;
	}


}
