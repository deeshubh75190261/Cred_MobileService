package com.credentek.fantailp.model;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

@Component
public class FileDetailsModel {
	
	private String requestNo;
	
	private String responseFileCount;
	
	private String responseFileName;
	
	private String responseFileSize;
	
	private String processingStatus;
	
	private String lastUpdateTime;
	
	private List<Map<String,String>> sendData;
	
	private List<Map<String,String>> receivedData;
	
	public List<Map<String, String>> getSendData() {
		return sendData;
	}

	public void setSendData(List<Map<String, String>> sendData) {
		this.sendData = sendData;
	}

	public String getRequestNo() {
		return requestNo;
	}

	public void setRequestNo(String requestNo) {
		this.requestNo = requestNo;
	}

	public String getResponseFileCount() {
		return responseFileCount;
	}

	public void setResponseFileCount(String responseFileCount) {
		this.responseFileCount = responseFileCount;
	}

	public String getResponseFileName() {
		return responseFileName;
	}

	public void setResponseFileName(String responseFileName) {
		this.responseFileName = responseFileName;
	}

	public String getResponseFileSize() {
		return responseFileSize;
	}

	public void setResponseFileSize(String responseFileSize) {
		this.responseFileSize = responseFileSize;
	}

	public String getProcessingStatus() {
		return processingStatus;
	}

	public void setProcessingStatus(String processingStatus) {
		this.processingStatus = processingStatus;
	}

	public String getLastUpdateTime() {
		return lastUpdateTime;
	}

	public void setLastUpdateTime(String lastUpdateTime) {
		this.lastUpdateTime = lastUpdateTime;
	}

	public List<Map<String, String>> getReceivedData() {
		return receivedData;
	}

	public void setReceivedData(List<Map<String, String>> receivedData) {
		this.receivedData = receivedData;
	}
}
