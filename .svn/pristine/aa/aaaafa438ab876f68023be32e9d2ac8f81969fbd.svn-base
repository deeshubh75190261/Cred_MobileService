package com.credentek.fantailp.service;

import java.util.List;
import java.util.Map;

import com.credentek.fantailp.model.FileDetailsModel;
import com.credentek.fantailp.model.GraphDetailsModel;
import com.credentek.fantailp.model.PendingFileDtlModel;

public interface FileService {
	
	public Map<String, String> getAgentFileTransferCount(String agentName, String requestedDate);

	public String getFileNameByRequestNo(String requestNo);

	public FileDetailsModel getFileDetails(String sourceMachine, String startDate, String endDate);

	public FileDetailsModel getFileDetailsByReqNo(String requestNo);

	public List<Map<String, String>> getPendingFileCount(String agentName);

	public List<PendingFileDtlModel> getPendingFileDtl(String agentName, String dirtPath,String pageNo, String pageSize);

	public GraphDetailsModel fetchGraphDetails(GraphDetailsModel gdm);

}
