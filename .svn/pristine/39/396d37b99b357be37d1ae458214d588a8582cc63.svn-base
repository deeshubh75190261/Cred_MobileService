package com.credentek.fantailp.entity;

import java.util.Date;

import javax.persistence.*;
import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name="FTP_CUST_SERVICE_REQUEST")
public class Ftp_Cust_Service_Request {
	
	@Id
	@Column(name = "SERVICE_REQUEST_ID")
	@GeneratedValue(generator="generator")
	@GenericGenerator(name = "generator", strategy="increment")
	private Integer SERVICE_REQUEST_ID;
	
	@Column(name = "SERVICE_REQUEST_TITLE", length = 100)
	private String SERVICE_REQUEST_TITLE;
	
	@Column(name = "SERVICE_REQUEST_DESCRIPTION", length = 1000)
	private String SERVICE_REQUEST_DESCRIPTION;

	@Column(name = "SERVICE_REQUEST_STATUS")
	private String SERVICE_REQUEST_STATUS;

	@Column(name = "MACHINE_NAME", length = 100)
	private String MACHINE_NAME;
	
	@Column(name = "USER_ID", length = 20)
	private String USER_ID;

	@Column(name = "BANK_ID", length = 1)
	private String BANK_ID;
	
	@Column(name = "REQUEST_DATE")
	private Date REQUEST_DATE;
	
	@Column(name = "CLOSING_DATE")
	private Date CLOSING_DATE;
	
	@Column(name = "ASSIGNEE")
	private String ASSIGNEE;

	@Column(name = "REMARK")
	private String REMARK;


	public Integer getSERVICE_REQUEST_ID() {
		return SERVICE_REQUEST_ID;
	}

	public void setSERVICE_REQUEST_ID(Integer sERVICE_REQUEST_ID) {
		SERVICE_REQUEST_ID = sERVICE_REQUEST_ID;
	}

	public String getSERVICE_REQUEST_TITLE() {
		return SERVICE_REQUEST_TITLE;
	}

	public void setSERVICE_REQUEST_TITLE(String sERVICE_REQUEST_TITLE) {
		SERVICE_REQUEST_TITLE = sERVICE_REQUEST_TITLE;
	}

	public String getSERVICE_REQUEST_DESCRIPTION() {
		return SERVICE_REQUEST_DESCRIPTION;
	}

	public void setSERVICE_REQUEST_DESCRIPTION(String sERVICE_REQUEST_DESCRIPTION) {
		SERVICE_REQUEST_DESCRIPTION = sERVICE_REQUEST_DESCRIPTION;
	}

	public String getSERVICE_REQUEST_STATUS() {
		return SERVICE_REQUEST_STATUS;
	}

	public void setSERVICE_REQUEST_STATUS(String sERVICE_REQUEST_STATUS) {
		SERVICE_REQUEST_STATUS = sERVICE_REQUEST_STATUS;
	}

	public String getMACHINE_NAME() {
		return MACHINE_NAME;
	}

	public void setMACHINE_NAME(String mACHINE_NAME) {
		MACHINE_NAME = mACHINE_NAME;
	}

	public String getUSER_ID() {
		return USER_ID;
	}

	public void setUSER_ID(String uSER_ID) {
		USER_ID = uSER_ID;
	}

	public String getBANK_ID() {
		return BANK_ID;
	}

	public void setBANK_ID(String bANK_ID) {
		BANK_ID = bANK_ID;
	}

	public Date getREQUEST_DATE() {
		return REQUEST_DATE;
	}

	public void setREQUEST_DATE(Date rEQUEST_DATE) {
		REQUEST_DATE = rEQUEST_DATE;
	}

	public Date getCLOSE_DATE() {
		return CLOSING_DATE;
	}

	public void setCLOSE_DATE(Date cLOSE_DATE) {
		CLOSING_DATE = cLOSE_DATE;
	}

	public String getASSIGNEE() {
		return ASSIGNEE;
	}

	public void setASSIGNEE(String aSSIGNEE) {
		ASSIGNEE = aSSIGNEE;
	}

	public String getREMARK() {
		return REMARK;
	}

	public void setREMARK(String rEMARK) {
		REMARK = rEMARK;
	}



}
