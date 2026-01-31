package com.credentek.fantailp.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="FTP_SCHEDULED_INSTR_MST")
public class Ftp_Scheduled_Inster_Mst {


	public Ftp_Scheduled_Inster_Mst() {

	}

	@Id
	private Long INSTRUCTION_ID;

	private String SOURCE_MACHINE_IP;

	private String SOURCE_MACHINE_NAME;

	private String SOURCE_FOLDER;

	private String DEST_MACHINE_IP;

	private String DEST_MACHINE_NAME;

	private String DEST_FOLDER;

	private String TRANSFER_OPTION;

	private Date START_DATE;

	private String START_TIME;

	private String SPECIFIC_END_DATE;

	private Date END_DATE;

	private String FREQUENCY_TYPE;

	private Integer FREQUENCY_VALUE;

	private Integer TIMEOUT_PERIOD;

	private String FILE_OPTION;

	private String FILE_OPTION_VALUE;

	private String DEST_FILE_NAME;

	private String INCLUDE_SUB_DIRECTORIES;

	private String FILE_OVERWRITE_FLAG;

	private String MOVE_SOURCE_FILE_FLAG;

	private String MOVE_SOURCE_FILE_PATH;

	private String TRANSFER_ON_HOLIDAY;

	private String INITIAL_RESOURCE_CHECK;

	private Long MIN_DEST_DISK_SPACE;

	private Long MIN_NETWORK_BANDWIDTH;

	private String TRANSFER_MODE;

	private String ENCRYPT_DATA;

	private Long NO_OF_CHUNKS;

	private Long CHUNK_SIZE;

	private Long MAX_THREADS;

	private Long CHUNK_RETRY_COUNT;

	private Long FILE_RETRY_COUNT;

	private String GENERATE_ALERT;

	private String RESOURCE_CHK_FAIL_ALERT;

	private String RESOURCE_FAIL_ALERT_TO;

	private String FILE_TRANSFER_FAIL_ALERT;

	private String FILE_TRF_FAIL_ALERT_TO;

	private String TRANSFER_TIMEOUT_ALERT;

	private String TRANSFER_TIMEOUT_ALERT_TO;

	private String FILE_TRANSFER_SUCCESS_ALERT;

	private String FILE_TRF_SUCCESS_ALERT_TO;

	private String EMPTY_FILE_TRF_FLAG;

	private Date NEXT_EXECUTION_DATE;

	private String WORK_IN_PROCESS;

	private Long LAST_REQUEST_NO;

	private Date TIMEOUT_START_TIME;

	private Date TIMEOUT_END_TIME;

	private Long REQUEST_RETRIED_COUNT;

	private String ACTIVE_FLAG;

	private String SOURCE_FILE_NAME;

	private String MAKER_CD;

	private Date MAKER_DT;

	private Date MAKER_CAL_DT;

	private String AUTHOR_CD;

	private Date AUTHOR_DT;

	private Date AUTHOR_CAL_DT;

	private String AUTH_STATUS;

	private Integer LAST_CHANGE_ID;

	private String FILE_RETRY_FAIL_ALERT;

	private String FILE_RETRY_FAIL_ALERT_TO;

	private Integer FTP_DEST_CAN_ID;

	private String BANK_ID;

	private String PRE_SCRIPT;

	private String POST_SCRIPT;

	private String PRE_SCRIPT_EXECUTION_STATUS;

	private String PRE_SCRIPT_FLAG;

	private String POST_SCRIPT_FLAG;

	private Integer PRE_SCRIPT_TIMEOUT;

	private Integer PRTCL_TIMEOUT;

	private String ENC_AT_REST_PUBLIC_KEY;

	private String ENC_AT_REST_PRIVATE_KEY;

	private String ENC_AT_REST_PASSPHRASE;

	private String ENC_AT_REST_TYPE;

	private String PRESCRIPT_CHECKSUM;

	private String POSTSCRIPT_CHECKSUM;

	private String ENCRYPT_AT_REST_FLAG;

	private String DECRYPT_AT_REST_FLAG;

	private String FILE_ENCRYPT_PATTERN;

	private String SIGN_KEY;

	private String VERIFY_KEY;

	private String ENC_AT_REST_SIGN_FLAG;

	private String START_EXECUTION_TIME;

	private String END_EXECUTION_TIME;

	private Long PROCESS_ID;

