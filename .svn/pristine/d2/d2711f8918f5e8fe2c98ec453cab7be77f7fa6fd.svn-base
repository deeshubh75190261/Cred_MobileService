package com.credentek.fantailp.common;

import java.io.Serializable;
import java.util.Date;

public class WebResponse implements Serializable{

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	String m_errMsg;
	String m_errCode;
	String m_token;
	String m_encFlag;
	String m_status;
	String m_subStatus;
	String m_passPhrase;
	long m_stTime;
	long m_endTime;
	Object m_data;
	
	public WebResponse(){
		m_errMsg="";
		 m_errCode="0";
		 m_token="";
		 m_encFlag="N";
		 m_status="";
		 m_subStatus="";
		 m_passPhrase="";
		m_stTime=new Date().getTime();
		m_endTime=-1;
		 m_data=null;
		
	}
	
	public String getM_errMsg() {
		return m_errMsg;
	}
	public void setM_errMsg(String m_errMsg) {
		this.m_errMsg = m_errMsg;
	}
	public String getM_errCode() {
		return m_errCode;
	}
	public void setM_errCode(String m_errCode) {
		this.m_errCode = m_errCode;
	}
	public String getM_token() {
		return m_token;
	}
	public void setM_token(String m_token) {
		this.m_token = m_token;
	}
	public String getM_encFlag() {
		return m_encFlag;
	}
	public void setM_encFlag(String m_encFlag) {
		this.m_encFlag = m_encFlag;
	}
	public String getM_status() {
		return m_status;
	}
	public void setM_status(String m_status) {
		this.m_status = m_status;
	}
	public String getM_subStatus() {
		return m_subStatus;
	}
	public void setM_subStatus(String m_subStatus) {
		this.m_subStatus = m_subStatus;
	}
	public String getM_passPhrase() {
		return m_passPhrase;
	}
	public void setM_passPhrase(String m_passPhrase) {
		this.m_passPhrase = m_passPhrase;
	}
	public long getM_stTime() {
		return m_stTime;
	}
	public void setM_stTime(long m_stTime) {
		this.m_stTime = m_stTime;
	}
	public long getM_endTime() {
		return m_endTime;
	}
	public void setM_endTime(long m_endTime) {
		this.m_endTime = m_endTime;
	}
	public Object getM_data() {
		return m_data;
	}
	public void setM_data(Object m_data) {
		this.m_data = m_data;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		String l_data = m_data.toString();
		if (l_data.length()> 100)
		{
			return " m_errMsg ="+m_errMsg+" m_errCode ="+m_errCode+" m_stTime ="+m_stTime+" m_endTime ="+m_endTime+" m_data ="+l_data.substring(0, 100);
		}
		else
		{
			return " m_errMsg ="+m_errMsg+" m_errCode ="+m_errCode+" m_stTime ="+m_stTime+" m_endTime ="+m_endTime+" m_data ="+l_data;
		}
	}
	


}
