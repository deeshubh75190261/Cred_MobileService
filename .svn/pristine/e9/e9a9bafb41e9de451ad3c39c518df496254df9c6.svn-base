package com.credentek.fantailp.common;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.credentek.fantailp.passiveagentdao.PassiveAgentDao;


@Component
public class GlobalDataArea {
	@Autowired
	private PassiveAgentDao passiveAgentDao;

	private HashMap<String, String> m_parameter = new HashMap<>();

	private String SLASH_CHAR;
	private long divider;
	private long m_startSequence;
	private long m_startAlertSequence;
	private long m_endSequence;
	private long m_endAlertSequence;
	private String m_proxyHost;
	private int m_proxyPort = 0;

	public GlobalDataArea() {
		// TODO Auto-generated constructor stub
	}

	public GlobalDataArea(String sLASH_CHAR, long divider, long m_startSequence, long m_startAlertSequence,
			long m_endSequence, long m_endAlertSequence, String m_proxyHost, int m_proxyPort) {
		SLASH_CHAR = sLASH_CHAR;
		this.divider = divider;
		this.m_startSequence = m_startSequence;
		this.m_startAlertSequence = m_startAlertSequence;
		this.m_endSequence = m_endSequence;
		this.m_endAlertSequence = m_endAlertSequence;
		this.m_proxyHost = m_proxyHost;
		this.m_proxyPort = m_proxyPort;
	}

	public HashMap<String, String> getM_parameter() {
		return m_parameter;
	}

	public void setM_parameter(HashMap<String, String> m_parameter) {
		this.m_parameter = m_parameter;
	}

	public String getSLASH_CHAR() {
		return SLASH_CHAR;
	}

	public void setSLASH_CHAR(String sLASH_CHAR) {
		SLASH_CHAR = sLASH_CHAR;
	}

	public long getDivider() {
		return divider;
	}

	public void setDivider(long divider) {
		this.divider = divider;
	}

	public long getM_startSequence() {
		return m_startSequence;
	}

	public void setM_startSequence(long m_startSequence) {
		this.m_startSequence = m_startSequence;
	}

	public long getM_startAlertSequence() {
		return m_startAlertSequence;
	}

	public void setM_startAlertSequence(long m_startAlertSequence) {
		this.m_startAlertSequence = m_startAlertSequence;
	}

	public long getM_endSequence() {
		return m_endSequence;
	}

	public void setM_endSequence(long m_endSequence) {
		this.m_endSequence = m_endSequence;
	}

	public long getM_endAlertSequence() {
		return m_endAlertSequence;
	}

	public void setM_endAlertSequence(long m_endAlertSequence) {
		this.m_endAlertSequence = m_endAlertSequence;
	}

	public String getM_proxyHost() {
		return m_proxyHost;
	}

	public void setM_proxyHost(String m_proxyHost) {
		this.m_proxyHost = m_proxyHost;
	}

	public int getM_proxyPort() {
		return m_proxyPort;
	}

	public void setM_proxyPort(int m_proxyPort) {
		this.m_proxyPort = m_proxyPort;
	}

	public GlobalDataArea getGlobalDataArea() {
		List<Object[]> comGenParamMstDtlsList = passiveAgentDao.getParameterValue();
		for (Object[] column : comGenParamMstDtlsList) {
			m_parameter.put(String.valueOf(column[0]), String.valueOf(column[1]));
		}

		m_startSequence = Long.parseLong(m_parameter.get("SFTP_START_SEQUENCE_NO"));

		m_endSequence = Long.parseLong(m_parameter.get("START_SEQUENCE_NO"));

		m_startAlertSequence = Long.parseLong(m_parameter.get("SFTP_START_SEQUENCE_ALERT"));

		m_endAlertSequence = Long.parseLong(m_parameter.get("START_SEQUENCE_ALERT"));

		m_proxyHost = m_parameter.get("PROXY_HOST");
		if (!"".equals(m_parameter.get("PROXY_PORT"))) {
			m_proxyPort = Integer.parseInt(m_parameter.get("PROXY_PORT"));
		}
		if (System.getProperty("os.name").toUpperCase().contains("WINDOW") == true) {
			SLASH_CHAR = "\\";
//			Constants.SLASH_CHAR = "\\";
			Constants.SLASH_CHAR = SLASH_CHAR;
			divider = 1024;
		} else {
			SLASH_CHAR = "/";
//			Constants.SLASH_CHAR = "/";
			Constants.SLASH_CHAR = SLASH_CHAR;
			divider = 1;
		}
		return new GlobalDataArea(SLASH_CHAR, divider, m_startSequence, m_startAlertSequence, m_endSequence,
				m_endAlertSequence, m_proxyHost, m_proxyPort);
	}
	
}