	private Integer DESTINATION_GRAPH_ID;

	private Integer SOURCE_GRAPH_ID;

	private String  SCHEDULE_NAME;

	private String  INCREMENTAL_FLAG;

	@Column(name = "PARENT_ACTIVITY_ID")
	private long PARENT_ACTIVITY_ID;

	private String SFTP_USER_ID;

	private String SFTP_PASSWORD;

	private String SFTP_KEY;

	private String SFTP_FLAG;

	private String SFTP_TYPE;

	private String SFTP_PROTOCOL;
	
	private String GROWING_FILE_TIME;
	
	

	public String getZERO_BYTE_ALLOW() {
		return ZERO_BYTE_ALLOW;
	}

	public void setZERO_BYTE_ALLOW(String zERO_BYTE_ALLOW) {
		ZERO_BYTE_ALLOW = zERO_BYTE_ALLOW;
	}

	public String getFILE_COMPRESSION() {
		return FILE_COMPRESSION;
	}

	public void setFILE_COMPRESSION(String fILE_COMPRESSION) {
		FILE_COMPRESSION = fILE_COMPRESSION;
	}

	public String getBKP_DIR_SRC() {
		return BKP_DIR_SRC;
	}

	public void setBKP_DIR_SRC(String bKP_DIR_SRC) {
		BKP_DIR_SRC = bKP_DIR_SRC;
	}

	public String getBKP_DIR_DES() {
		return BKP_DIR_DES;
	}

	public void setBKP_DIR_DES(String bKP_DIR_DES) {
		BKP_DIR_DES = bKP_DIR_DES;
	}

	private String ZERO_BYTE_ALLOW;
	
	private String FILE_COMPRESSION;
	
	private String BKP_DIR_SRC;
	
	private String BKP_DIR_DES;
	

	public String getGROWING_FILE_TIME() {
		return GROWING_FILE_TIME;
	}

	public void setGROWING_FILE_TIME(String gROWING_FILE_TIME) {
		GROWING_FILE_TIME = gROWING_FILE_TIME;
	}

	

	public String getINCREMENTAL_FLAG() {
		return INCREMENTAL_FLAG;
	}

	public void setINCREMENTAL_FLAG(String iNCREMENTAL_FLAG) {
		INCREMENTAL_FLAG = iNCREMENTAL_FLAG;
	}


	private Integer PAGE_NO;

	private String SRC_AGENT_ID;

	private String EVENT_BASED_FLAG;

	private String SCHEDULE_TYPE;

	public Long getINSTRUCTION_ID() {
		return INSTRUCTION_ID;
	}

	public void setINSTRUCTION_ID(Long iNSTRUCTION_ID) {
		INSTRUCTION_ID = iNSTRUCTION_ID;
	}

	public String getSOURCE_MACHINE_IP() {
		return SOURCE_MACHINE_IP;
	}

	public void setSOURCE_MACHINE_IP(String sOURCE_MACHINE_IP) {
		SOURCE_MACHINE_IP = sOURCE_MACHINE_IP;
	}

	public String getSOURCE_MACHINE_NAME() {
		return SOURCE_MACHINE_NAME;
	}

	public void setSOURCE_MACHINE_NAME(String sOURCE_MACHINE_NAME) {
		SOURCE_MACHINE_NAME = sOURCE_MACHINE_NAME;
	}

	public String getSOURCE_FOLDER() {
		return SOURCE_FOLDER;
	}

	public void setSOURCE_FOLDER(String sOURCE_FOLDER) {
		SOURCE_FOLDER = sOURCE_FOLDER;
	}

	public String getDEST_MACHINE_IP() {
		return DEST_MACHINE_IP;
	}

	public void setDEST_MACHINE_IP(String dEST_MACHINE_IP) {
		DEST_MACHINE_IP = dEST_MACHINE_IP;
	}

	public String getDEST_MACHINE_NAME() {
		return DEST_MACHINE_NAME;
	}

	public void setDEST_MACHINE_NAME(String dEST_MACHINE_NAME) {
		DEST_MACHINE_NAME = dEST_MACHINE_NAME;
	}

	public String getDEST_FOLDER() {
		return DEST_FOLDER;
	}

	public void setDEST_FOLDER(String dEST_FOLDER) {
		DEST_FOLDER = dEST_FOLDER;
	}

