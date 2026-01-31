package com.credentek.fantailp.passiveagentdao;

import java.util.Date;
import java.util.List;

import com.credentek.fantailp.entity.Ftp_Agent_HeartBeat;
import com.credentek.fantailp.entity.Ftp_Agent_Heartbeats_Audit_Trial;
import com.credentek.fantailp.entity.Ftp_Agent_Mst;
import com.credentek.fantailp.entity.Ftp_Agent_Rls_Version_Dtl;
import com.credentek.fantailp.entity.Ftp_File_Upload_Dtl;
import com.credentek.fantailp.entity.Ftp_Pending_File_Dtl;
import com.credentek.fantailp.entity.Ftp_Service_Request;

public interface PassiveAgentDao {

	public List<Object[]> getParameterValue();

	public List getLatestRequestNumber(long startSequence, long endSequence);

	public List executeComProcessAlertDtlQuery(long startSequence, long endSequence);

	List<Ftp_Agent_Mst> getFtpAgentInfo(String machineName);

	List<Object[]> getFtpAgentRlsVersionDtlsInfo(String apFlag, String versionId);

	List<Object[]> getFLSHData(String machineName);

	void updateFtpServiceRequestDtls(long l_request_no);

	public List<Object[]> getFtpAgentHeartbeatsTotalRecordCount(String machineName);

	public String saveFtpAgentHeartbeatsDtls(Ftp_Agent_HeartBeat ftpAgentHeartbeatsObj);
	
	public String saveFtpAgentHeartbeatsAuditTrial(Ftp_Agent_Heartbeats_Audit_Trial ftpAgentHeartBeatsAuditTrialObj);
	
	String getTokenFromDB(String machineName);

	List<Object[]> getScheduledInstrMstDtls(long p_instrID);

	void saveFtpServiceRequest(Ftp_Service_Request serviceRequest);

	boolean updateFtpScheduledInstrMstDtls(Date outDate, long p_instrId);
	
	public List<Object[]> getFtpScheduledInstrDtlsList(String machineName);

	public List<Object[]> getFtpAgentDtlsList(String sourceMachineName);

	public List<Object[]> getFtpScriptDtlsList(String scriptId);

	public List getFtpServiceRequestDtlsList(long instructionId);

	public List<Long> getFtpGlobalParamDtlsList(String parameterName);

	public void updateFtpScheduledInstrMstDetails(String machineName);
	
	public long getActiveAgentTotalSchduled(String machineName);
	
	//public Ftp_Agent_Mst getAgentDataByName(String machineName);
	public List<Object[]> getAgentDataByName(String machineName);
	
	public boolean updateAgentInfo(Integer cpu_count,double memory_size,double free_disk_space,
			String agentVersion,String agent_binpath,String agent_name,String agent_javaPath,String agent_javaVersion, String encryptKeyLen, 
			String encKeyProvider, String encKeyFlag, String encType, String versionDate);
	
	public boolean UpdateFilesDtlStatus(String filename, long fileSize, long fileCnt, long requestId);
	
	List getFtpFileUploadDtlTotalRecordCount(long p_requestNO, long p_chunkNo);

	void saveFileUploadDtlObj(Ftp_File_Upload_Dtl fileUploadDtl);

	boolean updateFileUploadDtlQuery1(long p_chunkSize, String p_sourceTimeCutStTime, String p_sourceTimeCutEndTime,
			String p_sourceTimeXmitStTime, String p_sourceTimeXmitEndTime, long p_sourceByteXmit, long p_sourceThreadID,
			double p_sourceChunkPercentage, String m_sourceChunkStatus, String m_errorCD, int p_srcChunkRetryCnt,long p_requestNO, long p_chunkNo);

	boolean updateFileUploadDtlQuery2(long p_chunkSize, String p_destTimeRecStTime, String p_destTimeRecEndTime,
			String p_destTimeMergeStTime, String p_destTimeMergeEndTime, long p_destByteRecv, long p_destThreadID,
			double p_destChunkPercentage, String m_destChunkStatus, String m_errorCD, int p_srcChunkRetryCnt,
			long p_requestNO, long p_chunkNo);

	public List<String> getPubKeyFromDB(String machineName);

	public String storeToken(String publicKey, String machineName);

	public List<Ftp_Agent_Mst> getAgentDtl(String machineName);

	public String updateMGVesion(String agentName, String mgUpgrdVersion);

	public List<Ftp_Agent_Rls_Version_Dtl> fetchDirPath(long agentServerId, String version, String module);

	public void updateAgentMst(String agentID, String vesion);

	public void updateAgentAuditTrail(String agentName, String status, String remark, String downloadVersion,
			String donwloadURL,String module);

	public List<String[]> getSourceAndDestNameFromScheduleMst(String machine_IP, String machineName);
	
	public String saveFileListDtl(List<Ftp_Pending_File_Dtl> fileList);

}
