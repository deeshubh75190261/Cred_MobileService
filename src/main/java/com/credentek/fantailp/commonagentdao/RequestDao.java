package com.credentek.fantailp.commonagentdao;

import java.util.List;

public interface RequestDao {

	public List<Object[]> fetchPendingSRList(String userId);

	public Integer saveFtpCustServiceRequestDtls(String agentName, String userId, String title,
			String description);

}
