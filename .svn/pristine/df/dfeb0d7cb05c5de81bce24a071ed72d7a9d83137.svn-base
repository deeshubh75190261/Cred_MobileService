package com.credentek.fantailp.common;
import java.util.HashMap;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.credentek.fantailp.passiveagentdao.PassiveAgentDao;



@Component
public class Sequence {

	@Autowired
	private PassiveAgentDao passiveAgentDao;

	@Autowired
	private GlobalDataArea globalDataArea;

	final static Logger log = LogManager.getLogger("Sequence");
	public static HashMap<String, Long> m_sequence = new HashMap<String, Long>();
	public static HashMap<String, String> m_schedularTime = new HashMap<String, String>(1);
	public static HashMap<String, String> m_domain = new HashMap<String, String>(1);
	public static HashMap<String, String> m_domain1 = new HashMap<String, String>(1);
	public static HashMap<String, String> m_contentLength = new HashMap<String, String>(1);

	public void loadAllSequence() {
		GlobalDataArea l_gd = globalDataArea.getGlobalDataArea();
		long startSequence = l_gd.getM_startSequence();

		long alertSequnce = l_gd.getM_startAlertSequence();
		long endSequence = l_gd.getM_endSequence();
		long endAlertSequence = l_gd.getM_endAlertSequence();
		long l_seqNo = 0;
		long secureVaultID = 0;
		long id = 0;

		List requestNumberList = passiveAgentDao.getLatestRequestNumber(startSequence, endSequence);
		if (requestNumberList.size() > 0 && requestNumberList.get(0) != null) {
			l_seqNo = Utils.safeLong(requestNumberList.get(0));
		}
		if (l_seqNo < startSequence) {
			l_seqNo = startSequence;
		}

		m_sequence.put("REQUEST_NO", l_seqNo);
		l_seqNo = 0;
		requestNumberList = passiveAgentDao.executeComProcessAlertDtlQuery(alertSequnce, endAlertSequence);

		if (requestNumberList.size() > 0 && requestNumberList.get(0) != null) {
			l_seqNo = Utils.safeLong(requestNumberList.get(0));
		}

		if (l_seqNo < alertSequnce) {
			l_seqNo = alertSequnce;
		}

		m_sequence.put("ALERT_ID", l_seqNo);
		l_seqNo = 0;

		/* pending */

	}

	public synchronized long getSequence(String p_key) {
		long l_seq = 0;

		if (m_sequence.get(p_key) != null) {
			l_seq = m_sequence.get(p_key);

			l_seq = l_seq + 1;

			m_sequence.put(p_key, l_seq);
		}

		return l_seq;
	}

	public String getSchedularTime() {

		return m_schedularTime.get("WEBPORTAL_SCHEDULAR_TIMER");
	}

	public String getDomain() {
		return m_domain.get("DOMAIN_NAME");
	}

	public String getDomain1() {
		return m_domain1.get("DOMAIN_NAME");
	}

	public String getContentLength() {
		return m_contentLength.get("CONTENT_LENGTH");
	}

}