	public String getTRANSFER_OPTION() {
		return TRANSFER_OPTION;
	}

	public void setTRANSFER_OPTION(String tRANSFER_OPTION) {
		TRANSFER_OPTION = tRANSFER_OPTION;
	}

	public Date getSTART_DATE() {
		return START_DATE;
	}

	public void setSTART_DATE(Date sTART_DATE) {
		START_DATE = sTART_DATE;
	}

	public String getSTART_TIME() {
		return START_TIME;
	}

	public void setSTART_TIME(String sTART_TIME) {
		START_TIME = sTART_TIME;
	}

	public String getSPECIFIC_END_DATE() {
		return SPECIFIC_END_DATE;
	}

	public void setSPECIFIC_END_DATE(String sPECIFIC_END_DATE) {
		SPECIFIC_END_DATE = sPECIFIC_END_DATE;
	}

	public Date getEND_DATE() {
		return END_DATE;
	}

	public void setEND_DATE(Date eND_DATE) {
		END_DATE = eND_DATE;
	}

	public String getFREQUENCY_TYPE() {
		return FREQUENCY_TYPE;
	}

	public void setFREQUENCY_TYPE(String fREQUENCY_TYPE) {
		FREQUENCY_TYPE = fREQUENCY_TYPE;
	}

	public Integer getFREQUENCY_VALUE() {
		return FREQUENCY_VALUE;
	}

	public void setFREQUENCY_VALUE(Integer fREQUENCY_VALUE) {
		FREQUENCY_VALUE = fREQUENCY_VALUE;
	}

	public Integer getTIMEOUT_PERIOD() {
		return TIMEOUT_PERIOD;
	}

	public void setTIMEOUT_PERIOD(Integer tIMEOUT_PERIOD) {
		TIMEOUT_PERIOD = tIMEOUT_PERIOD;
	}

	public String getFILE_OPTION() {
		return FILE_OPTION;
	}

	public void setFILE_OPTION(String fILE_OPTION) {
		FILE_OPTION = fILE_OPTION;
	}

	public String getFILE_OPTION_VALUE() {
		return FILE_OPTION_VALUE;
	}

	public void setFILE_OPTION_VALUE(String fILE_OPTION_VALUE) {
		FILE_OPTION_VALUE = fILE_OPTION_VALUE;
	}

	public String getDEST_FILE_NAME() {
		return DEST_FILE_NAME;
	}

	public void setDEST_FILE_NAME(String dEST_FILE_NAME) {
		DEST_FILE_NAME = dEST_FILE_NAME;
	}

	public String getINCLUDE_SUB_DIRECTORIES() {
		return INCLUDE_SUB_DIRECTORIES;
	}

	public void setINCLUDE_SUB_DIRECTORIES(String iNCLUDE_SUB_DIRECTORIES) {
		INCLUDE_SUB_DIRECTORIES = iNCLUDE_SUB_DIRECTORIES;
	}

	public String getFILE_OVERWRITE_FLAG() {
		return FILE_OVERWRITE_FLAG;
	}

	public void setFILE_OVERWRITE_FLAG(String fILE_OVERWRITE_FLAG) {
		FILE_OVERWRITE_FLAG = fILE_OVERWRITE_FLAG;
	}

	public String getMOVE_SOURCE_FILE_FLAG() {
		return MOVE_SOURCE_FILE_FLAG;
	}

	public void setMOVE_SOURCE_FILE_FLAG(String mOVE_SOURCE_FILE_FLAG) {
		MOVE_SOURCE_FILE_FLAG = mOVE_SOURCE_FILE_FLAG;
	}

	public String getMOVE_SOURCE_FILE_PATH() {
		return MOVE_SOURCE_FILE_PATH;
	}

	public void setMOVE_SOURCE_FILE_PATH(String mOVE_SOURCE_FILE_PATH) {
		MOVE_SOURCE_FILE_PATH = mOVE_SOURCE_FILE_PATH;
	}

	public String getTRANSFER_ON_HOLIDAY() {
		return TRANSFER_ON_HOLIDAY;
	}

	public void setTRANSFER_ON_HOLIDAY(String tRANSFER_ON_HOLIDAY) {
		TRANSFER_ON_HOLIDAY = tRANSFER_ON_HOLIDAY;
	}

	public String getINITIAL_RESOURCE_CHECK() {
		return INITIAL_RESOURCE_CHECK;
	}

