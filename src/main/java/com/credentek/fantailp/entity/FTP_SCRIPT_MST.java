/*******************************************************************/
/*
   COPYRIGHT NOTICE
   Copyright @ 2012 CredenTek Software & Consultancy. All rights reserved.

   These materials are confidential and proprietary to CredenTek Software and Consultancy and no part of these materials should be reproduced, published, transmitted or distributed in any form or by any means, electronic, mechanical, photocopying, recording or otherwise, or stored in any information storage or retrieval system of any nature nor should the materials be disclosed to third parties or used in any other manner for which this is not authorized, without the prior express written authorization of CredenTek Software & Consultancy Pvt Ltd. */
/*                                                                 */
/*******************************************************************/

/**********************************************************************
 *
 * Module Name         :Fantail-P Controller
 *
 * File Name           :FTP_SCRIPT_MST.Java
 *
 * Description         :FTP_SCRIPT_MST HIBERNATE POJO Class
 *                             
 *            Version Control Block
 *            ---------------------
 * Date              Version      Author               Description
 * ---------         --------   ---------------  ---------------------------
 * July 6, 2012         1.0      Credentek Team         Base Version
 **********************************************************************/
package com.credentek.fantailp.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "FTP_SCRIPT_MST")
public class FTP_SCRIPT_MST {
	public FTP_SCRIPT_MST() {
	}

	@Id
	@Column(name = "SCRIPT_ID")
	private Long SCRIPT_ID;

	@Column(name = "SOURCE_MACHINE_IP")
	private String SOURCE_MACHINE_IP;

	@Column(name = "BANK_ID")
	private String BANK_ID;

	@Column(name = "AGENT_NAME")
	private String AGENT_NAME;

	@Column(name = "AUTHOR_CD")
	private String AUTHOR_CD;

	@Column(name = "MAKER_CD")
	private String MAKER_CD;

	@Column(name = "SCRIPT")
	private byte[] SCRIPT;

	@Column(name = "SOURCE_MACHINE_NAME")
	private String SOURCE_MACHINE_NAME;

	@Column(name = "SCRIPT_NAME")
	private String SCRIPT_NAME;

	@Column(name = "AUTH_STATUS")
	private String AUTH_STATUS;

	@Column(name = "ACTIVE_FLAG")
	private String ACTIVE_FLAG;

	@Column(name = "LAST_CHANGE_ID")
	private Integer LAST_CHANGE_ID;

	@Column(name = "PRTCL_TIMEOUT")
	private Integer PRTCL_TIMEOUT;

	@Column(name = "AUTHOR_CAL_DT")
	private Date AUTHOR_CAL_DT;

	@Column(name = "AUTHOR_DT")
	private Date AUTHOR_DT;

	@Column(name = "MAKER_CAL_DT")
	private Date MAKER_CAL_DT;

	@Column(name = "MAKER_DT")
	private Date MAKER_DT;

	@Column(name = "SCRIPT_LENGTH")
	private Long SCRIPT_LENGTH;

	@Column(name = "SCRIPT_MD5")
	private String SCRIPT_MD5;

	@Column(name = "TEMPLATE_NAME")
	private String TEMPLATE_NAME;

	@Column(name = "SCRIPT_CMD_FLAG") // for jython
	private String SCRIPT_CMD_FLAG;

	@Column(name = "CMD_LINE_PARAMETER")
	private String CMD_LINE_PARAMETER;

	@Column(name = "SCRIPT_FILE_NAME")
	private String SCRIPT_FILE_NAME;

	@Column(name = "RETRY_COUNT")
	private Integer RETRY_COUNT;

	@Column(name = "RETRY_INTERVAL")
	private Integer RETRY_INTERVAL;

	@Column(name = "CONNECTION_TIMEOUT")
	private Integer CONNECTION_TIMEOUT;

	@Column(name = "INSTRUCTION_ID")
	private long instructionID;

	@Column(name = "START_DATE")
	private Date startDate;

	@Column(name = "END_DATE")
	private Date endDate;

	@Column(name = "START_EXECUTION_TIME")
	private String startExecutionTime;

	@Column(name = "END_EXECUTION_TIME")
	private String endExecutionTime;

	@Column(name = "TIMEOUT_PERIOD")
	private Integer timeoutPeriod;

	@Column(name = "FREQUENCY_TYPE")
	private String frequencyType;

	@Column(name = "FREQUENCY_VALUE")
	private Integer frequencyValue;

	@Column(name = "NEXT_EXECUTION_DATE")
	private Date nextExecutionDate;

	@Column(name = "ACTIVITY_MODE")
	private String activityMode;

	@Column(name = "TRANSFER_ON_HOLIDAY")
	private String transferOnHoliday;

