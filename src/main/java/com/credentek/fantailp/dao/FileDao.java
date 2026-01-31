package com.credentek.fantailp.dao;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.credentek.fantailp.entity.Ftp_Dashboard_Details;
import com.credentek.fantailp.entity.Ftp_Pending_File_Dtl;
import com.credentek.fantailp.entity.Ftp_Service_Request;

public interface FileDao {
	
	public List getTodayFileCount(String agentName, String requestedDate);

	public List getYesterdayFileCount(String sourceDestinationName, String requestedDate);

	public List<Ftp_Service_Request> getServiceDetailsByReqNo(String requestNo);

	public List<Ftp_Service_Request> fetchFtpServiceRequestByDestMachine(String sourceMachine, Date l_formatedstartDate,
			Date l_formatedendDate);

	public List<Ftp_Service_Request> fetchFtpServiceRequest(String sourceMachine, Date l_formatedstartDate,
			Date l_formatedendDate);

	public List<Ftp_Service_Request> getFileNameByRequestNo(String requestNo);

	public List<Map<String, String>> getPendingFileCount(String agentName);

	public Page<Ftp_Pending_File_Dtl> fetchFtpPendingFileDtl(String agentName, String dirtPath, Pageable pageable);

	public List<Object[]> getErrorDashBoard(int days, String category);

	public List<Object[]> getDashBoardData(int days, String category);

}