	public void setINITIAL_RESOURCE_CHECK(String iNITIAL_RESOURCE_CHECK) {
		INITIAL_RESOURCE_CHECK = iNITIAL_RESOURCE_CHECK;
	}

	public Long getMIN_DEST_DISK_SPACE() {
		return MIN_DEST_DISK_SPACE;
	}

	public void setMIN_DEST_DISK_SPACE(Long mIN_DEST_DISK_SPACE) {
		MIN_DEST_DISK_SPACE = mIN_DEST_DISK_SPACE;
	}

	public Long getMIN_NETWORK_BANDWIDTH() {
		return MIN_NETWORK_BANDWIDTH;
	}

	public void setMIN_NETWORK_BANDWIDTH(Long mIN_NETWORK_BANDWIDTH) {
		MIN_NETWORK_BANDWIDTH = mIN_NETWORK_BANDWIDTH;
	}

	public String getTRANSFER_MODE() {
		return TRANSFER_MODE;
	}

	public void setTRANSFER_MODE(String tRANSFER_MODE) {
		TRANSFER_MODE = tRANSFER_MODE;
	}

	public String getENCRYPT_DATA() {
		return ENCRYPT_DATA;
	}

	public void setENCRYPT_DATA(String eNCRYPT_DATA) {
		ENCRYPT_DATA = eNCRYPT_DATA;
	}

	public Long getNO_OF_CHUNKS() {
		return NO_OF_CHUNKS;
	}

	public void setNO_OF_CHUNKS(Long nO_OF_CHUNKS) {
		NO_OF_CHUNKS = nO_OF_CHUNKS;
	}

	public Long getCHUNK_SIZE() {
		return CHUNK_SIZE;
	}

	public void setCHUNK_SIZE(Long cHUNK_SIZE) {
		CHUNK_SIZE = cHUNK_SIZE;
	}

	public Long getMAX_THREADS() {
		return MAX_THREADS;
	}

	public void setMAX_THREADS(Long mAX_THREADS) {
		MAX_THREADS = mAX_THREADS;
	}

	public Long getCHUNK_RETRY_COUNT() {
		return CHUNK_RETRY_COUNT;
	}

	public void setCHUNK_RETRY_COUNT(Long cHUNK_RETRY_COUNT) {
		CHUNK_RETRY_COUNT = cHUNK_RETRY_COUNT;
	}

	public Long getFILE_RETRY_COUNT() {
		return FILE_RETRY_COUNT;
	}

	public void setFILE_RETRY_COUNT(Long fILE_RETRY_COUNT) {
		FILE_RETRY_COUNT = fILE_RETRY_COUNT;
	}

	public String getGENERATE_ALERT() {
		return GENERATE_ALERT;
	}

	public void setGENERATE_ALERT(String gENERATE_ALERT) {
		GENERATE_ALERT = gENERATE_ALERT;
	}

	public String getRESOURCE_CHK_FAIL_ALERT() {
		return RESOURCE_CHK_FAIL_ALERT;
	}

	public void setRESOURCE_CHK_FAIL_ALERT(String rESOURCE_CHK_FAIL_ALERT) {
		RESOURCE_CHK_FAIL_ALERT = rESOURCE_CHK_FAIL_ALERT;
	}

	public String getRESOURCE_FAIL_ALERT_TO() {
		return RESOURCE_FAIL_ALERT_TO;
	}

	public void setRESOURCE_FAIL_ALERT_TO(String rESOURCE_FAIL_ALERT_TO) {
		RESOURCE_FAIL_ALERT_TO = rESOURCE_FAIL_ALERT_TO;
	}

	public String getFILE_TRANSFER_FAIL_ALERT() {
		return FILE_TRANSFER_FAIL_ALERT;
	}

	public void setFILE_TRANSFER_FAIL_ALERT(String fILE_TRANSFER_FAIL_ALERT) {
		FILE_TRANSFER_FAIL_ALERT = fILE_TRANSFER_FAIL_ALERT;
	}

	public String getFILE_TRF_FAIL_ALERT_TO() {
		return FILE_TRF_FAIL_ALERT_TO;
	}

	public void setFILE_TRF_FAIL_ALERT_TO(String fILE_TRF_FAIL_ALERT_TO) {
		FILE_TRF_FAIL_ALERT_TO = fILE_TRF_FAIL_ALERT_TO;
	}

