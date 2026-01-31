package com.credentek.fantailp.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "FTP_AGENT_HEARTBEATS_AUDIT_TRIAL")
public class Ftp_Agent_Heartbeats_Audit_Trial {

	@Id
	@Column(name = "ID")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "my_entity_sequence")
	@SequenceGenerator(name = "my_entity_sequence", sequenceName = "FTP_AGENT_HEARTBEATS_AUDIT_TRIAL_SEQ", allocationSize = 1)
	private Long ID;

	public Long getID() {
		return ID;
	}

	public void setID(Long iD) {
		ID = iD;
	}

	private Long AGENT_SERVER_ID;

	private String MACHINE_NAME;

	private String MACHINE_OS;

	private String MACHINE_IP;

	private String AGENT_VERSION;

	private Long AGENT_PORT_NO;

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

	private double TOTAL_RAM;
	
	private Long FREE_DISK;

	private int TOTAL_NUMBER_CPU;

	private String UPTIME;
	
	private Date START_TIME;
	
	private int SEND_THREAD_COUNT;
	
	private int RENV_THREAD_COUNT;
	
	private int SPL_CMD_THREAD_COUNT;
	
	private int CMD_THREAD_COUNT;
	
	private int SEND_USED_REC;
	
	private int RECV_USED_REC;
	
	private int SPL_CMD_USED_REC;
	
	private int CMD_USED_REC;
	
	private double LOAD_AVG_1;
	
	private double LOAD_AVG_2;
	
	private double LOAD_AVG_3;
	
	private Date END_DATE;
	
	private double FREE_RAM;
	
	private Long  TOTAL_SCHEDULE;
	

	public Long getTOTAL_SCHEDULE() {
		return TOTAL_SCHEDULE;
	}

	public void setTOTAL_SCHEDULE(Long tOTAL_SCHEDULE) {
		TOTAL_SCHEDULE = tOTAL_SCHEDULE;
	}

	public double getFREE_RAM() {
		return FREE_RAM;
	}

	public void setFREE_RAM(double fREE_RAM) {
		FREE_RAM = fREE_RAM;
	}

	public Date getSTART_TIME() {
		return START_TIME;
	}

	public void setSTART_TIME(Date sTART_TIME) {
		START_TIME = sTART_TIME;
	}

	public int getSEND_THREAD_COUNT() {
		return SEND_THREAD_COUNT;
	}

	public void setSEND_THREAD_COUNT(int sEND_THREAD_COUNT) {
		SEND_THREAD_COUNT = sEND_THREAD_COUNT;
	}

	public int getRENV_THREAD_COUNT() {
		return RENV_THREAD_COUNT;
	}

	public void setRENV_THREAD_COUNT(int rENV_THREAD_COUNT) {
		RENV_THREAD_COUNT = rENV_THREAD_COUNT;
	}

	public void setTOTAL_RAM(double tOTAL_RAM) {
		TOTAL_RAM = tOTAL_RAM;
	}

	public int getSPL_CMD_THREAD_COUNT() {
		return SPL_CMD_THREAD_COUNT;
	}

	public void setSPL_CMD_THREAD_COUNT(int sPL_CMD_THREAD_COUNT) {
		SPL_CMD_THREAD_COUNT = sPL_CMD_THREAD_COUNT;
	}

	public int getCMD_THREAD_COUNT() {
		return CMD_THREAD_COUNT;
	}

	public void setCMD_THREAD_COUNT(int cMD_THREAD_COUNT) {
		CMD_THREAD_COUNT = cMD_THREAD_COUNT;
	}

	public int getSEND_USED_REC() {
		return SEND_USED_REC;
	}

	public void setSEND_USED_REC(int sEND_USED_REC) {
		SEND_USED_REC = sEND_USED_REC;
	}

	public int getRECV_USED_REC() {
		return RECV_USED_REC;
	}

	public void setRECV_USED_REC(int rECV_USED_REC) {
		RECV_USED_REC = rECV_USED_REC;
	}

	public int getSPL_CMD_USED_REC() {
		return SPL_CMD_USED_REC;
	}

	public void setSPL_CMD_USED_REC(int sPL_CMD_USED_REC) {
		SPL_CMD_USED_REC = sPL_CMD_USED_REC;
	}

	public int getCMD_USED_REC() {
		return CMD_USED_REC;
	}

	public void setCMD_USED_REC(int cMD_USED_REC) {
		CMD_USED_REC = cMD_USED_REC;
	}

	public double getLOAD_AVG_1() {
		return LOAD_AVG_1;
	}

	public void setLOAD_AVG_1(double lOAD_AVG_1) {
		LOAD_AVG_1 = lOAD_AVG_1;
	}

	public double getLOAD_AVG_2() {
		return LOAD_AVG_2;
	}

	public void setLOAD_AVG_2(double lOAD_AVG_2) {
		LOAD_AVG_2 = lOAD_AVG_2;
	}

	public double getLOAD_AVG_3() {
		return LOAD_AVG_3;
	}

	public void setLOAD_AVG_3(double lOAD_AVG_3) {
		LOAD_AVG_3 = lOAD_AVG_3;
	}

	public Date getEND_DATE() {
		return END_DATE;
	}

	public void setEND_DATE(Date eND_DATE) {
		END_DATE = eND_DATE;
	}

	public Double getTOTAL_RAM() {
		return TOTAL_RAM;
	}

	public Long getFREE_DISK() {
		return FREE_DISK;
	}

	public void setFREE_DISK(Long fREE_DISK) {
		FREE_DISK = fREE_DISK;
	}

	public void setTOTAL_RAM(Double tOTAL_RAM) {
		TOTAL_RAM = tOTAL_RAM;
	}

	public int getTOTAL_NUMBER_CPU() {
		return TOTAL_NUMBER_CPU;
	}

	public void setTOTAL_NUMBER_CPU(int tOTAL_NUMBER_CPU) {
		TOTAL_NUMBER_CPU = tOTAL_NUMBER_CPU;
	}

	public String getUPTIME() {
		return UPTIME;
	}

	public void setUPTIME(String uPTIME) {
		UPTIME = uPTIME;
	}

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

	public Long getAGENT_PORT_NO() {
		return AGENT_PORT_NO;
	}

	public void setAGENT_PORT_NO(Long aGENT_PORT_NO) {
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

	public Ftp_Agent_Heartbeats_Audit_Trial() {
		super();
	}

}
