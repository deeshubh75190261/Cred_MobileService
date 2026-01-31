package com.credentek.fantailp.entity;

import java.util.Date;

import javax.persistence.*;

@Entity
@Table(name="FTP_AGENT_HEARTBEATS")
public class Ftp_Agent_HeartBeat {
	
	@Id
	private Long AGENT_SERVER_ID;
	
	private String MACHINE_NAME;
	
	private String MACHINE_OS;
	
	private String MACHINE_IP;
	
	private String AGENT_VERSION;
	
	private Integer AGENT_PORT_NO;
	
	private String VERSION_UPDATE_DATE;
	
	private Date LAST_ACTIVE_DATE;
	
	private String UPGRADE_REQUIRED_FLAG;
	
	private String AGENT_HEARTBEAT_STATUS;
	
	private String SERVICE_STATUS;
	
	private Date LAST_KEY_UPDATED;

	private String LAST_FILE_TRF_FLAG;
	
	private Date LAST_SUCESS_FILE_TRF_DT;
	
	private Date LAST_FAIL_FILE_TRF_DT;
	
	private String BANK_ID;
	
	@Column(name="TOTAL_RAM")
	private Double ramSize;
	
	@Column(name="FREE_RAM")
	private Double freeRam;
	
	public Double getFreeRam() {
		return freeRam;
	}

	public void setFreeRam(Double freeRam) {
		this.freeRam = freeRam;
	}

	public Long getCmdThread() {
		return cmdThread;
	}

	public void setCmdThread(Long cmdThread) {
		this.cmdThread = cmdThread;
	}

	public Long getSplCmdThread() {
		return splCmdThread;
	}

	public void setSplCmdThread(Long splCmdThread) {
		this.splCmdThread = splCmdThread;
	}

	public Long getRenvThread() {
		return renvThread;
	}

	@Column(name="TOTAL_NUMBER_CPU")
	private Long noCPU;
	
	@Column(name="FREE_DISK")
	private Double freeDiscSize;
	
	@Column(name="UPTIME")
	private String upTime;
	
	@Column(name="START_TIME")
	private Date startTime;
	
	@Column(name="SEND_THREAD_COUNT")
	private Long sendThread;
	
	@Column(name="RENV_THREAD_COUNT")
	private Long renvThread;
	
	@Column(name="CMD_THREAD_COUNT")
	private Long cmdThread;
	
	@Column(name="CMD_USED_REC")
	private Long cmdUsedRec;
	
	@Column(name="SEND_USED_REC")
	private Long sendUsedRec;
	
	@Column(name="RECV_USED_REC")
	private Long recivedUsedRec;
	
	@Column(name="SPL_CMD_USED_REC")
	private Long splCmdUsedRec;
	
	@Column(name="SPL_CMD_THREAD_COUNT")
	private Long splCmdThread;
	
	@Column(name="LOAD_AVG_1")
	private Double loadAvg1;
	
	@Column(name="LOAD_AVG_2")
	private Double loadAvg2;
	
	@Column(name="LOAD_AVG_3")
	private Double loadAvg3;

	public Long getAGENT_SERVER_ID() {
		return AGENT_SERVER_ID;
	}

	public void setAGENT_SERVER_ID(Long aGENT_SERVER_ID) {
		AGENT_SERVER_ID = aGENT_SERVER_ID;
	}

	public String getMACHINE_NAME() {
		return MACHINE_NAME;
	}

	public void setMACHINE_NAME(String mACHINE_NAME) {
		MACHINE_NAME = mACHINE_NAME;
	}

	public String getMACHINE_OS() {
		return MACHINE_OS;
	}

	public void setMACHINE_OS(String mACHINE_OS) {
		MACHINE_OS = mACHINE_OS;
	}

	public String getMACHINE_IP() {
		return MACHINE_IP;
	}

	public void setMACHINE_IP(String mACHINE_IP) {
		MACHINE_IP = mACHINE_IP;
	}

	public String getAGENT_VERSION() {
		return AGENT_VERSION;
	}

	public void setAGENT_VERSION(String aGENT_VERSION) {
		AGENT_VERSION = aGENT_VERSION;
	}

	public Integer getAGENT_PORT_NO() {
		return AGENT_PORT_NO;
	}

	public void setAGENT_PORT_NO(Integer aGENT_PORT_NO) {
		AGENT_PORT_NO = aGENT_PORT_NO;
	}

	public String getVERSION_UPDATE_DATE() {
		return VERSION_UPDATE_DATE;
	}

	public void setVERSION_UPDATE_DATE(String vERSION_UPDATE_DATE) {
		VERSION_UPDATE_DATE = vERSION_UPDATE_DATE;
	}

	public Date getLAST_ACTIVE_DATE() {
		return LAST_ACTIVE_DATE;
	}

	public void setLAST_ACTIVE_DATE(Date lAST_ACTIVE_DATE) {
		LAST_ACTIVE_DATE = lAST_ACTIVE_DATE;
	}

	public String getUPGRADE_REQUIRED_FLAG() {
		return UPGRADE_REQUIRED_FLAG;
	}