	public String getTRANSFER_TIMEOUT_ALERT() {
		return TRANSFER_TIMEOUT_ALERT;
	}

	public void setTRANSFER_TIMEOUT_ALERT(String tRANSFER_TIMEOUT_ALERT) {
		TRANSFER_TIMEOUT_ALERT = tRANSFER_TIMEOUT_ALERT;
	}

	public String getTRANSFER_TIMEOUT_ALERT_TO() {
		return TRANSFER_TIMEOUT_ALERT_TO;
	}

	public void setTRANSFER_TIMEOUT_ALERT_TO(String tRANSFER_TIMEOUT_ALERT_TO) {
		TRANSFER_TIMEOUT_ALERT_TO = tRANSFER_TIMEOUT_ALERT_TO;
	}

	public String getFILE_TRANSFER_SUCCESS_ALERT() {
		return FILE_TRANSFER_SUCCESS_ALERT;
	}

	public void setFILE_TRANSFER_SUCCESS_ALERT(String fILE_TRANSFER_SUCCESS_ALERT) {
		FILE_TRANSFER_SUCCESS_ALERT = fILE_TRANSFER_SUCCESS_ALERT;
	}

	public String getFILE_TRF_SUCCESS_ALERT_TO() {
		return FILE_TRF_SUCCESS_ALERT_TO;
	}

	public void setFILE_TRF_SUCCESS_ALERT_TO(String fILE_TRF_SUCCESS_ALERT_TO) {
		FILE_TRF_SUCCESS_ALERT_TO = fILE_TRF_SUCCESS_ALERT_TO;
	}

	public String getEMPTY_FILE_TRF_FLAG() {
		return EMPTY_FILE_TRF_FLAG;
	}

	public void setEMPTY_FILE_TRF_FLAG(String eMPTY_FILE_TRF_FLAG) {
		EMPTY_FILE_TRF_FLAG = eMPTY_FILE_TRF_FLAG;
	}

	public Date getNEXT_EXECUTION_DATE() {
		return NEXT_EXECUTION_DATE;
	}

	public void setNEXT_EXECUTION_DATE(Date nEXT_EXECUTION_DATE) {
		NEXT_EXECUTION_DATE = nEXT_EXECUTION_DATE;
	}

	public String getWORK_IN_PROCESS() {
		return WORK_IN_PROCESS;
	}

	public void setWORK_IN_PROCESS(String wORK_IN_PROCESS) {
		WORK_IN_PROCESS = wORK_IN_PROCESS;
	}

	public Long getLAST_REQUEST_NO() {
		return LAST_REQUEST_NO;
	}

	public void setLAST_REQUEST_NO(Long lAST_REQUEST_NO) {
		LAST_REQUEST_NO = lAST_REQUEST_NO;
	}

	public Date getTIMEOUT_START_TIME() {
		return TIMEOUT_START_TIME;
	}

	public void setTIMEOUT_START_TIME(Date tIMEOUT_START_TIME) {
		TIMEOUT_START_TIME = tIMEOUT_START_TIME;
	}

	public Date getTIMEOUT_END_TIME() {
		return TIMEOUT_END_TIME;
	}

	public void setTIMEOUT_END_TIME(Date tIMEOUT_END_TIME) {
		TIMEOUT_END_TIME = tIMEOUT_END_TIME;
	}

	public Long getREQUEST_RETRIED_COUNT() {
		return REQUEST_RETRIED_COUNT;
	}

	public void setREQUEST_RETRIED_COUNT(Long rEQUEST_RETRIED_COUNT) {
		REQUEST_RETRIED_COUNT = rEQUEST_RETRIED_COUNT;
	}

	public String getACTIVE_FLAG() {
		return ACTIVE_FLAG;
	}

	public void setACTIVE_FLAG(String aCTIVE_FLAG) {
		ACTIVE_FLAG = aCTIVE_FLAG;
	}

	public String getSOURCE_FILE_NAME() {
		return SOURCE_FILE_NAME;
	}

	public void setSOURCE_FILE_NAME(String sOURCE_FILE_NAME) {
		SOURCE_FILE_NAME = sOURCE_FILE_NAME;
	}

	public String getMAKER_CD() {
		return MAKER_CD;
	}

