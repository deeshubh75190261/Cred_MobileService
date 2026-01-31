package com.credentek.fantailp.commonagentdao;

import java.util.Date;
import java.util.List;

import com.credentek.fantailp.entity.Ftp_Agent_Mst;

public interface LicenseKeyDao {

	List<Ftp_Agent_Mst> fetchFtpAgentMst(String machineName);

	int getKeyUpgrdCount(String encryptionKey);

	String upgrdAgentKey(String encryptionKey, String machineName);

	String updateAgentKey(String agentKey, Date l_newDate, String machineName);

}