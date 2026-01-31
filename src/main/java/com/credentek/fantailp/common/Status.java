package com.credentek.fantailp.common;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Status {

	Status status;

	final static Logger log = LogManager.getLogger("Status");

	private int m_statusCode;
	private String m_statusMsg = "";

	public Status() {
		int m_statusCode = 0;

	}

	public Status(int code, String msg) {

		int m_statusCode = code;

		msg = msg.concat(m_statusMsg); /**/
	}

	public Status SetStatus(int code, String msg) {
		m_statusCode = code;

		// below written code is part of code

		m_statusMsg = msg;

		return status;
	}

	public int GetCode() {
		int code = m_statusCode;
		return code;
	}

	public String GetStatusMsg() {

		String ans = m_statusMsg;
		return ans;
	}

}