	public void setMAKER_CD(String mAKER_CD) {
		MAKER_CD = mAKER_CD;
	}

	public Date getMAKER_DT() {
		return MAKER_DT;
	}

	public void setMAKER_DT(Date mAKER_DT) {
		MAKER_DT = mAKER_DT;
	}

	public Date getMAKER_CAL_DT() {
		return MAKER_CAL_DT;
	}

	public void setMAKER_CAL_DT(Date mAKER_CAL_DT) {
		MAKER_CAL_DT = mAKER_CAL_DT;
	}

	public String getAUTHOR_CD() {
		return AUTHOR_CD;
	}

	public void setAUTHOR_CD(String aUTHOR_CD) {
		AUTHOR_CD = aUTHOR_CD;
	}

	public Date getAUTHOR_DT() {
		return AUTHOR_DT;
	}

	public void setAUTHOR_DT(Date aUTHOR_DT) {
		AUTHOR_DT = aUTHOR_DT;
	}

	public Date getAUTHOR_CAL_DT() {
		return AUTHOR_CAL_DT;
	}

	public void setAUTHOR_CAL_DT(Date aUTHOR_CAL_DT) {
		AUTHOR_CAL_DT = aUTHOR_CAL_DT;
	}

	public String getAUTH_STATUS() {
		return AUTH_STATUS;
	}

	public void setAUTH_STATUS(String aUTH_STATUS) {
		AUTH_STATUS = aUTH_STATUS;
	}

	public Integer getLAST_CHANGE_ID() {
		return LAST_CHANGE_ID;
	}

	public void setLAST_CHANGE_ID(Integer lAST_CHANGE_ID) {
		LAST_CHANGE_ID = lAST_CHANGE_ID;
	}

	public String getFILE_RETRY_FAIL_ALERT() {
		return FILE_RETRY_FAIL_ALERT;
	}

	public void setFILE_RETRY_FAIL_ALERT(String fILE_RETRY_FAIL_ALERT) {
		FILE_RETRY_FAIL_ALERT = fILE_RETRY_FAIL_ALERT;
	}

	public String getFILE_RETRY_FAIL_ALERT_TO() {
		return FILE_RETRY_FAIL_ALERT_TO;
	}

	public void setFILE_RETRY_FAIL_ALERT_TO(String fILE_RETRY_FAIL_ALERT_TO) {
		FILE_RETRY_FAIL_ALERT_TO = fILE_RETRY_FAIL_ALERT_TO;
	}

	public Integer getFTP_DEST_CAN_ID() {
		return FTP_DEST_CAN_ID;
	}

	public void setFTP_DEST_CAN_ID(Integer fTP_DEST_CAN_ID) {
		FTP_DEST_CAN_ID = fTP_DEST_CAN_ID;
	}

	public String getBANK_ID() {
		return BANK_ID;
	}

	public void setBANK_ID(String bANK_ID) {
		BANK_ID = bANK_ID;
	}

	public String getPRE_SCRIPT() {
		return PRE_SCRIPT;
	}

	public void setPRE_SCRIPT(String pRE_SCRIPT) {
		PRE_SCRIPT = pRE_SCRIPT;
	}

	public String getPOST_SCRIPT() {
		return POST_SCRIPT;
	}

	public void setPOST_SCRIPT(String pOST_SCRIPT) {
		POST_SCRIPT = pOST_SCRIPT;
	}

	public String getPRE_SCRIPT_EXECUTION_STATUS() {
		return PRE_SCRIPT_EXECUTION_STATUS;
	}

	public void setPRE_SCRIPT_EXECUTION_STATUS(String pRE_SCRIPT_EXECUTION_STATUS) {
		PRE_SCRIPT_EXECUTION_STATUS = pRE_SCRIPT_EXECUTION_STATUS;
	}

	public String getPRE_SCRIPT_FLAG() {
		return PRE_SCRIPT_FLAG;
	}

	public void setPRE_SCRIPT_FLAG(String pRE_SCRIPT_FLAG) {
		PRE_SCRIPT_FLAG = pRE_SCRIPT_FLAG;
	}

	public String getPOST_SCRIPT_FLAG() {
		return POST_SCRIPT_FLAG;
	}

	public void setPOST_SCRIPT_FLAG(String pOST_SCRIPT_FLAG) {
		POST_SCRIPT_FLAG = pOST_SCRIPT_FLAG;
	}