	public void setUPGRADE_REQUIRED_FLAG(String uPGRADE_REQUIRED_FLAG) {
		UPGRADE_REQUIRED_FLAG = uPGRADE_REQUIRED_FLAG;
	}

	public String getAGENT_HEARTBEAT_STATUS() {
		return AGENT_HEARTBEAT_STATUS;
	}

	public void setAGENT_HEARTBEAT_STATUS(String aGENT_HEARTBEAT_STATUS) {
		AGENT_HEARTBEAT_STATUS = aGENT_HEARTBEAT_STATUS;
	}

	public String getSERVICE_STATUS() {
		return SERVICE_STATUS;
	}

	public void setSERVICE_STATUS(String sERVICE_STATUS) {
		SERVICE_STATUS = sERVICE_STATUS;
	}

	public Date getLAST_KEY_UPDATED() {
		return LAST_KEY_UPDATED;
	}

	public void setLAST_KEY_UPDATED(Date lAST_KEY_UPDATED) {
		LAST_KEY_UPDATED = lAST_KEY_UPDATED;
	}

	public String getLAST_FILE_TRF_FLAG() {
		return LAST_FILE_TRF_FLAG;
	}

	public void setLAST_FILE_TRF_FLAG(String lAST_FILE_TRF_FLAG) {
		LAST_FILE_TRF_FLAG = lAST_FILE_TRF_FLAG;
	}

	public Date getLAST_SUCESS_FILE_TRF_DT() {
		return LAST_SUCESS_FILE_TRF_DT;
	}

	public void setLAST_SUCESS_FILE_TRF_DT(Date lAST_SUCESS_FILE_TRF_DT) {
		LAST_SUCESS_FILE_TRF_DT = lAST_SUCESS_FILE_TRF_DT;
	}

	public Date getLAST_FAIL_FILE_TRF_DT() {
		return LAST_FAIL_FILE_TRF_DT;
	}

	public void setLAST_FAIL_FILE_TRF_DT(Date lAST_FAIL_FILE_TRF_DT) {
		LAST_FAIL_FILE_TRF_DT = lAST_FAIL_FILE_TRF_DT;
	}

	public String getBANK_ID() {
		return BANK_ID;
	}

	public void setBANK_ID(String bANK_ID) {
		BANK_ID = bANK_ID;
	}

	public Double getRamSize() {
		return ramSize;
	}

	public void setRamSize(Double ramSize) {
		this.ramSize = ramSize;
	}

	public Long getNoCPU() {
		return noCPU;
	}

	public void setNoCPU(Long noCPU) {
		this.noCPU = noCPU;
	}

	public Double getFreeDiscSize() {
		return freeDiscSize;
	}

	public void setFreeDiscSize(Double freeDiscSize) {
		this.freeDiscSize = freeDiscSize;
	}

	public String getUpTime() {
		return upTime;
	}

	public void setUpTime(String upTime) {
		this.upTime = upTime;
	}

	public Date getStartTime() {
		return startTime;
	}

	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	public Long getSendThread() {
		return sendThread;
	}

	public void setSendThread(Long sendThread) {
		this.sendThread = sendThread;
	}

	public Long getRenvThreed() {
		return renvThread;
	}

	public void setRenvThread(Long renvThread) {
		this.renvThread = renvThread;
	}

	public Long getCmdThreed() {
		return cmdThread;
	}

	public void setCmdThreed(Long cmdThreed) {
		this.cmdThread = cmdThreed;
	}

	public Long getCmdUsedRec() {
		return cmdUsedRec;
	}

	public void setCmdUsedRec(Long cmdUsedRec) {
		this.cmdUsedRec = cmdUsedRec;
	}

	public Long getSendUsedRec() {
		return sendUsedRec;
	}

	public void setSendUsedRec(Long sendUsedRec) {
		this.sendUsedRec = sendUsedRec;
	}

	public Long getRecivedUsedRec() {
		return recivedUsedRec;
	}

	public void setRecivedUsedRec(Long recivedUsedRec) {
		this.recivedUsedRec = recivedUsedRec;
	}

	public Long getSplCmdUsedRec() {
		return splCmdUsedRec;
	}

	public void setSplCmdUsedRec(Long splCmdUsedRec) {
		this.splCmdUsedRec = splCmdUsedRec;
	}

	public Long getSplCmdThreed() {
		return splCmdThread;
	}

	public void setSplCmdThreed(Long splCmdThreed) {
		this.splCmdThread = splCmdThreed;
	}

	public Double getLoadAvg1() {
		return loadAvg1;
	}

	public void setLoadAvg1(Double loadAvg1) {
		this.loadAvg1 = loadAvg1;
	}

	public Double getLoadAvg2() {
		return loadAvg2;
	}

	public void setLoadAvg2(Double loadAvg2) {
		this.loadAvg2 = loadAvg2;
	}

	public Double getLoadAvg3() {
		return loadAvg3;
	}

	public void setLoadAvg3(Double loadAvg3) {
		this.loadAvg3 = loadAvg3;
	}

}