	@Column(name = "SCRIPT_RESP_TYPE")
	private String SCRIPT_RESP_TYPE;

	@Column(name = "WORK_IN_PROCESS")
	private String WORK_IN_PROCESS;

	@Column(name = "PARENT_ACTIVITY_ID")
	private long PARENT_ACTIVITY_ID;

	@Column(name = "PARENT_ACTIVITY_TYPE")
	private String parentActivityType;

	public String getParentActivityType() {
		return parentActivityType;
	}

	public void setParentActivityType(String parentActivityType) {
		this.parentActivityType = parentActivityType;
	}

	public String getWORK_IN_PROCESS() {
		return WORK_IN_PROCESS;
	}

	public void setWORK_IN_PROCESS(String wORK_IN_PROCESS) {
		WORK_IN_PROCESS = wORK_IN_PROCESS;
	}

	public long getInstructionID() {
		return instructionID;
	}

	public void setInstructionID(long instructionID) {
		this.instructionID = instructionID;
	}

	public Date getStartDate() {
		return startDate;
	}

	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}

	public Date getEndDate() {
		return endDate;
	}

	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}

	public String getStartExecutionTime() {
		return startExecutionTime;
	}

	public void setStartExecutionTime(String startExecutionTime) {
		this.startExecutionTime = startExecutionTime;
	}

	public String getEndExecutionTime() {
		return endExecutionTime;
	}

	public void setEndExecutionTime(String endExecutionTime) {
		this.endExecutionTime = endExecutionTime;
	}

	public Integer getTimeoutPeriod() {
		return timeoutPeriod;
	}

	public void setTimeoutPeriod(Integer timeoutPeriod) {
		this.timeoutPeriod = timeoutPeriod;
	}

	public String getFrequencyType() {
		return frequencyType;
	}

	public void setFrequencyType(String frequencyType) {
		this.frequencyType = frequencyType;
	}

	public Integer getFrequencyValue() {
		return frequencyValue;
	}

	public void setFrequencyValue(Integer frequencyValue) {
		this.frequencyValue = frequencyValue;
	}

	public Date getNextExecutionDate() {
		return nextExecutionDate;
	}

	public void setNextExecutionDate(Date nextExecutionDate) {
		this.nextExecutionDate = nextExecutionDate;
	}

	public String getActivityMode() {
		return activityMode;
	}

	public void setActivityMode(String activityMode) {
		this.activityMode = activityMode;
	}

	public String getTransferOnHoliday() {
		return transferOnHoliday;
	}

	public void setTransferOnHoliday(String transferOnHoliday) {
		this.transferOnHoliday = transferOnHoliday;
	}

	public String getSCRIPT_RESP_TYPE() {
		return SCRIPT_RESP_TYPE;
	}

	public void setSCRIPT_RESP_TYPE(String sCRIPT_RESP_TYPE) {
		SCRIPT_RESP_TYPE = sCRIPT_RESP_TYPE;
	}

	public byte[] getSCRIPT() {
		return SCRIPT;
	}

	public void setSCRIPT(byte[] sCRIPT) {
		SCRIPT = sCRIPT;
	}

	public Integer getRETRY_COUNT() {
		return RETRY_COUNT;
	}

	public void setRETRY_COUNT(Integer rETRY_COUNT) {
		RETRY_COUNT = rETRY_COUNT;
	}

	public Integer getRETRY_INTERVAL() {
		return RETRY_INTERVAL;
	}

	public void setRETRY_INTERVAL(Integer rETRY_INTERVAL) {
		RETRY_INTERVAL = rETRY_INTERVAL;
	}

	public Integer getCONNECTION_TIMEOUT() {
		return CONNECTION_TIMEOUT;
	}

	public void setCONNECTION_TIMEOUT(Integer cONNECTION_TIMEOUT) {
		CONNECTION_TIMEOUT = cONNECTION_TIMEOUT;
	}

	public String getSCRIPT_FILE_NAME() {
		return SCRIPT_FILE_NAME;
	}

	public void setSCRIPT_FILE_NAME(String sCRIPT_FILE_NAME) {
		SCRIPT_FILE_NAME = sCRIPT_FILE_NAME;
	}

	public String getCMD_LINE_PARAMETER() {
		return CMD_LINE_PARAMETER;
	}

	public void setCMD_LINE_PARAMETER(String cMD_LINE_PARAMETER) {
		CMD_LINE_PARAMETER = cMD_LINE_PARAMETER;
	}

	public String getSCRIPT_CMD_FLAG() {
		return SCRIPT_CMD_FLAG;
	}

	public void setSCRIPT_CMD_FLAG(String sCRIPT_CMD_FLAG) {
		SCRIPT_CMD_FLAG = sCRIPT_CMD_FLAG;
	}

	public Long getSCRIPT_LENGTH() {
		return SCRIPT_LENGTH;
	}

	public void setSCRIPT_LENGTH(Long sCRIPT_LENGTH) {
		SCRIPT_LENGTH = sCRIPT_LENGTH;
	}

	public String getSCRIPT_MD5() {
		return SCRIPT_MD5;
	}

	public void setSCRIPT_MD5(String sCRIPT_MD5) {
		SCRIPT_MD5 = sCRIPT_MD5;
	}

	public Long getSCRIPT_ID() {
		return SCRIPT_ID;
	}

	public void setSCRIPT_ID(Long sCRIPT_ID) {
		SCRIPT_ID = sCRIPT_ID;
	}

	public String getSOURCE_MACHINE_IP() {
		return SOURCE_MACHINE_IP;
	}

	public void setSOURCE_MACHINE_IP(String sOURCE_MACHINE_IP) {
		SOURCE_MACHINE_IP = sOURCE_MACHINE_IP;
	}

	public String getBANK_ID() {
		return BANK_ID;
	}

	public void setBANK_ID(String bANK_ID) {
		BANK_ID = bANK_ID;
	}

	public String getAGENT_NAME() {
		return AGENT_NAME;
	}

	public void setAGENT_NAME(String aGENT_NAME) {
		AGENT_NAME = aGENT_NAME;
	}

	public String getAUTHOR_CD() {
		return AUTHOR_CD;
	}

	public void setAUTHOR_CD(String aUTHOR_CD) {
		AUTHOR_CD = aUTHOR_CD;
	}

	public String getMAKER_CD() {
		return MAKER_CD;
	}

	public void setMAKER_CD(String mAKER_CD) {
		MAKER_CD = mAKER_CD;
	}

	public String getSOURCE_MACHINE_NAME() {
		return SOURCE_MACHINE_NAME;
	}

	public void setSOURCE_MACHINE_NAME(String sOURCE_MACHINE_NAME) {
		SOURCE_MACHINE_NAME = sOURCE_MACHINE_NAME;
	}

	public String getSCRIPT_NAME() {
		return SCRIPT_NAME;
	}

	public void setSCRIPT_NAME(String sCRIPT_NAME) {
		SCRIPT_NAME = sCRIPT_NAME;
	}

	public String getAUTH_STATUS() {
		return AUTH_STATUS;
	}

	public void setAUTH_STATUS(String aUTH_STATUS) {
		AUTH_STATUS = aUTH_STATUS;
	}

	public String getACTIVE_FLAG() {
		return ACTIVE_FLAG;
	}

	public void setACTIVE_FLAG(String aCTIVE_FLAG) {
		ACTIVE_FLAG = aCTIVE_FLAG;
	}

	public Integer getLAST_CHANGE_ID() {
		return LAST_CHANGE_ID;
	}

	public void setLAST_CHANGE_ID(Integer lAST_CHANGE_ID) {
		LAST_CHANGE_ID = lAST_CHANGE_ID;
	}

	public Integer getPRTCL_TIMEOUT() {
		return PRTCL_TIMEOUT;
	}

	public void setPRTCL_TIMEOUT(Integer pRTCL_TIMEOUT) {
		PRTCL_TIMEOUT = pRTCL_TIMEOUT;
	}

	public Date getAUTHOR_CAL_DT() {
		return AUTHOR_CAL_DT;
	}

	public void setAUTHOR_CAL_DT(Date aUTHOR_CAL_DT) {
		AUTHOR_CAL_DT = aUTHOR_CAL_DT;
	}

	public Date getAUTHOR_DT() {
		return AUTHOR_DT;
	}

	public void setAUTHOR_DT(Date aUTHOR_DT) {
		AUTHOR_DT = aUTHOR_DT;
	}

	public Date getMAKER_CAL_DT() {
		return MAKER_CAL_DT;
	}

	public void setMAKER_CAL_DT(Date mAKER_CAL_DT) {
		MAKER_CAL_DT = mAKER_CAL_DT;
	}

	public Date getMAKER_DT() {
		return MAKER_DT;
	}

	public void setMAKER_DT(Date mAKER_DT) {
		MAKER_DT = mAKER_DT;
	}

	public String getTEMPLATE_NAME() {
		return TEMPLATE_NAME;
	}

	public void setTEMPLATE_NAME(String tEMPLATE_NAME) {
		TEMPLATE_NAME = tEMPLATE_NAME;
	}

	public long getParentActivityId() {
		return PARENT_ACTIVITY_ID;
	}

	public void setParentActivityId(long parentActivityId) {
		this.PARENT_ACTIVITY_ID = parentActivityId;
	}
}