	public Integer getPRE_SCRIPT_TIMEOUT() {
		return PRE_SCRIPT_TIMEOUT;
	}

	public void setPRE_SCRIPT_TIMEOUT(Integer pRE_SCRIPT_TIMEOUT) {
		PRE_SCRIPT_TIMEOUT = pRE_SCRIPT_TIMEOUT;
	}

	public Integer getPRTCL_TIMEOUT() {
		return PRTCL_TIMEOUT;
	}

	public void setPRTCL_TIMEOUT(Integer pRTCL_TIMEOUT) {
		PRTCL_TIMEOUT = pRTCL_TIMEOUT;
	}

	public String getENC_AT_REST_PUBLIC_KEY() {
		return ENC_AT_REST_PUBLIC_KEY;
	}

	public void setENC_AT_REST_PUBLIC_KEY(String eNC_AT_REST_PUBLIC_KEY) {
		ENC_AT_REST_PUBLIC_KEY = eNC_AT_REST_PUBLIC_KEY;
	}

	public String getENC_AT_REST_PRIVATE_KEY() {
		return ENC_AT_REST_PRIVATE_KEY;
	}

	public void setENC_AT_REST_PRIVATE_KEY(String eNC_AT_REST_PRIVATE_KEY) {
		ENC_AT_REST_PRIVATE_KEY = eNC_AT_REST_PRIVATE_KEY;
	}

	public String getENC_AT_REST_PASSPHRASE() {
		return ENC_AT_REST_PASSPHRASE;
	}

	public void setENC_AT_REST_PASSPHRASE(String eNC_AT_REST_PASSPHRASE) {
		ENC_AT_REST_PASSPHRASE = eNC_AT_REST_PASSPHRASE;
	}

	public String getENC_AT_REST_TYPE() {
		return ENC_AT_REST_TYPE;
	}

	public void setENC_AT_REST_TYPE(String eNC_AT_REST_TYPE) {
		ENC_AT_REST_TYPE = eNC_AT_REST_TYPE;
	}

	public String getPRESCRIPT_CHECKSUM() {
		return PRESCRIPT_CHECKSUM;
	}

	public void setPRESCRIPT_CHECKSUM(String pRESCRIPT_CHECKSUM) {
		PRESCRIPT_CHECKSUM = pRESCRIPT_CHECKSUM;
	}

	public String getPOSTSCRIPT_CHECKSUM() {
		return POSTSCRIPT_CHECKSUM;
	}

	public void setPOSTSCRIPT_CHECKSUM(String pOSTSCRIPT_CHECKSUM) {
		POSTSCRIPT_CHECKSUM = pOSTSCRIPT_CHECKSUM;
	}

	public String getENCRYPT_AT_REST_FLAG() {
		return ENCRYPT_AT_REST_FLAG;
	}

	public void setENCRYPT_AT_REST_FLAG(String eNCRYPT_AT_REST_FLAG) {
		ENCRYPT_AT_REST_FLAG = eNCRYPT_AT_REST_FLAG;
	}

	public String getDECRYPT_AT_REST_FLAG() {
		return DECRYPT_AT_REST_FLAG;
	}

	public void setDECRYPT_AT_REST_FLAG(String dECRYPT_AT_REST_FLAG) {
		DECRYPT_AT_REST_FLAG = dECRYPT_AT_REST_FLAG;
	}

	public String getFILE_ENCRYPT_PATTERN() {
		return FILE_ENCRYPT_PATTERN;
	}

	public void setFILE_ENCRYPT_PATTERN(String fILE_ENCRYPT_PATTERN) {
		FILE_ENCRYPT_PATTERN = fILE_ENCRYPT_PATTERN;
	}

	public String getSIGN_KEY() {
		return SIGN_KEY;
	}

	public void setSIGN_KEY(String sIGN_KEY) {
		SIGN_KEY = sIGN_KEY;
	}

	public String getVERIFY_KEY() {
		return VERIFY_KEY;
	}

	public void setVERIFY_KEY(String vERIFY_KEY) {
		VERIFY_KEY = vERIFY_KEY;
	}

	public String getENC_AT_REST_SIGN_FLAG() {
		return ENC_AT_REST_SIGN_FLAG;
	}

