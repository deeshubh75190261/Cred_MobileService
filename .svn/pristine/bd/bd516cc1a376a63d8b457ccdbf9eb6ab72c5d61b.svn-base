package com.credentek.fantailp.passiveagentservice;

import java.util.Map;

import org.json.JSONObject;
import org.springframework.core.io.Resource;

import com.credentek.fantailp.model.PassiveAgentModel;

public interface PassiveAgentService {

	public Map<String, String> getAgentUpgradeDetails(PassiveAgentModel ftpAgentUpgradeModel);
	
	public Map<String, Object> getDateTimeAndTokenFromDB(PassiveAgentModel ftpAgentUpgradeModel);

	public Map<String, String> getDateTime();

	public String getTokenFromDB(String machineName);
	
	public Map<String, Object> getFLSHDataAndTokenFromDB(PassiveAgentModel ftpAgentUpgradeModel);

	public String getFLSHData(PassiveAgentModel ftpAgentUpgradeModel);
	
	public String getHealthCheck(String input);
	
	public Map<String, Object> getRequestId(PassiveAgentModel passiveAgentModel);
	
	public Map<String, Object> getScheduleDetails(PassiveAgentModel ftpAgentUpgradeModel);
	
	public boolean getUpdateAgentInfo(PassiveAgentModel passiveAgentModel);
	
	public String UpdateFilesDtlStatus(PassiveAgentModel passiveAgentModel);
	
	public Map<String, Object> statProcessing(PassiveAgentModel ftpAgentUpgradeModel);
	
	public String persistSTATData(String sTATResponse);
	
	public Map<String, Object> handShake(PassiveAgentModel ftpAgentUpgradeModel);
	
	public PassiveAgentModel checkConsoleUpgrd(String machineName);

	public String upgradeMGVersion(String agentName, String mgUpgrdVersion);

	public Resource downloadZipFile(String agentID);

	public byte[] getZipByteArray(Map<String, String> inputData);

	public String updateHealthCheckDtl(String input, String pAgentNamemachineName);
	
	public String saveFileListDtlService(Map<String, String> fileDetails,String path,String agentName);
	
}