	public void setENC_AT_REST_SIGN_FLAG(String eNC_AT_REST_SIGN_FLAG) {
		ENC_AT_REST_SIGN_FLAG = eNC_AT_REST_SIGN_FLAG;
	}

	public String getSTART_EXECUTION_TIME() {
		return START_EXECUTION_TIME;
	}

	public void setSTART_EXECUTION_TIME(String sTART_EXECUTION_TIME) {
		START_EXECUTION_TIME = sTART_EXECUTION_TIME;
	}

	public String getEND_EXECUTION_TIME() {
		return END_EXECUTION_TIME;
	}

	public void setEND_EXECUTION_TIME(String eND_EXECUTION_TIME) {
		END_EXECUTION_TIME = eND_EXECUTION_TIME;
	}

	public Long getPROCESS_ID() {
		return PROCESS_ID;
	}

	public void setPROCESS_ID(Long pROCESS_ID) {
		PROCESS_ID = pROCESS_ID;
	}

	public Integer getDESTINATION_GRAPH_ID() {
		return DESTINATION_GRAPH_ID;
	}

	public void setDESTINATION_GRAPH_ID(Integer dESTINATION_GRAPH_ID) {
		DESTINATION_GRAPH_ID = dESTINATION_GRAPH_ID;
	}

	public Integer getSOURCE_GRAPH_ID() {
		return SOURCE_GRAPH_ID;
	}

	public void setSOURCE_GRAPH_ID(Integer sOURCE_GRAPH_ID) {
		SOURCE_GRAPH_ID = sOURCE_GRAPH_ID;
	}

	public String getSCHEDULE_NAME() {
		return SCHEDULE_NAME;
	}

	public void setSCHEDULE_NAME(String sCHEDULE_NAME) {
		SCHEDULE_NAME = sCHEDULE_NAME;
	}

	public Integer getPAGE_NO() {
		return PAGE_NO;
	}

	public void setPAGE_NO(Integer pAGE_NO) {
		PAGE_NO = pAGE_NO;
	}

	public String getSRC_AGENT_ID() {
		return SRC_AGENT_ID;
	}

	public void setSRC_AGENT_ID(String sRC_AGENT_ID) {
		SRC_AGENT_ID = sRC_AGENT_ID;
	}

	public String getEVENT_BASED_FLAG() {
		return EVENT_BASED_FLAG;
	}

	public void setEVENT_BASED_FLAG(String eVENT_BASED_FLAG) {
		EVENT_BASED_FLAG = eVENT_BASED_FLAG;
	}

	public String getSCHEDULE_TYPE() {
		return SCHEDULE_TYPE;
	}

	public void setSCHEDULE_TYPE(String sCHEDULE_TYPE) {
		SCHEDULE_TYPE = sCHEDULE_TYPE;
	}

	public long getPARENT_ACTIVITY_ID() {
		return PARENT_ACTIVITY_ID;
	}

	public void setPARENT_ACTIVITY_ID(long pARENT_ACTIVITY_ID) {
		PARENT_ACTIVITY_ID = pARENT_ACTIVITY_ID;
	}

	public String getSFTP_USER_ID() {
		return SFTP_USER_ID;
	}

	public void setSFTP_USER_ID(String sFTP_USER_ID) {
		SFTP_USER_ID = sFTP_USER_ID;
	}

	public String getSFTP_PASSWORD() {
		return SFTP_PASSWORD;
	}

	public void setSFTP_PASSWORD(String sFTP_PASSWORD) {
		SFTP_PASSWORD = sFTP_PASSWORD;
	}

	public String getSFTP_KEY() {
		return SFTP_KEY;
	}

	public void setSFTP_KEY(String sFTP_KEY) {
		SFTP_KEY = sFTP_KEY;
	}

	public String getSFTP_FLAG() {
		return SFTP_FLAG;
	}

	public void setSFTP_FLAG(String sFTP_FLAG) {
		SFTP_FLAG = sFTP_FLAG;
	}

	public String getSFTP_TYPE() {
		return SFTP_TYPE;
	}

	public void setSFTP_TYPE(String sFTP_TYPE) {
		SFTP_TYPE = sFTP_TYPE;
	}

	public String getSFTP_PROTOCOL() {
		return SFTP_PROTOCOL;
	}

	public void setSFTP_PROTOCOL(String sFTP_PROTOCOL) {
		SFTP_PROTOCOL = sFTP_PROTOCOL;
	}

}
