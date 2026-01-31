package com.credentek.fantailp.passiveagentservice;

import java.net.InetAddress;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;

import com.credentek.fantailp.common.AgentRequest;
import com.credentek.fantailp.common.Constants;
import com.credentek.fantailp.common.CreateZipFile;
import com.credentek.fantailp.common.ProcessingStatus;
import com.credentek.fantailp.common.Sequence;
import com.credentek.fantailp.common.SocketConnection;
import com.credentek.fantailp.common.Status;
import com.credentek.fantailp.common.Utils;
import com.credentek.fantailp.entity.Ftp_Agent_HeartBeat;
import com.credentek.fantailp.entity.Ftp_Agent_Heartbeats_Audit_Trial;
import com.credentek.fantailp.entity.Ftp_Agent_Mst;
import com.credentek.fantailp.entity.Ftp_Agent_Rls_Version_Dtl;
import com.credentek.fantailp.entity.Ftp_File_Upload_Dtl;
import com.credentek.fantailp.entity.Ftp_Pending_File_Dtl;
import com.credentek.fantailp.entity.Ftp_Service_Request;
import com.credentek.fantailp.model.PassiveAgentModel;
import com.credentek.fantailp.model.RequestData_RequestId;
import com.credentek.fantailp.model.UpdateFtpFileUploadDtlRequest;
import com.credentek.fantailp.passiveagentdao.PassiveAgentDao;

@Service
public class PassiveAgentServiceImpl implements PassiveAgentService {

	protected Logger log = LogManager.getLogger(PassiveAgentServiceImpl.class);

	@Autowired
	private PassiveAgentDao passiveAgentDao;

	@Autowired
	private Sequence sequence;

	@Autowired
	private SocketConnection socketConnection;

	Status m_status = new Status();

	@Override
	public Map<String, String> getAgentUpgradeDetails(PassiveAgentModel ftpAgentUpgradeModel) {
		log.info("Inside PassiveAgentServiceImpl's getAgentUpgradeDetails");
		Map<String, String> agentUpgradeDetailsMap = new HashMap<>();
		List<Ftp_Agent_Mst> list = null;
		List<Object[]> list1 = null;
		String l_new_VersionId = "";
		String agntVersion = "";
		String apFlag = "";
		String UpgdFlag = "";
		if (ftpAgentUpgradeModel != null) {
			list = passiveAgentDao.getFtpAgentInfo(ftpAgentUpgradeModel.getMachineName());
			if (!list.isEmpty()) {
				for (Ftp_Agent_Mst ftpAgentObj : list) {
					agntVersion = String.valueOf(ftpAgentObj.getAGENT_VERSION());
					apFlag = String.valueOf(ftpAgentObj.getAP_FLAG());
					l_new_VersionId = String.valueOf(ftpAgentObj.getNEXT_VERSION_ID());
					UpgdFlag = String.valueOf(ftpAgentObj.getVERSION_UPGRADE_STATUS());
				}
			}
			double currVer = 0;
			double newVer = 0;
			if ("Y".equals(UpgdFlag)) {
				if (agntVersion.split("\\.").length <= 2) {
					currVer = Double.parseDouble(agntVersion);
				} else {
					currVer = Double.parseDouble(agntVersion.substring(0, agntVersion.lastIndexOf(".")));
				}

				if (l_new_VersionId.split("\\.").length <= 2) {
					newVer = Double.parseDouble(l_new_VersionId);
				} else {
					newVer = Double.parseDouble(l_new_VersionId.substring(0, l_new_VersionId.lastIndexOf(".")));
				}

				if (currVer >= newVer) {
					agentUpgradeDetailsMap.put("Msg", "Already on latest version");
					agentUpgradeDetailsMap.put("ApMode", apFlag);
				} else {
					list1 = passiveAgentDao.getFtpAgentRlsVersionDtlsInfo(apFlag, l_new_VersionId);
					if (list1.size() > 0) {
						for (Object[] obj : list1) {
							agentUpgradeDetailsMap.put("Msg", "YES");
							agentUpgradeDetailsMap.put("FILE_NAME", Utils.safeString(String.valueOf(obj[0])));
							agentUpgradeDetailsMap.put("DownloadLink", Utils.safeString(String.valueOf(obj[1])));
							agentUpgradeDetailsMap.put("FileBytes", Utils.safeString(String.valueOf(obj[2])));
							agentUpgradeDetailsMap.put("ApMode", apFlag);
						}
					} else {
						agentUpgradeDetailsMap.put("Msg", "Download Details not available");
						agentUpgradeDetailsMap.put("ApMode", apFlag);
					}
				}
			} else {
				agentUpgradeDetailsMap.put("Msg", "Upgrade not available");
				agentUpgradeDetailsMap.put("ApMode", apFlag);
			}
		}

		if (agentUpgradeDetailsMap.size() > 0) {
			for (Map.Entry<String, String> agentUpgradeDtlsEntry : agentUpgradeDetailsMap.entrySet()) {
				if (agentUpgradeDtlsEntry.getKey().equals("ApMode")) {
					if (agentUpgradeDtlsEntry.getValue().equals("Y")) {
						return agentUpgradeDetailsMap;
					}
				}
			}
		}
		if (ftpAgentUpgradeModel != null) {
			String machineName = ftpAgentUpgradeModel.getMachineName();
			String tokenFromDB = getTokenFromDB(machineName);
			agentUpgradeDetailsMap.put("Token From DB", tokenFromDB);
		}
		return agentUpgradeDetailsMap;
	}

	@Override
	public Map<String, Object> getDateTimeAndTokenFromDB(PassiveAgentModel passiveAgentModel) {
		Map<String, Object> responseMap = new HashMap<>();
		Map<String, String> dateTime = getDateTime();
		if (passiveAgentModel != null) {
			String tokenFromDB = getTokenFromDB(passiveAgentModel.getMachineName());
			responseMap.put("Date-Time", dateTime);
			responseMap.put("TokenFromDB", tokenFromDB);
		}
		return responseMap;
	}

	@Override
	public Map<String, String> getDateTime() {
		log.info("Inside PassiveAgentServiceImpl's getDateTime");
		Map<String, String> dateTimeDtlsMap = new HashMap<String, String>();
		Date currentDateTime = new Date();
		DateFormat converter = new SimpleDateFormat("E, dd MMM yyyy HH:mm:ss z");
		converter.setTimeZone(TimeZone.getTimeZone("GMT"));
		try {
			String l_gmt = converter.format(currentDateTime);
			dateTimeDtlsMap.put("GMT_Time", l_gmt);
		} catch (Exception ex) {
			log.info("Error: Inside DateTimeServiceImpl's getDateTime: ", ex);
		}
		return dateTimeDtlsMap;
	}

	@Override
	public Map<String, Object> getFLSHDataAndTokenFromDB(PassiveAgentModel ftpAgentUpgradeModel) {
		Map<String, Object> responseMap = new HashMap<String, Object>();
		if (ftpAgentUpgradeModel != null) {
			String flshDataDtls = getFLSHData(ftpAgentUpgradeModel);
			String tokenFromDB = getTokenFromDB(ftpAgentUpgradeModel.getMachineName());
			responseMap.put("FlshData Details", flshDataDtls);
			responseMap.put("TokenFromDB", tokenFromDB);
		}
		return responseMap;
	}

	@Override
	public String getFLSHData(PassiveAgentModel ftpAgentUpgradeModel) {
		log.info("Inside PassiveAgentServiceImpl's getFLSHData");
		List<Object[]> ftpServiceRequestDtlsList = null;
		String l_processing_status = "";
		long l_request_no = 0;
		long l_instruction_id;
		StringBuffer sb = new StringBuffer();
		if (ftpAgentUpgradeModel != null) {
			String machineName = ftpAgentUpgradeModel.getMachineName();
			if (!machineName.equals(null)) {
				ftpServiceRequestDtlsList = passiveAgentDao.getFLSHData(machineName);
				if (ftpServiceRequestDtlsList.size() > 0) {
					for (Object[] column : ftpServiceRequestDtlsList) {
						l_request_no = Utils.safeLong(column[0]);
						l_processing_status = Utils.safeString(String.valueOf(column[1]));
						l_instruction_id = Utils.safeLong(column[2]);
						sb.append(l_request_no + "~" + l_processing_status + "~" + l_instruction_id);
						sb.append(",");
					}
				}
			}
		}
		passiveAgentDao.updateFtpServiceRequestDtls(l_request_no);
		log.info("Machine_Name:-" + sb.toString());
		return sb.toString();
	}

	@Override
	public String getHealthCheck(String inputData) {
		log.info("Inside PassiveAgentServiceImpl's getHealthCheck: ");
		String result = "";
		List<Object[]> ftpAgentHeartbeatsTotalRecordCountList = null;
		List<Ftp_Agent_Mst> ftpAgentDtlsList = null;
		int l_count = 0;
		String agentData = "";
		String p_recvBuf = null;
		long l_recvDataLen = 0;
		long l_ptruPortNo = 0;
		String passThruPort = "";
		String sourceFolder = "";
		String destFileName = "";
		Status p_status = new Status();
		AgentRequest l_ptrAgentRequestStruct = new AgentRequest();

		try {
//			if (inputData != null) {
//				ftpAgentHeartbeatsTotalRecordCountList = passiveAgentDao
//						.getFtpAgentHeartbeatsTotalRecordCount(ftpAgentUpgradeModel.getMachineName());
//
//				if (ftpAgentHeartbeatsTotalRecordCountList.size() > 0) {
//					l_count = Integer.parseInt(String.valueOf(ftpAgentHeartbeatsTotalRecordCountList.get(0)));
//					ftpAgentDtlsList = passiveAgentDao.getFtpAgentInfo(ftpAgentUpgradeModel.getMachineName());
//					if (l_count >= 0 && ftpAgentDtlsList.size() > 0) {
//
//						for (Ftp_Agent_Mst ftpAgentObj : ftpAgentDtlsList) {
//
//							passThruPort = String.valueOf(ftpAgentObj.getPTRU_AGENT_PORT());
//
//							if (!"".equals(passThruPort) && !"null".equals(passThruPort) && passThruPort != null) {
//								l_ptruPortNo = Integer.parseInt(passThruPort);
//							}
//
//							List<String[]> sourceAndDestinationLst = passiveAgentDao
//									.getSourceAndDestNameFromScheduleMst(ftpAgentObj.getMACHINE_IP(),ftpAgentUpgradeModel.getMachineName());
//
//							for (Object[] str : sourceAndDestinationLst) {
//								sourceFolder = str[0].toString();
//								destFileName = str[1].toString();
//							}
//
//							l_ptrAgentRequestStruct.m_agentIP = ftpAgentObj.getMACHINE_IP();
//							l_ptrAgentRequestStruct.m_portNo = ftpAgentObj.getAGENT_PORT_NO();
//							l_ptrAgentRequestStruct.m_channelEncryption = ftpAgentObj.getCHANNEL_ENCRYPT_FLAG();
//							l_ptrAgentRequestStruct.m_socketTimeOutFlg = "Y";
//							l_ptrAgentRequestStruct.m_passThruFlg = "";
//							l_ptrAgentRequestStruct.m_passThruIP = ftpAgentObj.getPTRU_AGENT_IP();
//							l_ptrAgentRequestStruct.m_ptruPortNo = l_ptruPortNo;
//							l_ptrAgentRequestStruct.m_timeOutValue = 3;
//							l_ptrAgentRequestStruct.m_requestCmd =  ftpAgentUpgradeModel.getMachineName()/*"INFO" +  sourceFolder + "" + destFileName*/;
//
//							agentData = socketConnection.ConnectAgentGeneric(l_ptrAgentRequestStruct, "",
//									l_recvDataLen, p_status);
//
//							log.info("--------------------------------------------------------");
//							log.info(agentData);
//							log.info("--------------------------------------------------------");
//							
//							result = setHeartBeatData(agentData);
//						}
//					}
//				} else {
//					result = "ERROR";
//				}
//			}
		} catch (Exception e) {
			log.info("ERROR: ", e);
		} catch (Throwable e) {
			log.info("ERROR: ", e);
		}

		return result;
	}

	private String setHeartBeatData(String agentData) {

		Ftp_Agent_HeartBeat heartbeatsObj = new Ftp_Agent_HeartBeat();
		try {

//			heartbeatsObj.setAGENT_HEARTBEAT_STATUS("Y");
//			heartbeatsObj.setLAST_ACTIVE_DATE(new Date());
//			heartbeatsObj.setAGENT_PORT_NO(ftpAgentObj.getAGENT_PORT_NO());
//			heartbeatsObj.setAGENT_VERSION(ftpAgentObj.getAGENT_VERSION());
//			heartbeatsObj.setAGENT_SERVER_ID(ftpAgentObj.getAGENT_SERVER_ID());
//			heartbeatsObj.setMACHINE_NAME(ftpAgentObj.getMACHINE_NAME());
//			heartbeatsObj.setMACHINE_OS(ftpAgentObj.getMACHINE_OS());
//			heartbeatsObj.setMACHINE_IP(ftpAgentObj.getMACHINE_IP());
//			heartbeatsObj.setBANK_ID(ftpAgentObj.getBANK_ID());
//			heartbeatsObj.setRamSize(ramSize);
//			heartbeatsObj.setNoCPU(Utils.safeLong(ftpAgentObj.getCPU_COUNT()));
//			heartbeatsObj.setFreeDiscSize(Utils.safeLong(ftpAgentObj.getFREE_DISK_SPACE()));
//			heartbeatsObj.setUpTime();
//			heartbeatsObj.setStartTime(new Date());
//			heartbeatsObj.setSendThread(Utils.safeLong(1));
//			heartbeatsObj.setRenvThread(Utils.safeLong(1));
//			heartbeatsObj.setSplCmdUsedRec(Utils.safeLong(""));
//			heartbeatsObj.setCmdThreed(Utils.safeLong());
//			heartbeatsObj.setSendUsedRec(Utils.safeLong(""));
//			heartbeatsObj.setRecivedUsedRec(Utils.safeLong(""));
//			heartbeatsObj.setSplCmdThreed(Utils.safeLong(""));
//			heartbeatsObj.setLoadAvg1(Utils.safeLong(ftpAgentObj));
//			heartbeatsObj.setLoadAvg2(Utils.safeLong(""));
//			heartbeatsObj.setLoadAvg3(Utils.safeLong(""));
//			heartbeatsObj.setFreeRam(Utils.safeLong(""));

			//passiveAgentDao.saveFtpAgentHeartbeatsDtls(heartbeatsObj);
			return "SUCCESS";
		} catch (Exception e) {
			log.info("ERROR: ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.info("ERROR: ", e);
			return "ERROR";
		}
	}

	@Override
	public Map<String, Object> getRequestId(PassiveAgentModel passiveAgentModel) {
		log.info("Inside PassiveAgentServiceImpl's getRequestId");
		Map<String, Object> response = new HashMap<>();
		Map<String, Object> requestIdDtlsMap = new HashMap<String, Object>();
		long instructionId = 0;
		if (passiveAgentModel != null) {
			if (passiveAgentModel.getInstructionId() != null
					&& !passiveAgentModel.getInstructionId().equalsIgnoreCase("null")) {
				instructionId = Long.parseLong(passiveAgentModel.getInstructionId());
			}
			requestIdDtlsMap = getRequestIdDtls(instructionId);
			String tokenFromDB = getTokenFromDB(passiveAgentModel.getMachineName());
			response.put("RequestID Details", requestIdDtlsMap);
			response.put("Token from DB", tokenFromDB);
		}
		return response;
	}

	public Map<String, Object> getRequestIdDtls(long instructionId) {
		log.info("Inside PassiveAgentServiceImpl's getRequestIdDtls: InstructionId=" + instructionId);
		Map<String, Object> requestIdDtlsMap = new HashMap<>();
		RequestData_RequestId l_data = new RequestData_RequestId();
		l_data.m_preScriptResponse = "Not Applicable";
		l_data.m_preScript = "";
		l_data.m_postScript = "";
		boolean fetchData = false;
		String l_ipAddress = "";
		long l_instrID = 0;
		// Status m_status = new Status();
		String m_msg = "";

		m_status = readDataFromScheduleInstrMst(instructionId, l_data);
		if (m_status.GetCode() != Constants.SUCCESS) {
			m_msg = String.format("  INSTRID[%d] : Error in read data from Schedule Instr Table", l_instrID);
			log.error(m_msg);
			m_status.SetStatus(Constants.GALLOP_ERROR, "Error in read data from schedule instr table");
		}

		Ftp_Agent_Mst ftpAgentObj = new Ftp_Agent_Mst();
		ftpAgentObj.setMACHINE_NAME(l_data.m_sourceMachineName);
		fetchData = getAgentInfo(ftpAgentObj);
		if (fetchData) {
			l_ipAddress = ftpAgentObj.getMACHINE_IP();
			l_data.m_sourceIPAddress = l_ipAddress;
		}

		ftpAgentObj = new Ftp_Agent_Mst();
		ftpAgentObj.setMACHINE_NAME(l_data.m_destMachineName);
		fetchData = getAgentInfo(ftpAgentObj);
		if (fetchData) {
			l_ipAddress = ftpAgentObj.getMACHINE_IP();
			l_data.m_destIPAddress = l_ipAddress;
		}

		sequence.loadAllSequence();
		l_data.m_requestID = sequence.getSequence("REQUEST_NO");
		if (m_status.GetCode() != Constants.SUCCESS) {
			m_msg = String.format("  INSTRID[%d] : Error fail to get requestID", l_data.m_instrID);
			log.error(m_msg);
			m_status.SetStatus(Constants.GALLOP_ERROR, "Error Fail to get requestID");
		}

		m_status = placeRequestForTracking(l_data);
		if (m_status.GetCode() != Constants.SUCCESS) {
			m_msg = String.format("  INSTRID[%d] : fail to insert in FTP_SERVICE_REQUEST table", l_data.m_instrID);
			log.error(m_msg);
			m_status.SetStatus(Constants.GALLOP_ERROR, "Fail to Insert in FTP_SERVICE_REQUEST table");
		}
		m_status = updateNextExecutionDate(l_data.m_nextExeDate, l_data.m_nextExeTime, l_data.m_frequencyType.charAt(0),
				l_data.m_frequencyValue, l_data.m_instrID, l_data.m_startExecutionTime, l_data.m_endExecutionTime);
		if (m_status.GetCode() != Constants.SUCCESS) {
			m_msg = String.format("INSTRID[%d] : fail to update next execution date in FTP_SCHEDULE_INSTR_MST table",
					l_data.m_instrID);
			log.error(m_msg);
			m_status.SetStatus(Constants.GALLOP_ERROR, "Fail to Update in FTP_SCHEDULE_INSTR_MST table");
		}
		requestIdDtlsMap.put("RequestId", l_data.m_requestID);
		return requestIdDtlsMap;
	}

	public boolean getAgentInfo(Ftp_Agent_Mst ftpAgentObj) {
		log.info("Inside PassiveAgentServiceImpl's getAgentInfo: ");
		boolean result = false;
		String machineName = "";
		if (ftpAgentObj != null) {
			machineName = ftpAgentObj.getMACHINE_NAME();
		}
		List<Ftp_Agent_Mst> ftpAgentInfoList = passiveAgentDao.getFtpAgentInfo(machineName);
		try {
			if (!ftpAgentInfoList.isEmpty()) {
				for (Ftp_Agent_Mst agentObj : ftpAgentInfoList) {
					ftpAgentObj.setACTIVE_FLAG(agentObj.getACTIVE_FLAG());
					ftpAgentObj.setAGENT_PORT_NO(agentObj.getAGENT_PORT_NO());
					ftpAgentObj.setNETWORK_TYPE(agentObj.getNETWORK_TYPE());
					ftpAgentObj.setCHANNEL_ENCRYPT_FLAG(agentObj.getCHANNEL_ENCRYPT_FLAG());
					ftpAgentObj.setSFTP_USER_ID(agentObj.getSFTP_USER_ID());
					ftpAgentObj.setSFTP_PASSWORD(agentObj.getSFTP_PASSWORD());
					ftpAgentObj.setPTRU_AGENT_FLAG(agentObj.getPTRU_AGENT_FLAG());
					ftpAgentObj.setPTRU_AGENT_IP(agentObj.getPTRU_AGENT_IP());
					ftpAgentObj.setPTRU_AGENT_PORT(agentObj.getPTRU_AGENT_PORT());
					ftpAgentObj.setAGENT_VERSION(agentObj.getAGENT_VERSION());
					ftpAgentObj.setAGENT_ID(agentObj.getAGENT_ID());
					ftpAgentObj.setMACHINE_NAME(agentObj.getMACHINE_NAME());
					ftpAgentObj.setMACHINE_OS(agentObj.getMACHINE_OS());
					ftpAgentObj.setFQDN_FLAG(Utils.safeString(String.valueOf(agentObj.getFQDN_FLAG())));
					ftpAgentObj
							.setMACHINE_IP_DR_FLAG(Utils.safeString(String.valueOf(agentObj.getMACHINE_IP_DR_FLAG())));

					if ("Y".equals(ftpAgentObj.getFQDN_FLAG())) {
						ftpAgentObj.setFQDN_NAME(Utils.safeString(String.valueOf(agentObj.getFQDN_NAME())));
						InetAddress address = InetAddress.getByName(ftpAgentObj.getFQDN_NAME());
						ftpAgentObj.setMACHINE_IP(address.getHostAddress());
					} else if ("Y".equals(ftpAgentObj.getMACHINE_IP_DR_FLAG())) {
						ftpAgentObj.setMACHINE_IP_DR(Utils.safeString(String.valueOf(agentObj.getMACHINE_IP_DR())));
						ftpAgentObj.setMACHINE_IP(ftpAgentObj.getMACHINE_IP_DR());
					} else {
						ftpAgentObj.setMACHINE_IP(Utils.safeString(String.valueOf(agentObj.getMACHINE_IP())));
					}
					result = true;
				}
			}
		} catch (Exception ex) {
			log.error("Inside PassiveAgentServiceImpl's getAgentInfo : Exception ", ex);
		}
		return result;
	}

	public Status readDataFromScheduleInstrMst(long p_instrID, RequestData_RequestId p_data) {
		log.info("Inside PassiveAgentServiceImpl's readDataFromScheduleInstrMst");
		// Status m_status = new Status();
		String m_msg = "";
		List<Object[]> scheduledInstrMstDtlsList = passiveAgentDao.getScheduledInstrMstDtls(p_instrID);

		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd HH:mm:ss");
		String endDate = "21991231 00:00:01";
		String tempDate = "";
		m_status.SetStatus(Constants.GALLOP_ERROR, "");
		try {
			for (Object[] column : scheduledInstrMstDtlsList) {
				// 1. fetch data from database
				// INSTRUCTION_ID
				p_data.m_instrID = Utils.safeLong(column[0]);

				// SOURCE_MACHINE_IP
				p_data.m_sourceIPAddress = Utils.safeString(String.valueOf(column[1]));

				// SOURCE_FOLDER
				p_data.m_sourceFolder = Utils.safeString(String.valueOf(column[2]));

				// DEST_MACHINE_IP
				p_data.m_destIPAddress = Utils.safeString(String.valueOf(column[3]));

				// DEST_FOLDER
				p_data.m_destFolder = Utils.safeString(String.valueOf(column[4]));

				// TRANSFER_OPTION
				p_data.m_transferOption = Utils.safeString(String.valueOf(column[5]));

				// START_DATE
				p_data.m_startDate = (Date) column[6];

				// START_TIME
				p_data.m_startTime = Utils.safeString(String.valueOf(column[7]));

				// SPECIFIC_END_DATE
				p_data.m_specificEndDate = Utils.safeString(String.valueOf(column[8]));

				// END_DATE
				p_data.m_endDate = (Date) column[9];

				// if date is NULL, set date as 31-dec-2199
				if (p_data.m_endDate.compareTo(Constants.NULL_DATE) == 0) {
					p_data.m_endDate = sdf.parse(endDate);
				}

				// FREQUENCY_TYPE
				p_data.m_frequencyType = Utils.safeString(String.valueOf(column[10]));

				// FREQUENCY_VALUE
				p_data.m_frequencyValue = Integer.parseInt(String.valueOf(column[11]));

				// TIMEOUT_PERIOD
				p_data.m_timeoutPeriod = Integer.parseInt(String.valueOf(column[12]));

				// FILE_OPTION
				p_data.m_fileOption = Utils.safeString(String.valueOf(column[13]));

				// FILE_OPTION_VALUE
				p_data.m_fileOptionValue = Utils.safeString(String.valueOf(column[14]));

				// TRANSFER_ON_HOLIDAY
				p_data.m_transferOnHoliday = Utils.safeString(String.valueOf(column[15]));

				// INITIAL_RESOURCE_CHECK
				p_data.m_initialResourceCheck = Utils.safeString(String.valueOf(column[16]));

				// MIN_DEST_DISK_SPACE
				p_data.m_minDestDiskSpace = Integer.parseInt(String.valueOf(column[17]));

				// MIN_NETWORK_BANDWIDTH
				p_data.m_minNetworkBandwidth = Integer.parseInt(String.valueOf(column[18]));

				// TRANSFER_MODE
				p_data.m_transferType = Utils.safeString(String.valueOf(column[19]));

				// ENCRYPT_DATA
				p_data.m_encryptFile = Utils.safeString(String.valueOf(column[20]));

				// NO_OF_CHUNKS
				// i++;
				p_data.m_totalChunksRequired = Integer.parseInt(String.valueOf(column[21]));

				// CHUNK_SIZE
				p_data.m_chunkSize = Integer.parseInt(String.valueOf(column[22]));

				// MAX_THREADS
				p_data.m_maxThreads = Integer.parseInt(String.valueOf(column[23]));

				// CHUNK_RETRY_COUNT
				p_data.m_chunkRetryCount = Integer.parseInt(String.valueOf(column[24]));

				// FILE_RETRY_COUNT
				p_data.m_fileRetryCount = Integer.parseInt(String.valueOf(column[25]));

				// GENERATE_ALERT
				p_data.m_generateAlert = Utils.safeString(String.valueOf(column[26]));

				// RESOURCE_CHK_FAIL_ALERT
				p_data.m_resourceChkFailAlert = Utils.safeString(String.valueOf(column[27]));

				// RESOURCE_FAIL_ALERT_TO
				p_data.m_resourceFailAlertTo = Utils.safeString(String.valueOf(column[28]));

				// FILE_TRANSFER_FAIL_ALERT
				p_data.m_fileTransferFailAlert = Utils.safeString(String.valueOf(column[29]));

				// FILE_TRF_FAIL_ALERT_TO
				p_data.m_fileTrfFailAlertTo = Utils.safeString(String.valueOf(column[30]));

				// TRANSFER_TIMEOUT_ALERT
				p_data.m_transferTimeoutAlert = Utils.safeString(String.valueOf(column[31]));

				// FILE_TRANSFER_SUCCESS_ALERT
				// i++;
				p_data.m_fileTransferSuccessAlert = Utils.safeString(String.valueOf(column[32]));

				// FILE_TRF_SUCCESS_ALERT_TO
				p_data.m_fileTrfSuccessAlertTo = Utils.safeString(String.valueOf(column[33]));

				// EMPTY_FILE_TRF_FLAG
				p_data.m_emptyFileTrfFlag = Utils.safeString(String.valueOf(column[34]));

				// NEXT_EXECUTION_DATE

				tempDate = sdf.format(column[35]);

				p_data.m_nextExeDate = tempDate.split(" ")[0].trim();
				p_data.m_nextExeTime = tempDate.split(" ")[1].trim();

				// WORK_IN_PROCESS
				p_data.m_workInProcess = Utils.safeString(String.valueOf(column[36]));

				// DEST_FILE_NAME
				p_data.m_destFileName = Utils.safeString(String.valueOf(column[37]));

				// LAST_REQUEST_NO
				// p_data.m_lastRequestNo = Long.parseLong(String.valueOf(column[38]));

				p_data.m_lastRequestNo = 0;

				// SOURCE_MACHINE_NAME
				p_data.m_sourceMachineName = Utils.safeString(String.valueOf(column[39]));

				// DEST_MACHINE_NAME
				p_data.m_destMachineName = Utils.safeString(String.valueOf(column[40]));

				// SOURCE_FILE_NAME
				// i++;
				p_data.m_sourceFileName = Utils.safeString(String.valueOf(column[41]));

				// MOVE_SOURCE_FILE_FLAG
				p_data.m_delFileOnSuccess = Utils.safeString(String.valueOf(column[42]));

				// SYSDATE

				tempDate = sdf.format(new Date());
				p_data.m_currSystemDate = tempDate.split(" ")[0];
				p_data.m_currSystemTime = tempDate.split(" ")[1];

				// WORK_IN_PROCESS

				// MAKER_CD
				p_data.m_makerCD = Utils.safeString(String.valueOf(column[43]));

				// INCLUDE_SUB_DIRECTORIES
				p_data.m_includeSubDirectories = Utils.safeString(String.valueOf(column[44]));

				if ("Y".equals(p_data.m_includeSubDirectories)) {
					p_data.m_sourceFileName = ".";
					p_data.m_destFileName = ".";
				}

				p_data.m_reqRetriedCnt = Utils.safeLong(column[45]);
				// FILE_OVERWRITE_FLAG
				p_data.m_fileOverWriteFlag = Utils.safeString(String.valueOf(column[46]));

				// TRANSFER_TIMEOUT_ALERT_TO
				p_data.m_transferTimeoutAlertTo = Utils.safeString(String.valueOf(column[47]));

				// FTP_DEST_CAN_ID
				p_data.m_ftpDestCanID = Utils.safeLong(column[48]);

				// FILE_RETRY_FAIL_ALERT
				p_data.m_fileRetryFailAlert = Utils.safeString(String.valueOf(column[49]));

				// FILE_RETRY_FAIL_ALERT_TO
				p_data.m_fileRetryFailAlertTo = Utils.safeString(String.valueOf(column[50]));

				// Pre-Script
				p_data.m_preScript = Utils.safeString(String.valueOf(column[51]));

				// Post-Script
				p_data.m_postScript = Utils.safeString(String.valueOf(column[52]));

				// Pre-Script-Status
				p_data.m_preScriptExecutionStatus = Utils.safeString(String.valueOf(column[53]));

				// BANK_ID
				p_data.m_bankID = Utils.safeString(String.valueOf(column[54]));

				// PRE_SCRIPT_FLAG
				p_data.m_preScriptFlg = Utils.safeString(String.valueOf(column[55]));

				// POST_SCRIPT_FLAG
				p_data.m_postScriptFlg = Utils.safeString(String.valueOf(column[56]));

				// PRE_SCRIPT_TIMEOUT
				p_data.m_preScriptTimeOut = Utils.safeLong(column[57]);

				// PRTCL_TIMEOUT
				p_data.m_cmdTimeOut = Utils.safeLong(column[58]);

				// ENC_AT_REST_PUBLIC_KEY
				p_data.m_encRestPublickey = Utils.safeString(String.valueOf(column[59]));

				// ENC_AT_REST_PRIVATE_KEY
				p_data.m_encRestPrivatekey = Utils.safeString(String.valueOf(column[60]));

				// ENC_AT_REST_PASSPHRASE
				p_data.m_encRestPassphrase = Utils.safeString(String.valueOf(column[61]));

				// ENC_AT_REST_TYPE
				p_data.m_encType = Utils.safeString(String.valueOf(column[62]));

				// PRESCRIPT_CHECKSUM
				p_data.m_prescriptChecksum = Utils.safeString(String.valueOf(column[63]));

				// POSTSCRIPT_CHECKSUM
				p_data.m_postscriptChecksum = Utils.safeString(String.valueOf(column[64]));

				// DECRYPT_AT_REST_FLAG
				p_data.m_decryptatRestflag = Utils.safeString(String.valueOf(column[65]));

				// ENCRYPT_AT_REST_FLAG
				p_data.m_encryptatRestflag = Utils.safeString(String.valueOf(column[66]));

				// START_EXECUTION_TIME
				p_data.m_startExecutionTime = Utils.safeString(String.valueOf(column[67]));

				// END_EXECUTION_TIME
				p_data.m_endExecutionTime = Utils.safeString(String.valueOf(column[68]));

				// INCREMENTAL_FLAG
				p_data.m_incrementalFlag = Utils.safeString(String.valueOf(column[69]));

				m_status.SetStatus(Constants.SUCCESS, m_msg);
			}
		} catch (Exception ex) {
			m_msg = String.format("Exception while Selecting Entries at table FTP_SCHEDULED_INSTR_MST.  ErrMsg= %s",
					ex.getMessage());
			log.error(m_msg);
			m_status.SetStatus(Constants.ERROR_OPENING_TABLE, m_msg);
		}
		return m_status;
	}

	public synchronized Status placeRequestForTracking(RequestData_RequestId p_data) {
		log.info(" inside PassiveAgentServiceImpl's PlaceRequestForTracking");
		String m_msg = "";

		int i = 0;
		String l_managerID = "";
		Ftp_Service_Request serviceRequest = new Ftp_Service_Request();
		serviceRequest.setINSTRUCTION_ID(p_data.m_instrID);// INSTRUCTION_ID
		i++;
		serviceRequest.setSOURCE_MACHINE_IP(Utils.safeString(p_data.m_sourceIPAddress));// SOURCE_MACHINE_IP
		i++;
		serviceRequest.setSOURCE_MACHINE_NAME(Utils.safeString(p_data.m_sourceMachineName));// SOURCE_MACHINE_NAME
		i++;
		serviceRequest.setSOURCE_FOLDER(Utils.safeString(p_data.m_sourceFolder));// SOURCE_FOLDER
		i++;
		serviceRequest.setDEST_MACHINE_IP(Utils.safeString(p_data.m_destIPAddress));// DEST_MACHINE_IP
		i++;
		serviceRequest.setDEST_MACHINE_NAME(Utils.safeString(p_data.m_destMachineName));// DEST_MACHINE_NAME
		i++;
		serviceRequest.setDEST_FOLDER(Utils.safeString(p_data.m_destFolder));// DEST_FOLDER
		i++;
		serviceRequest.setTRANSFER_OPTION(Utils.safeString(p_data.m_transferOption));// TRANSFER_OPTION
		i++;
		serviceRequest.setSTART_DATE(p_data.m_startDate);// START_DATE
		i++;
		serviceRequest.setSTART_TIME(Utils.safeString(p_data.m_startTime));// START_TIME,
		i++;
		serviceRequest.setFREQUENCY_TYPE(Utils.safeString(p_data.m_frequencyType));// FREQUENCY_TYPE
		i++;
		serviceRequest.setFREQUENCY_VALUE(p_data.m_frequencyValue);// FREQUENCY_VALUE
		i++;
		serviceRequest.setFILE_OPTION(Utils.safeString(p_data.m_fileOption));// FILE_OPTION
		i++;
		serviceRequest.setFILE_OPTION_VALUE(Utils.safeString(p_data.m_fileOptionValue));// FILE_OPTION_VALUE
		i++;
		if (p_data.m_destFileName.compareTo(".") == 0) {
			p_data.m_destFileName = "*.*";
			log.info("p_data.m_destFileName :" + p_data.m_destFileName);
			p_data.m_sourceFileName = "*.*";
			log.info("p_data.m_sourceFileName :" + p_data.m_sourceFileName);
		}
		serviceRequest.setSOURCE_FILE_NAME(Utils.safeString(p_data.m_sourceFileName));// SRC_FILE_NAME
		i++;
		serviceRequest.setDEST_FILE_NAME(Utils.safeString(p_data.m_destFileName));// DEST_FILE_NAME
		i++;
		serviceRequest.setTRANSFER_ON_HOLIDAY(Utils.safeString(p_data.m_transferOnHoliday));// TRANSFER_ON_HOLIDAY
		i++;
		serviceRequest.setMIN_DEST_DISK_SPACE(p_data.m_minDestDiskSpace);// MIN_DEST_DISK_SPACE
		i++;
		serviceRequest.setMIN_NETWORK_BANDWIDTH(p_data.m_minNetworkBandwidth);// MIN_NETWORK_BANDWIDTH
		i++;
		serviceRequest.setTRANSFER_MODE(Utils.safeString(p_data.m_transferType));// TRANSFER_MODE
		i++;
		serviceRequest.setENCRYPT_DATA(Utils.safeString(p_data.m_encryptFile));// ENCRYPT_DATA
		i++;
		serviceRequest.setNO_OF_CHUNKS(p_data.m_totalChunksRequired);// NO_OF_CHUNKS
		i++;
		serviceRequest.setCHUNK_SIZE(p_data.m_chunkSize);// CHUNK_SIZE
		i++;
		serviceRequest.setMAX_THREADS(p_data.m_maxThreads); // MAX_THREADS
		i++;
		serviceRequest.setCHUNK_RETRY_COUNT(p_data.m_chunkRetryCount);// CHUNK_RETRY_COUNT
		i++;
		serviceRequest.setFILE_RETRY_COUNT(p_data.m_fileRetryCount);// FILE_RETRY_COUNT
		i++;
		serviceRequest.setGENERATE_ALERT(Utils.safeString(p_data.m_generateAlert));// GENERATE_ALERT
		i++;
		serviceRequest.setRESOURCE_CHK_FAIL_ALERT(Utils.safeString(p_data.m_resourceChkFailAlert));// RESOURCE_CHK_FAIL_ALERT
		i++;
		serviceRequest.setRESOURCE_FAIL_ALERT_TO(Utils.safeString(p_data.m_resourceFailAlertTo));// RESOURCE_FAIL_ALERT_TO
		i++;
		serviceRequest.setFILE_TRANSFER_FAIL_ALERT(Utils.safeString(p_data.m_fileTransferFailAlert));// FILE_TRANSFER_FAIL_ALERT
		i++;
		serviceRequest.setFILE_TRF_FAIL_ALERT_TO(p_data.m_fileTrfFailAlertTo); // FILE_TRF_FAIL_ALERT_TO
		i++;
		serviceRequest.setTRANSFER_TIMEOUT_ALERT(p_data.m_transferTimeoutAlert);// TRANSFER_TIMEOUT_ALERT,
		i++;
		serviceRequest.setFILE_TRANSFER_SUCCESS_ALERT(p_data.m_fileTransferSuccessAlert);// FILE_TRANSFER_SUCCESS_ALERT,
		i++;
		serviceRequest.setFILE_TRF_SUCCESS_ALERT_TO(p_data.m_fileTrfSuccessAlertTo);// FILE_TRF_SUCCESS_ALERT_TO,
		i++;
		serviceRequest.setEMPTY_FILE_TRF_FLAG(p_data.m_emptyFileTrfFlag);// EMPTY_FILE_TRF_FLAG,
		i++;
		String l_status = "P";
		if ("A".equals(p_data.m_status)) {
			l_status = "A";
		}
		serviceRequest.setPROCESSING_STATUS(l_status); // PROCESSING_STATUS,
		i++;
		serviceRequest.setREQUEST_NO(p_data.m_requestID);// REQUEST_NO
		i++;
		serviceRequest.setLAST_UPDATE_TIME(new Timestamp(new Date().getTime()));// LAST_UPDATE_TIME
		i++;
		serviceRequest.setUSER_ID(p_data.m_makerCD);// USER_ID
		i++;
		serviceRequest.setINCLUDE_SUB_DIRECTORIES(p_data.m_includeSubDirectories);// INCLUDE_SUB_DIRECTORIES,
		i++;
		serviceRequest.setFILE_SIZE(p_data.m_fileSize);// FILE_SIZE
		i++;
		serviceRequest.setTRANSFER_TIMEOUT_ALERT_TO(p_data.m_transferTimeoutAlertTo);// TRANSFER_TIMEOUT_ALERT_TO,
		i++;
		serviceRequest.setREQUEST_EXECUTION_TIME(new Timestamp(new Date().getTime()));// REQUEST_EXECUTION_TIME
		i++;
		serviceRequest.setFTP_DEST_CAN_ID(p_data.m_ftpDestCanID); // FTP_DEST_CAN_ID
		i++;
		serviceRequest.setFILE_RETRY_FAIL_ALERT(p_data.m_fileRetryFailAlert);// FILE_RETRY_FAIL_ALERT
		i++;
		serviceRequest.setFILE_RETRY_FAIL_ALERT_TO(p_data.m_fileRetryFailAlertTo);// FILE_RETRY_FAIL_ALERT_TO
		i++;
		serviceRequest.setRETRY_OPTION(p_data.m_retryOption);// RETRY_OPTION
		i++;
		serviceRequest.setFILE_OVERWRITE_FLAG(p_data.m_fileOverWriteFlag);// FILE_OVERWRITE_FLAG,
		i++;
		serviceRequest.setMOVE_SOURCE_FILE_FLAG(p_data.m_delFileOnSuccess);// MOVE_SOURCE_FILE_FLAG
		i++;
		serviceRequest.setPOST_SCRIPT(p_data.m_postScript); // POST_SCRIPT
		i++;
		serviceRequest.setPRE_SCRIPT(p_data.m_preScript);// PRE_SCRIPT
		i++;
		serviceRequest.setPRE_SCRIPT_EXECUTION_STATUS(p_data.m_preScriptExecutionStatus);// PRE_SCRIPT_EXECUTION_STATUS
		i++;
		serviceRequest.setPRE_SCRIPT_RESPONSE(p_data.m_preScriptResponse);// PRE_SCRIPT_RESPONSE
		i++;
		serviceRequest.setBANK_ID(p_data.m_bankID);// BANK_ID
		i++;
		serviceRequest.setMANAGER_ID(l_managerID);// MANAGER_ID
		i++;
		serviceRequest.setPRTCL_TIMEOUT(p_data.m_cmdTimeOut);// PRTCL_TIMEOUT
		i++;
		serviceRequest.setENC_AT_REST_PUBLIC_KEY(p_data.m_encRestPublickey);// ENC_AT_REST_PUBLIC_KEY
		i++;
		serviceRequest.setENC_AT_REST_PRIVATE_KEY(p_data.m_encRestPrivatekey);// ENC_AT_REST_PRIVATE_KEY
		i++;
		serviceRequest.setENC_AT_REST_PASSPHRASE(p_data.m_encRestPassphrase);// ENC_AT_REST_PASSPHRASE
		i++;
		serviceRequest.setENC_AT_REST_TYPE(p_data.m_encType);// ENC_AT_REST_TYPE
		i++;
		serviceRequest.setPRESCRIPT_CHECKSUM(p_data.m_prescriptChecksum);// PRESCRIPT_CHECKSUM
		i++;
		serviceRequest.setPOSTSCRIPT_CHECKSUM(p_data.m_postscriptChecksum);// POSTSCRIPT_CHECKSUM
		i++;
		serviceRequest.setDECRYPT_AT_REST_FLAG(p_data.m_decryptatRestflag); // DECRYPT_AT_REST_FLAG
		i++;
		serviceRequest.setENCRYPT_AT_REST_FLAG(p_data.m_encryptatRestflag);// ENCRYPT_AT_REST_FLAG
		i++;
		serviceRequest.setINCREMENTAL_FLAG(p_data.m_incrementalFlag); // INCREMENTAL_FLAG
		i++;

		passiveAgentDao.saveFtpServiceRequest(serviceRequest);
		m_msg = String.format("TID[%d] PlaceReqForTrack::instrID=%d , sourceIP=%s , destIP=%s, reqID=%d", 0,
				p_data.m_instrID, p_data.m_sourceIPAddress, p_data.m_destIPAddress, p_data.m_requestID);
		m_status.SetStatus(Constants.SUCCESS, m_msg);
		return m_status;
	}

	public Status updateNextExecutionDate(String p_inDate, String p_inTime, char p_frequencyType, long p_frequencyValue,
			long p_instrId, String p_startExeTime, String p_endExeTime) {
		String m_msg = "";
		Date outDate = null;
		Date currDate = new Date();
		int l_frequency = 0;
		m_status.SetStatus(Constants.GALLOP_ERROR, "");
		try {
			if (p_frequencyValue == 0) {
				p_frequencyValue = 1;
			}

			String tempDate = p_inDate + " " + p_inTime;
			outDate = Utils.stringToDate(tempDate, "yyyyMMdd HH:mm:ss");
			String formatCurrDate = Utils.convertDateFormat(currDate, "yyyyMMdd HH:mm:ss");
			currDate = Utils.stringToDate(formatCurrDate, "yyyyMMdd HH:mm:ss");

			if (currDate.compareTo(outDate) > 0) {
				outDate = currDate;
			}
			if (p_frequencyType == 'W') {
				// Add week as per lot m_frequencyValue
				// check out date is working or not
				// if out date is on Holiday then again Add week as per lot m_frequencyValue in
				// out date
				l_frequency = (int) p_frequencyValue * 7;

				outDate = Utils.AddDay(outDate, l_frequency);
			} else if (p_frequencyType == 'D') {
				// Add Days as per lot m_frequencyValue
				// check out date is working or not
				// if out date is on Holiday then again Add Days as per lot m_frequencyValue in
				// out date
				l_frequency = 1;

				outDate = Utils.AddDay(outDate, l_frequency);
			} else if (p_frequencyType == 'M') {
				// Add Month as per lot m_frequencyValue
				// check out date is working or not
				// if out date is on Holiday then again Add Month as per lot m_frequencyValue in
				// out date
				l_frequency = (int) p_frequencyValue * 1;

				outDate = Utils.AddMonths(outDate, l_frequency);
			} else if (p_frequencyType == 'S') {
				l_frequency = (int) p_frequencyValue * 1;

				outDate = Utils.AddMinutes(outDate, l_frequency);

				tempDate = Utils.convertDateFormat(outDate, "yyyyMMdd HH:mm:ss");

				p_inDate = tempDate.split(" ")[0];

				p_inTime = tempDate.split(" ")[1];

				if (!"".equals(p_startExeTime) && !"".equals(p_endExeTime)) {
					if (p_inTime.compareTo(p_startExeTime) < 0) {
						p_inTime = p_startExeTime;
					} else if (p_inTime.compareTo(p_endExeTime) > 0) {
						p_inTime = p_startExeTime;

						if (p_inTime.length() == 5) {
							p_inTime = p_inTime + ":00";
						}

						tempDate = p_inDate + " " + p_inTime;

						outDate = Utils.stringToDate(tempDate, "yyyyMMdd HH:mm:ss");

						outDate = Utils.AddDay(outDate, 1);
					}
				}
			} else if (p_frequencyType == 'Y') {
				// Add Years as per lot m_frequencyValue
				// check out date is working or not
				// if out date is on Holiday then again Add Year as per lot m_frequencyValue in
				// out date
				l_frequency = (int) p_frequencyValue * 1;

				outDate = Utils.AddYears(outDate, l_frequency);
			} else {
				// Genarate Alert/Error log Schedule not found
				m_msg = String.format("TID[%d] : Unknown schedule type = %s", 0, p_frequencyType);
				log.error(m_msg);
			}

			boolean updateStatus = passiveAgentDao.updateFtpScheduledInstrMstDtls(outDate, p_instrId);
			if (updateStatus) {
				m_msg = String.format("TID[%d] UpdateNextExeDate::insrtID=%d", 0, p_instrId);
				log.info(m_msg);
				m_status.SetStatus(Constants.SUCCESS, m_msg);
			} else {
				m_msg = String.format("Failed to Update Ftp_Scheduled_Instr_Mst");
				m_status.SetStatus(Constants.ERROR_COMMITING_TABLE, m_msg);
			}
		} catch (Exception e) {
			log.error("Exception ", e);
		} catch (Throwable e) {
			log.error("Throwable ", e);
		}
		return m_status;
	}

	@Override
	public String getTokenFromDB(String machineName) {
		log.info("Inside PassiveAgentServiceImpl's getTokenFromDB: MachineName=" + machineName);
		String tokenFromDB = null;
		if (!machineName.equals(null)) {
			tokenFromDB = passiveAgentDao.getTokenFromDB(machineName);
		}
		return tokenFromDB;
	}

	@Override
	public Map<String, Object> getScheduleDetails(PassiveAgentModel ftpAgentUpgradeModel) {
		log.info("Inside PassiveAgentServiceImpl's getScheduleDetails: " + ftpAgentUpgradeModel.toString());
		Map<String, Object> ftpScheduledInstrMstMap = new HashMap<>();
		Map<String, Object> scheduledInstrMstMap = new HashMap<>();
		String l_binPath = "";
		String l_os = "";
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd HH:mm:ss");
		String endDate = "21991231 00:00:01";
		String tempDate = "";
		String l_publicKey_src = "";
		String l_publicKey_dest = "";
		String l_srcMachineName = "";
		String l_destMachineName = "";
		String l_FQDN_FLAG = "";
		String l_MACHINE_IP_DR_FLAG = "";
		String l_MACHINE_IP = "";
		String l_FQDN_NAME = "";
		String l_MACHINE_IP_DR = "";
		String l_DMZ_IP = "";
		String l_DMZ_INTERNAL_IP = "";
		long l_Instruction_id = 0;
		String l_srcTmpFolder = "";
		String l_destTmpFolder = "";
		String l_srcFolder = "";
		String l_destFolder = "";
		String l_incFlag = "";
		String l_fileName = "";
		final Date nullDate = Utils.stringToDate("19010101", "yyyyMMdd");
		if (ftpAgentUpgradeModel != null) {
			List<Object[]> ftpScheduledInstrDtlsList = passiveAgentDao
					.getFtpScheduledInstrDtlsList(ftpAgentUpgradeModel.getMachineName());
			try {
				if (ftpScheduledInstrDtlsList.size() > 0) {
					for (Object[] column : ftpScheduledInstrDtlsList) {
						// 1. fetch data from database
						// INSTRUCTION_ID
						l_Instruction_id = Utils.safeLong(column[0]);
						ftpScheduledInstrMstMap.put("INSTRUCTION_ID", l_Instruction_id);

						// SOURCE_MACHINE_IP
						ftpScheduledInstrMstMap.put("SOURCE_MACHINE_IP", Utils.safeString(String.valueOf(column[1])));

						// SOURCE_FOLDER String l_srcagentPrivatekey
						l_srcFolder = Utils.safeString(String.valueOf(column[2]));
						ftpScheduledInstrMstMap.put("SOURCE_FOLDER", l_srcFolder);

						// DEST_MACHINE_IP
						ftpScheduledInstrMstMap.put("DEST_MACHINE_IP", Utils.safeString(String.valueOf(column[3])));

						// DEST_FOLDER
						l_destFolder = Utils.safeString(String.valueOf(column[4]));
						ftpScheduledInstrMstMap.put("DEST_FOLDER", l_destFolder);

						// START_DATE
						ftpScheduledInstrMstMap.put("START_DATE", Utils.safeString(String.valueOf(column[5])));

						// START_TIME
						ftpScheduledInstrMstMap.put("START_TIME", Utils.safeString(String.valueOf(column[6])));

						// END_DATE
						// if date is NULL, set date as 31-dec-2199
						if (nullDate.compareTo((Date) column[7]) == 0) {
							ftpScheduledInstrMstMap.put("END_DATE", sdf.parse(endDate));
						} else {
							ftpScheduledInstrMstMap.put("END_DATE", Utils.safeString(String.valueOf(column[7])));
						}

						// FREQUENCY_TYPE
						ftpScheduledInstrMstMap.put("FREQUENCY_TYPE", Utils.safeString(String.valueOf(column[8])));

						// FREQUENCY_VALUE
						ftpScheduledInstrMstMap.put("FREQUENCY_VALUE", Integer.parseInt(String.valueOf(column[9])));// int

						// FILE_OPTION_VALUE
						l_fileName = Utils.safeString(String.valueOf(column[10]));
						ftpScheduledInstrMstMap.put("FILE_OPTION_VALUE", l_fileName);

						// ENCRYPT_DATA
						ftpScheduledInstrMstMap.put("ENCRYPT_DATA", Utils.safeString(String.valueOf(column[11])));

						// NO_OF_CHUNKS
						ftpScheduledInstrMstMap.put("NO_OF_CHUNKS", Integer.parseInt(String.valueOf(column[12])));// int

						// CHUNK_SIZE
						ftpScheduledInstrMstMap.put("CHUNK_SIZE", Integer.parseInt(String.valueOf(column[13])));// i

						// MAX_THREADS
						ftpScheduledInstrMstMap.put("MAX_THREADS", Integer.parseInt(String.valueOf(column[14])));// i

						// CHUNK_RETRY_COUNT
						ftpScheduledInstrMstMap.put("CHUNK_RETRY_COUNT", Integer.parseInt(String.valueOf(column[15])));// i

						// FILE_RETRY_COUNT
						ftpScheduledInstrMstMap.put("FILE_RETRY_COUNT", Integer.parseInt(String.valueOf(column[16])));// i

						// NEXT_EXECUTION_DATE
						tempDate = sdf.format(column[17]);
						ftpScheduledInstrMstMap.put("NEXT_EXECUTION_DATE", tempDate.split(" ")[0].trim());
						ftpScheduledInstrMstMap.put("NEXT_EXECUTION_TIME", tempDate.split(" ")[1].trim());

						// DEST_FILE_NAME
						ftpScheduledInstrMstMap.put("DEST_FILE_NAME", Utils.safeString(String.valueOf(column[18])));

						// SOURCE_MACHINE_NAME
						ftpScheduledInstrMstMap.put("SOURCE_MACHINE_NAME",
								Utils.safeString(String.valueOf(column[19])));
						l_srcMachineName = Utils.safeString(String.valueOf(column[19]));

						// DEST_MACHINE_NAME
						ftpScheduledInstrMstMap.put("DEST_MACHINE_NAME", Utils.safeString(String.valueOf(column[20])));
						l_destMachineName = Utils.safeString(String.valueOf(column[20]));

						// SOURCE_FILE_NAME
						ftpScheduledInstrMstMap.put("SOURCE_FILE_NAME", Utils.safeString(String.valueOf(column[21])));

						// MOVE_SOURCE_FILE_FLAG
						ftpScheduledInstrMstMap.put("MOVE_SOURCE_FILE_FLAG",
								Utils.safeString(String.valueOf(column[22])));

						// INCLUDE_SUB_DIRECTORIES
						ftpScheduledInstrMstMap.put("INCLUDE_SUB_DIRECTORIES",
								Utils.safeString(String.valueOf(column[23])));
						for (Map.Entry<String, Object> entry : ftpScheduledInstrMstMap.entrySet()) {
							if (entry.getKey().equals("INCLUDE_SUB_DIRECTORIES")) {
								if ("Y".equals(entry.getValue())) {
									ftpScheduledInstrMstMap.put("SOURCE_FILE_NAME", ".");
									ftpScheduledInstrMstMap.put("DEST_FILE_NAME", ".");
								}
								break;
							}
						}

						// FILE_OVERWRITE_FLAG
						ftpScheduledInstrMstMap.put("FILE_OVERWRITE_FLAG",
								Utils.safeString(String.valueOf(column[24])));
						String l_preScript = Utils.safeString(String.valueOf(column[25]));
						// Pre-Script

						String l_postScript = Utils.safeString(String.valueOf(column[26]));
						// Post-Script

						String l_preScriptExecutionStatus = Utils.safeString(String.valueOf(column[27]));
						// Pre-Script-Status

						ftpScheduledInstrMstMap.put("PRE_SCRIPT_STATUS", l_preScriptExecutionStatus);

						// BANK_ID
						ftpScheduledInstrMstMap.put("BANK_ID", Utils.safeString(String.valueOf(column[28])));

						String l_preScriptFlg = Utils.safeString(String.valueOf(column[29]));
						// PRE_SCRIPT_FLAG

						ftpScheduledInstrMstMap.put("PRE_SCRIPT_FLAG", l_preScriptFlg);

						String l_postScriptFlg = Utils.safeString(String.valueOf(column[30]));

						// POST_SCRIPT_FLAG
						ftpScheduledInstrMstMap.put("POST_SCRIPT_FLAG", l_postScriptFlg);

						// ENC_AT_REST_PUBLIC_KEY
						ftpScheduledInstrMstMap.put("ENC_AT_REST_PUBLIC_KEY",
								Utils.safeString(String.valueOf(column[31])));

						// ENC_AT_REST_PRIVATE_KEY
						ftpScheduledInstrMstMap.put("ENC_AT_REST_PRIVATE_KEY",
								Utils.safeString(String.valueOf(column[32])));

						// ENC_AT_REST_PASSPHRASE
						ftpScheduledInstrMstMap.put("ENC_AT_REST_PASSPHRASE",
								Utils.safeString(String.valueOf(column[33])));

						// ENC_AT_REST_TYPE
						ftpScheduledInstrMstMap.put("ENC_AT_REST_TYPE", Utils.safeString(String.valueOf(column[34])));

						// DECRYPT_AT_REST_FLAG
						ftpScheduledInstrMstMap.put("DECRYPT_AT_REST_FLAG",
								Utils.safeString(String.valueOf(column[35])));

						// ENCRYPT_AT_REST_FLAG
						ftpScheduledInstrMstMap.put("ENCRYPT_AT_REST_FLAG",
								Utils.safeString(String.valueOf(column[36])));

						// START_EXECUTION_TIME
						ftpScheduledInstrMstMap.put("START_EXECUTION_TIME",
								Utils.safeString(String.valueOf(column[37])));

						// END_EXECUTION_TIME
						ftpScheduledInstrMstMap.put("END_EXECUTION_TIME", Utils.safeString(String.valueOf(column[38])));
						// SCHEDULE_TYPE
						ftpScheduledInstrMstMap.put("SCHEDULE_TYPE", Utils.safeString(String.valueOf(column[39])));

						// INCREMENTAL_FLAG
						l_incFlag = Utils.safeString(String.valueOf(column[40]));
						ftpScheduledInstrMstMap.put("INCREMENTAL_FLAG", l_incFlag);

						// LAST_RUN_STATUS
						ftpScheduledInstrMstMap.put("LAST_RUN_STATUS", "");

						if (!"".equals(l_srcMachineName)) {
							List<Object[]> ftpAgentDtlsSourceMachineNameWiseList = passiveAgentDao
									.getFtpAgentDtlsList(l_srcMachineName);
							String l_srcagentPublickey = "";
							for (Object[] column1 : ftpAgentDtlsSourceMachineNameWiseList) {
								ftpScheduledInstrMstMap.put("SRC_AGENT_VERSION", String.valueOf(column1[0]));
								ftpScheduledInstrMstMap.put("SOURCE_AGENT_PORT_NO",
										Long.parseLong(String.valueOf(column1[1])));
								l_srcagentPublickey = String.valueOf(column1[2]);
								ftpScheduledInstrMstMap.put("SRC_FQDN_FLAG",
										Utils.safeString(String.valueOf(column1[3])));
								ftpScheduledInstrMstMap.put("SRC_FQDN_NAME",
										Utils.safeString(String.valueOf(column1[4])));
								ftpScheduledInstrMstMap.put("SRC_MACHINE_IP_DR_FLAG",
										Utils.safeString(String.valueOf(column1[5])));
								ftpScheduledInstrMstMap.put("SRC_MACHINE_IP_DR",
										Utils.safeString(String.valueOf(column1[6])));
								ftpScheduledInstrMstMap.put("SOURCE_NETWORK_TYPE",
										Utils.safeString(String.valueOf(column1[7])));
								ftpScheduledInstrMstMap.put("SRC_DMZ_FQDN_FLAG",
										Utils.safeString(String.valueOf(column1[8])));
								ftpScheduledInstrMstMap.put("SRC_DMZ_IP", Utils.safeString(String.valueOf(column1[9])));
								ftpScheduledInstrMstMap.put("SRC_DMZ_FQDN",
										Utils.safeString(String.valueOf(column1[10])));
								ftpScheduledInstrMstMap.put("SRC_DMZ_INTERNAL_IP",
										Utils.safeString(String.valueOf(column1[11])));

								l_binPath = Utils.safeString(String.valueOf(column1[12]));
								l_os = Utils.safeString(String.valueOf(column1[13]));
								l_binPath = l_binPath.substring(0, l_binPath.length() - 4);

								if (l_os.toUpperCase().contains("WIN")) {
									l_srcTmpFolder = l_binPath + "\\work\\TEMP\\TMP_" + l_Instruction_id + "\\";
								} else {
									l_srcTmpFolder = l_binPath + "/work/TEMP/TMP_" + l_Instruction_id + "/";
								}
							}

							String key1 = l_srcagentPublickey.substring(l_srcagentPublickey.indexOf("M"),
									l_srcagentPublickey.lastIndexOf("-"));
							l_publicKey_src = key1.substring(0, key1.indexOf("-"));
							ftpScheduledInstrMstMap.put("ENC_PASSPHRASE_SRC", l_publicKey_src);
						}

						if (!"".equals(l_destMachineName)) {
							List<Object[]> ftpAgentDtlsDestinationMachineNameWiseList = passiveAgentDao
									.getFtpAgentDtlsList(l_destMachineName);
							String l_destagentPublickey = "";
							for (Object[] column1 : ftpAgentDtlsDestinationMachineNameWiseList) {
								ftpScheduledInstrMstMap.put("DEST_AGENT_VERSION", String.valueOf(column1[0]));
								ftpScheduledInstrMstMap.put("DEST_AGENT_PORT_NO",
										Long.parseLong(String.valueOf(column1[1])));
								l_destagentPublickey = Utils.safeString(String.valueOf(column1[2]));
								ftpScheduledInstrMstMap.put("DEST_FQDN_FLAG",
										Utils.safeString(String.valueOf(column1[3])));
								ftpScheduledInstrMstMap.put("DEST_FQDN_NAME",
										Utils.safeString(String.valueOf(column1[4])));
								ftpScheduledInstrMstMap.put("DEST_MACHINE_IP_DR_FLAG",
										Utils.safeString(String.valueOf(column1[5])));
								ftpScheduledInstrMstMap.put("DEST_MACHINE_IP_DR",
										Utils.safeString(String.valueOf(column1[6])));
								ftpScheduledInstrMstMap.put("DEST_NETWORK_TYPE",
										Utils.safeString(String.valueOf(column1[7])));
								ftpScheduledInstrMstMap.put("DEST_DMZ_FQDN_FLAG",
										Utils.safeString(String.valueOf(column1[8])));
								ftpScheduledInstrMstMap.put("DEST_DMZ_IP",
										Utils.safeString(String.valueOf(column1[9])));
								ftpScheduledInstrMstMap.put("DEST_DMZ_FQDN",
										Utils.safeString(String.valueOf(column1[10])));
								ftpScheduledInstrMstMap.put("DEST_DMZ_INTERNAL_IP",
										Utils.safeString(String.valueOf(column1[11])));

								l_binPath = Utils.safeString(String.valueOf(column1[12]));
								l_os = Utils.safeString(String.valueOf(column1[13]));
								l_binPath = l_binPath.substring(0, l_binPath.length() - 4);

								if (l_os.toUpperCase().contains("WIN")) {
									l_destTmpFolder = l_binPath + "\\work\\TEMP\\TMP_" + l_Instruction_id + "\\";
								} else {
									l_destTmpFolder = l_binPath + "/work/TEMP/TMP_" + l_Instruction_id + "/";
								}
							}
							String key1 = l_destagentPublickey.substring(l_destagentPublickey.indexOf("M"),
									l_destagentPublickey.lastIndexOf("-"));
							l_publicKey_dest = key1.substring(0, key1.indexOf("-"));
							ftpScheduledInstrMstMap.put("ENC_PASSPHRASE_DEST", l_publicKey_dest);
						}

						if (!l_preScript.equals("null") && !"".equals(l_preScript) && !l_preScript.contains(".sh")
								&& !l_preScript.contains(".bat")) {
							l_preScript = fetchPrescriptData(l_preScript, l_Instruction_id, l_srcTmpFolder,
									l_destTmpFolder);
						}
						ftpScheduledInstrMstMap.put("PRE_SCRIPT", l_preScript);

						if ("Y".equals(l_postScriptFlg)) {
							if (l_postScript.contains(".sh") || l_postScript.contains(".bat")) {
								//
							} else if (!"".equals(l_postScript) && l_postScript != null) {
								l_postScript = fetchPrescriptData(l_postScript, l_Instruction_id, l_srcTmpFolder,
										l_destTmpFolder);
							}
						}
						ftpScheduledInstrMstMap.put("POST_SCRIPT", l_postScript);

						if ("Y".equals(l_incFlag)) {
							ftpScheduledInstrMstMap.put("SOURCE_FOLDER", l_srcTmpFolder);
							ftpScheduledInstrMstMap.put("DEST_FOLDER", l_destTmpFolder);
						}
					}
					scheduledInstrMstMap.put("scheduler", ftpScheduledInstrMstMap);
				} else {
					scheduledInstrMstMap.put("INFO", "No schedule available for processing");
					log.info("[" + ftpAgentUpgradeModel.getMachineName() + "]"
							+ " :No schedule available for processing for machine name");
				}

				passiveAgentDao.updateFtpScheduledInstrMstDetails(ftpAgentUpgradeModel.getMachineName());
			} catch (Exception ex) {
				log.error("Exception : ", ex);
			}

		}
		return scheduledInstrMstMap;
	}

	public String fetchPrescriptData(String scriptId, long instructionId, String srcFolder, String destFolder) {
		log.info("Inside PassiveAgentServiceImpl's fetchPrescriptData: ");
		String l_preScript = "";
		String l_preScriptId = "";
		byte[] keyBytes = null;
		String l_script = "";
		String l_scriptLength = "";
		String l_scriptMD5 = "";
		String l_scriptcmdFlag = "";
		String l_scriptcmdParam = "";
		String l_scriptFileName = "";
		int l_retryCount = 0;
		int l_retryInterval = 0;
		int l_connTimeOut = 0;
		long l_requestNo = 0;
		long parentId = 0;
		String l_parentActivityType = "";
		DateFormat dt_Frmt = new SimpleDateFormat("yyyy-MM-dd##hh:mm:ss");
		String l_scriptName = "";
		List serviceRequestDtlsList = null;
		Date l_date = new Date();
		String l_ScriptExeDate = dt_Frmt.format(l_date);
		List<Object[]> ftpScriptDtlsList = null;

		try {
			ftpScriptDtlsList = passiveAgentDao.getFtpScriptDtlsList(scriptId);
			for (Object[] column : ftpScriptDtlsList) {

				l_preScriptId = column[0].toString();
				keyBytes = (byte[]) column[1];
				l_script = new String(keyBytes, "UTF-8");
				l_scriptLength = column[2].toString();
				if (!"".equals(column[3]) && column[3] != null) {
					l_scriptMD5 = column[3].toString();
				}

				if (!"".equals(column[4]) && column[4] != null) {
					l_scriptcmdFlag = String.valueOf(column[4]);
				}
				if (!"".equals(column[5]) && column[5] != null) {
					l_scriptcmdParam = column[5].toString();
				}
				if (!"".equals(column[6]) && column[6] != null) {
					l_scriptFileName = column[6].toString();
				}
				if (!"".equals(column[7]) && column[7] != null) {
					l_retryCount = Integer.valueOf(column[7].toString());
				}
				if (!"".equals(column[8]) && column[8] != null) {
					l_retryInterval = Integer.valueOf(column[8].toString());
				}
				if (!"".equals(column[9]) && column[9] != null) {
					l_connTimeOut = Integer.valueOf(column[9].toString());
				}
				if (!"".equals(column[11]) && column[11] != null) {
					l_scriptName = column[11].toString();
				}
				if (!"".equals(column[12]) && column[12] != null) {
					parentId = Long.valueOf(column[12].toString());
				}
				if (!"".equals(column[13]) && column[13] != null) {
					l_parentActivityType = column[13].toString();
				}
				if ("FT".equals(l_parentActivityType)) {
					serviceRequestDtlsList = passiveAgentDao.getFtpServiceRequestDtlsList(instructionId);
					if (serviceRequestDtlsList.size() > 0) {
						l_requestNo = Long.valueOf(serviceRequestDtlsList.get(0).toString());
					}
				}

				String l_temp[] = l_scriptcmdParam.split("\\|");
				l_scriptcmdParam = "";
				for (String cmdparm : l_temp) {

					if (!"".equals(cmdparm) || !"null".equals(cmdparm) && cmdparm != null && cmdparm.startsWith("^")) {
						// need to take cmd parameter from global parameter master
						cmdparm = getParamValueFromGlobal(cmdparm.substring(1, cmdparm.length()));
					}
					l_scriptcmdParam += cmdparm + " ";
				}

				l_preScript = "<XML>\n<PYTHON>\n" + "<SCRIPT_ID>\n" + l_preScriptId + "\n</SCRIPT_ID>\n" + "<SCRIPT>\n"
						+ l_script + "\n</SCRIPT>\n" + "<SCRIPT_LENGTH>\n" + l_scriptLength + "\n</SCRIPT_LENGTH>\n"
						+ "<SCRIPT_MD5>\n" + l_scriptMD5 + "\n</SCRIPT_MD5>\n" + "<RETRY_COUNT>\n" + l_retryCount
						+ "\n</RETRY_COUNT>\n" + "<RETRY_INTERVAL>\n" + l_retryInterval + "\n</RETRY_INTERVAL>\n"
						+ "<CONNECTION_TIMEOUT>\n" + l_connTimeOut + "\n</CONNECTION_TIMEOUT>\n"
						+ "<CMD_LINE_ARGUMENT>\n" + l_requestNo + " " + "" + " " + "" + " " + "" + " " + srcFolder + " "
						+ destFolder + " " + l_scriptcmdParam + "\n</CMD_LINE_ARGUMENT>\n</PYTHON>\n</XML>" + "##"
						+ l_scriptName;
			}
		} catch (Exception ex) {
			log.error("Exception : ", ex);
		}
		return l_preScript + "~" + l_requestNo;
	}

	public String getParamValueFromGlobal(String parameterName) {
		log.info("Inside PassiveAgentServiceImpl's getParamValueFromGlobal: ");
		String paramvalue = "";
		List<Long> ftpGlobalParamList = null;
		try {
			ftpGlobalParamList = passiveAgentDao.getFtpGlobalParamDtlsList(parameterName);
			if (ftpGlobalParamList.size() > 0) {
				paramvalue = String.valueOf(ftpGlobalParamList.get(0));
			}
		} catch (Exception ex) {
			log.error("Exception : ", ex);
		}
		return paramvalue;
	}

	@Override
	public boolean getUpdateAgentInfo(PassiveAgentModel passiveAgentModel) {
		log.info("Inside the PassiveAgentServiceImpl's getUpdateAgentInfo: ");
		boolean updateAgentInfoStatus = false;
		if (passiveAgentModel != null) {
			Integer cpu_count = Integer.parseInt(passiveAgentModel.getCpuCount());
			double memory_size = Double.parseDouble(passiveAgentModel.getMemorySize());
			double free_disk_space = Double.parseDouble(passiveAgentModel.getFreeDiskSpace());
			String agentVersion = passiveAgentModel.getAgentVersion();
			String agent_binpath = passiveAgentModel.getAgentBinPath().replace("~~~", ":")
					.replace("@@@@@@", "\\\\").replace("~@~", "_").replace("@~@", " ");
			String agent_javaPath = passiveAgentModel.getAgentJavaPath().replace("~~~", ":")
					.replace("@@@@@@", "\\\\").replace("~@~", "_").replace("@~@", " ");
			String agent_javaVersion = passiveAgentModel.getAgentJavaVersion().replace("~~~", ":")
					.replace("@@@@@@", "\\\\").replace("~@~", "_").replace("@~@", " ");

			updateAgentInfoStatus = passiveAgentDao.updateAgentInfo(cpu_count, memory_size, free_disk_space,
					agentVersion, agent_binpath, passiveAgentModel.getMachineName(), agent_javaPath, agent_javaVersion,
					passiveAgentModel.getEncryptKeyLength(), passiveAgentModel.getEncryptKeyProvider(),
					passiveAgentModel.getEncryptKeyFlag(), passiveAgentModel.getEncryptType(),
					passiveAgentModel.getVersionDate());

		}

		return updateAgentInfoStatus;
	}

	@Override
	public String UpdateFilesDtlStatus(PassiveAgentModel passiveAgentModel) {
		log.info("Inside the PassiveAgentServiceImpl's UpdateFilesDtlStatus: ");
		String l_status = "FALSE";
		if (passiveAgentModel != null) {
			String machineName = passiveAgentModel.getMachineName();
			String[] req = null;
			String fileContent = "";
			long requestId = 0;
			if (machineName.contains("@@@")) {
				req = machineName.split("@@@");
				fileContent = req[0];
				requestId = Long.parseLong(req[1]);
			}

			String filename = "";
			long fileSize = 0;
			long fileCnt = 0;
			if (!fileContent.equals("") && fileContent.contains("~") && (fileContent.split("~")).length < 4) {
				filename = fileContent.split("~")[0];
				fileSize = Long.parseLong(fileContent.split("~")[1]);
				fileCnt = Long.parseLong(fileContent.split("~")[2]);
			} else if (!fileContent.equals("") && fileContent.contains("~")) {
				filename = fileContent.split("~")[0] + fileContent.split("~")[1];
				log.info("File Name" + filename);
				fileSize = Long.parseLong(fileContent.split("~")[2]);
				fileCnt = Long.parseLong(fileContent.split("~")[3]);
			}
			boolean updateFilesDtlStatus = passiveAgentDao.UpdateFilesDtlStatus(filename, fileSize, fileCnt, requestId);
			if (updateFilesDtlStatus) {
				l_status = "TRUE";
			}
		}
		return l_status;
	}

	@Override
	public String persistSTATData(String statRequest) {
		Status m_status = new Status();
		log.info("Inside StatProcessingServiceImpl's persistSTATData: " + statRequest);
		m_status.SetStatus(Constants.SUCCESS, "");
		ProcessingStatus processingStatus[] = new ProcessingStatus[Constants.MAX_PROCESSING_STATUS];
		// Parser Field
		int l_chunkNo = 0;
		String sourceSTAT = "";
		try {
			// intialize processingStatus
			for (int cnt = 0; cnt < Constants.MAX_PROCESSING_STATUS; cnt++) {
				processingStatus[cnt] = new ProcessingStatus();
				processingStatus[cnt].m_chunkNo = cnt;
				processingStatus[cnt].m_requestID = -1;
				processingStatus[cnt].m_sourceThreadID = -1;
				processingStatus[cnt].m_destThreadID = -1;
				processingStatus[cnt].m_chunkSize = 0;
			}
			sourceSTAT = statRequest;
			List<String> l_statToken2 = new ArrayList<>();
			String l_statTok[] = sourceSTAT.split("\\|");
			String first = "";
			for (int i = 0; i < 1; i++) // added by bhagyashri
			{
				first = l_statTok[0];
				l_statToken2.add(first);
			}

			for (int i = 1; i < l_statTok.length; i++) {
				String a = "";
				if (l_statTok[i].startsWith(",") == true) {
					a = l_statTok[i].substring(1, l_statTok[i].length());
					l_statToken2.add(a);
				}
			}

			String[] l_statToken = l_statToken2.toArray(new String[l_statToken2.size()]);
			String l_statResp[] = null;

			if (!sourceSTAT.contains("ERROR")) {
				// Added by Atin on 3Sep2013 as suggested by Vagesh Sir
				for (int i = 0; i < l_statToken.length; i++) {
					String l_xfermode = "";
					l_statResp = l_statToken[i].split("\\,");
					if (!"".equals(l_statResp[0])) // added by bhagyashri
					{
						l_xfermode = l_statResp[5];
						if ("S".equals(l_xfermode)) {
							if (l_statToken[i] != null && l_statToken[i].length() > 50) {
								l_chunkNo = Integer.parseInt(l_statResp[2]);
								processingStatus[l_chunkNo].m_requestID = (Long.parseLong(l_statResp[0]));
								processingStatus[l_chunkNo].m_sourceThreadID = Long.parseLong(l_statResp[1]);
								processingStatus[l_chunkNo].m_chunkNo = Long.parseLong(l_statResp[2]);
								processingStatus[l_chunkNo].m_chunkSize = Long.parseLong(l_statResp[3]);
								processingStatus[l_chunkNo].m_sourceChunkStatus = l_statResp[4];
								processingStatus[l_chunkNo].m_xferMode = l_statResp[5];
								processingStatus[l_chunkNo].m_sourceTransferType = l_statResp[5];

								processingStatus[l_chunkNo].m_sourceTimeCutStTime = l_statResp[6];
								processingStatus[l_chunkNo].m_sourceTimeCutEndTime = l_statResp[7];
								processingStatus[l_chunkNo].m_sourceTimeXmitStTime = l_statResp[8];
								processingStatus[l_chunkNo].m_sourceTimeXmitEndTime = l_statResp[9];

								processingStatus[l_chunkNo].m_chunkMergeStartTime = l_statResp[10];
								processingStatus[l_chunkNo].m_chunkMergeEndTime = l_statResp[11];
								processingStatus[l_chunkNo].m_md5 = l_statResp[12];

								processingStatus[l_chunkNo].m_sourceByteXmit = Long.parseLong(l_statResp[13]);
								processingStatus[l_chunkNo].m_sourceChunkPercentage = Double
										.parseDouble(l_statResp[14]);

								if (l_chunkNo > 0) {
									processingStatus[l_chunkNo].m_errorCD = l_statResp[15];
									processingStatus[l_chunkNo].m_retryCount = Integer.parseInt(l_statResp[16]);

								} else if (l_chunkNo == 0) {
									processingStatus[l_chunkNo].m_errorCD = l_statResp[17];
								}

								UpdateFtpFileUploadDtlRequest requestObj = new UpdateFtpFileUploadDtlRequest();
								requestObj.setP_xfermode(l_xfermode);
								requestObj.setP_chunkSize(processingStatus[l_chunkNo].m_chunkSize);
								requestObj.setP_sourceTimeCutStTime(processingStatus[l_chunkNo].m_sourceTimeCutStTime);
								requestObj
										.setP_sourceTimeCutEndTime(processingStatus[l_chunkNo].m_sourceTimeCutEndTime);
								requestObj
										.setP_sourceTimeXmitStTime(processingStatus[l_chunkNo].m_sourceTimeXmitStTime);
								requestObj.setP_sourceTimeXmitEndTime(
										processingStatus[l_chunkNo].m_sourceTimeXmitEndTime);
								requestObj.setP_sourceByteXmit(processingStatus[l_chunkNo].m_sourceByteXmit);
								requestObj.setP_sourceThreadID(processingStatus[l_chunkNo].m_sourceThreadID);
								requestObj.setP_sourceChunkPercentage(
										processingStatus[l_chunkNo].m_sourceChunkPercentage);
								requestObj.setM_sourceChunkStatus(processingStatus[l_chunkNo].m_sourceChunkStatus);
								requestObj.setP_destTimeRecStTime(processingStatus[l_chunkNo].m_destTimeRecStTime);
								requestObj.setP_destTimeRecEndTime(processingStatus[l_chunkNo].m_destTimeRecEndTime);
								requestObj.setP_destTimeMergeStTime(processingStatus[l_chunkNo].m_destTimeMergeStTime);
								requestObj
										.setP_destTimeMergeEndTime(processingStatus[l_chunkNo].m_destTimeMergeEndTime);
								requestObj.setP_destByteRecv(processingStatus[l_chunkNo].m_destByteRecv);
								requestObj.setP_destThreadID(processingStatus[l_chunkNo].m_destThreadID);
								requestObj.setP_destChunkPercentage(processingStatus[l_chunkNo].m_destChunkPercentage);
								requestObj.setM_destChunkStatus(processingStatus[l_chunkNo].m_destChunkStatus);
								requestObj.setP_requestNO(processingStatus[l_chunkNo].m_requestID);
								requestObj.setP_chunkNo(processingStatus[l_chunkNo].m_chunkNo);
								requestObj.setM_errorCD(processingStatus[l_chunkNo].m_errorCD);
								requestObj.setP_srcChunkRetryCnt(processingStatus[l_chunkNo].m_retryCount);
								
								m_status = UpdateFtpFileUploadDtl(requestObj);
							}
						}

						else {

							if (l_statToken[i] != null && l_statToken[i].length() > 50) {

								l_statResp = l_statToken[i].split("\\,");
								l_chunkNo = Integer.parseInt(l_statResp[2]);
								processingStatus[l_chunkNo].m_requestID = (Long.parseLong(l_statResp[0]));
								processingStatus[l_chunkNo].m_destThreadID = Long.parseLong(l_statResp[1]);
								processingStatus[l_chunkNo].m_chunkNo = Long.parseLong(l_statResp[2]);
								processingStatus[l_chunkNo].m_chunkSize = Long.parseLong(l_statResp[3]);
								processingStatus[l_chunkNo].m_destChunkStatus = l_statResp[4];
								processingStatus[l_chunkNo].m_destTransferType = l_statResp[5];
								processingStatus[l_chunkNo].m_xferMode = l_statResp[5];

								processingStatus[l_chunkNo].m_destTimeRecStTime = l_statResp[6];
								processingStatus[l_chunkNo].m_destTimeRecEndTime = l_statResp[7];
								processingStatus[l_chunkNo].m_destTimeMergeStTime = l_statResp[8];
								processingStatus[l_chunkNo].m_destTimeMergeEndTime = l_statResp[9];

								processingStatus[l_chunkNo].m_chunkMergeStartTime = l_statResp[10];
								processingStatus[l_chunkNo].m_chunkMergeEndTime = l_statResp[11];
								processingStatus[l_chunkNo].m_md5 = l_statResp[12];

								processingStatus[l_chunkNo].m_destByteRecv = Long.parseLong(l_statResp[13]);
								processingStatus[l_chunkNo].m_destChunkPercentage = Double.parseDouble(l_statResp[14]);

								if (l_chunkNo > 0) {
									processingStatus[l_chunkNo].m_errorCD = l_statResp[15];
									processingStatus[l_chunkNo].m_retryCount = Integer.parseInt(l_statResp[16]);
								} else if (l_chunkNo == 0) {
									processingStatus[l_chunkNo].m_errorCD = l_statResp[17];
								}
								UpdateFtpFileUploadDtlRequest requestObj = new UpdateFtpFileUploadDtlRequest();
								requestObj.setP_xfermode(l_xfermode);
								requestObj.setP_chunkSize(processingStatus[l_chunkNo].m_chunkSize);
								requestObj.setP_sourceTimeCutStTime(processingStatus[l_chunkNo].m_sourceTimeCutStTime);
								requestObj
										.setP_sourceTimeCutEndTime(processingStatus[l_chunkNo].m_sourceTimeCutEndTime);
								requestObj
										.setP_sourceTimeXmitStTime(processingStatus[l_chunkNo].m_sourceTimeXmitStTime);
								requestObj.setP_sourceTimeXmitEndTime(
										processingStatus[l_chunkNo].m_sourceTimeXmitEndTime);
								requestObj.setP_sourceByteXmit(processingStatus[l_chunkNo].m_sourceByteXmit);
								requestObj.setP_sourceThreadID(processingStatus[l_chunkNo].m_sourceThreadID);
								requestObj.setP_sourceChunkPercentage(
										processingStatus[l_chunkNo].m_sourceChunkPercentage);
								requestObj.setM_sourceChunkStatus(processingStatus[l_chunkNo].m_sourceChunkStatus);
								requestObj.setP_destTimeRecStTime(processingStatus[l_chunkNo].m_destTimeRecStTime);
								requestObj.setP_destTimeRecEndTime(processingStatus[l_chunkNo].m_destTimeRecEndTime);
								requestObj.setP_destTimeMergeStTime(processingStatus[l_chunkNo].m_destTimeMergeStTime);
								requestObj
										.setP_destTimeMergeEndTime(processingStatus[l_chunkNo].m_destTimeMergeEndTime);
								requestObj.setP_destByteRecv(processingStatus[l_chunkNo].m_destByteRecv);
								requestObj.setP_destThreadID(processingStatus[l_chunkNo].m_destThreadID);
								requestObj.setP_destChunkPercentage(processingStatus[l_chunkNo].m_destChunkPercentage);
								requestObj.setM_destChunkStatus(processingStatus[l_chunkNo].m_destChunkStatus);
								requestObj.setP_requestNO(processingStatus[l_chunkNo].m_requestID);
								requestObj.setP_chunkNo(processingStatus[l_chunkNo].m_chunkNo);
								requestObj.setM_errorCD(processingStatus[l_chunkNo].m_errorCD);
								requestObj.setP_srcChunkRetryCnt(processingStatus[l_chunkNo].m_retryCount);
								
								m_status = UpdateFtpFileUploadDtl(requestObj);
							}
						}
					}
				}
			}
			m_status.SetStatus(Constants.SUCCESS, " ");
		} catch (Exception ex) {
			log.info("Exception : ", ex);
		}
		return "SUCCESS";
	}

	public Status UpdateFtpFileUploadDtl(UpdateFtpFileUploadDtlRequest requestObj) {
		Status m_status = new Status();
		String m_msg = "";
		int l_count = 0;
		int i = 0;
		boolean updateStatus;
		List ftpFileUploadDtlTotalRecordCountList = passiveAgentDao
				.getFtpFileUploadDtlTotalRecordCount(requestObj.getP_requestNO(), requestObj.getP_chunkNo());
		if (ftpFileUploadDtlTotalRecordCountList.size() > 0) {
			l_count = Integer.parseInt(String.valueOf(ftpFileUploadDtlTotalRecordCountList.get(0)));
		}
		if (l_count == 0) {
			Ftp_File_Upload_Dtl fileUploadDtl = new Ftp_File_Upload_Dtl();

			fileUploadDtl.setRequest_No(requestObj.getP_requestNO());// REQUEST_NO
			i++;
			fileUploadDtl.setChunkSize(requestObj.getP_chunkSize());// CHUNK_SIZE
			i++;
			if ("S".equals(requestObj.getP_xfermode())) {
				fileUploadDtl.setSourceCutStartTime(requestObj.getP_sourceTimeCutStTime());// SRC_CUT_START_TIME
				i++;
				fileUploadDtl.setSourceCutEndTime(requestObj.getP_sourceTimeCutEndTime());// SRC_CUT_END_TIME
				i++;
				fileUploadDtl.setSourceTrfStartTime(requestObj.getP_sourceTimeXmitStTime());// SRC_TRF_START_TIME
				i++;
				fileUploadDtl.setSourceTrfEndTime(requestObj.getP_sourceTimeXmitEndTime());// SRC_TRF_END_TIME
				i++;

				fileUploadDtl.setSourceBytesSent(requestObj.getP_sourceByteXmit()); // SRC_BYTES_SENT
				i++;
				fileUploadDtl.setSourceThreadID(requestObj.getP_sourceThreadID());// SRC_THREAD_ID
				i++;
				fileUploadDtl.setSourceBytesSentPCT(requestObj.getP_sourceChunkPercentage());// SRC_BYTES_SENT_PCT
				i++;
				fileUploadDtl.setSourceFileTrfStatus(requestObj.getM_sourceChunkStatus());// SRC_FILE_TRF_STATUS
				i++;
				fileUploadDtl.setSourceExceptionCode(requestObj.getM_errorCD());
				i++;
				fileUploadDtl.setSrcChunkRetryCnt(requestObj.getP_srcChunkRetryCnt());
				i++;
			} else {
				fileUploadDtl.setDestinationRcvStartTime(requestObj.getP_destTimeRecStTime());// DEST_RCV_START_TIME
				i++;
				fileUploadDtl.setDestinationRcvEndTime(requestObj.getP_destTimeRecEndTime());// DEST_RCV_END_TIME
				i++;
				fileUploadDtl.setDestinationMrgStartTime(requestObj.getP_destTimeMergeStTime());//// DEST_MRG_START_TIME
				i++;
				fileUploadDtl.setDestinationMrgEndTime(requestObj.getP_destTimeMergeEndTime());// DEST_MRG_END_TIME
				i++;
				fileUploadDtl.setDestinationBytesReceived(requestObj.getP_destByteRecv());// DEST_BYTES_RECEIVED
				i++;
				fileUploadDtl.setDestinationThreadID(requestObj.getP_destThreadID());//// DEST_THREAD_ID
				i++;
				fileUploadDtl.setDestinationBytesReceivedPCT(requestObj.getP_destChunkPercentage());// DEST_BYTES_RECEIVED_PCT
				i++;
				fileUploadDtl.setDestinationFileTrfStatus(requestObj.getM_destChunkStatus());// DEST_FILE_TRF_STATUS
				i++;
				fileUploadDtl.setDestinationExceptionCode(requestObj.getM_errorCD());
				i++;
				fileUploadDtl.setSrcChunkRetryCnt(requestObj.getP_srcChunkRetryCnt());
				i++;
			}
			fileUploadDtl.setChunkNumber(requestObj.getP_chunkNo());
			i++;

			passiveAgentDao.saveFileUploadDtlObj(fileUploadDtl);
		} else {
			if ("S".equals(requestObj.getP_xfermode())) {
				updateStatus = passiveAgentDao.updateFileUploadDtlQuery1(requestObj.getP_chunkSize(),
						requestObj.getP_sourceTimeCutStTime(), requestObj.getP_sourceTimeCutEndTime(),
						requestObj.getP_sourceTimeXmitStTime(), requestObj.getP_sourceTimeXmitEndTime(),
						requestObj.getP_sourceByteXmit(), requestObj.getP_sourceThreadID(),
						requestObj.getP_sourceChunkPercentage(), requestObj.getM_sourceChunkStatus(),
						requestObj.getM_errorCD(), requestObj.getP_srcChunkRetryCnt(), requestObj.getP_requestNO(),
						requestObj.getP_chunkNo());
			} else {
				updateStatus = passiveAgentDao.updateFileUploadDtlQuery2(requestObj.getP_chunkSize(),
						requestObj.getP_destTimeRecStTime(), requestObj.getP_destTimeRecEndTime(),
						requestObj.getP_destTimeMergeStTime(), requestObj.getP_destTimeMergeEndTime(),
						requestObj.getP_destByteRecv(), requestObj.getP_destThreadID(),
						requestObj.getP_destChunkPercentage(), requestObj.getM_destChunkStatus(),
						requestObj.getM_errorCD(), requestObj.getP_srcChunkRetryCnt(), requestObj.getP_requestNO(),
						requestObj.getP_chunkNo());
			}
		}
		m_msg = String.format("REQID[%d] : UpdateFtpFileUploadDtl Src Status = %s  Dest Status = %s",
				requestObj.getP_requestNO(), requestObj.getM_sourceChunkStatus(), requestObj.getM_destChunkStatus());
		m_status.SetStatus(Constants.SUCCESS, m_msg);
		return m_status;
	}

	@Override
	public Map<String, Object> statProcessing(PassiveAgentModel passiveAgentModel) {
		log.info("Inside PassiveAgentServiceImpl's statProcessing");
		Map<String, Object> responseMap = new HashMap<>();
		try {
			if (passiveAgentModel != null) {
				String machineName = passiveAgentModel.getMachineName();
				String agentName = machineName.substring(0, machineName.indexOf(","));
				String remainder = machineName.substring(machineName.indexOf(",") + 1);
				String statRequest = remainder.replace("c,", ":");
				statRequest = statRequest.replaceAll("p", "|");
				String persistSTATData = persistSTATData(statRequest);
				String tokenFromDB = getTokenFromDB(agentName);
				responseMap.put("PersistSTATData Details", persistSTATData);
				responseMap.put("TokenFromDB", tokenFromDB);
			}
		} catch (Exception ex) {
			log.info("Error: Inside PassiveAgentServiceImpl's statProcessing: ", ex);
		}
		return responseMap;
	}

	@Override
	public Map<String, Object> handShake(PassiveAgentModel passiveAgentModel) {
		log.info("Inside PassiveAgentServiceImpl's handShake");
		Map<String, Object> responseMap = new HashMap<>();
		String publicKey = null;
		String tokenStoreStatus = null;
		try {
			if (passiveAgentModel != null) {
				String machineName = passiveAgentModel.getMachineName();
				if (!machineName.equals(null)) {
					machineName = machineName.toUpperCase();
					List<String> pubKeyFromDBList = passiveAgentDao.getPubKeyFromDB(machineName);
					for (String column : pubKeyFromDBList) {
						publicKey = column;
					}
					tokenStoreStatus = passiveAgentDao.storeToken(publicKey, machineName);
					responseMap.put("Token Store Status", tokenStoreStatus);
				}
			}
		} catch (Exception ex) {
			log.info("Error: Inside PassiveAgentServiceImpl's handShake: ", ex);
		}
		return responseMap;
	}

	@Override
	public PassiveAgentModel checkConsoleUpgrd(String machineName) {
		log.info("Error: Inside checkConsoleUpgrd: machineName:" + machineName);
		PassiveAgentModel respJson = new PassiveAgentModel();
		try {

			List<Ftp_Agent_Mst> agentList = passiveAgentDao.getAgentDtl(machineName);

			if (!agentList.isEmpty()) {
				for (Ftp_Agent_Mst agent : agentList) {
					if (agent.getNxtMGUpgrdFlag() != null && "Y".equals(agent.getNxtMGUpgrdFlag())) {
						respJson.setNxtMGVersionAvailable(true);
						respJson.setMgConsoleVersion(agent.getMgConsoleVersion());
						respJson.setNxtMGVersion(agent.getNxtMGConsoleVer());
					} else {
						respJson.setNxtMGVersionAvailable(false);
						respJson.setMgConsoleVersion(agent.getMgConsoleVersion());
					}
				}
			} else {
				respJson.setNxtMGVersionAvailable(false);
			}

		} catch (Exception e) {
			log.info("Error: Inside checkConsoleUpgrd: ", e);
		}
		return respJson;
	}

	@Override
	public String upgradeMGVersion(String agentName, String mgUpgrdVersion) {
		log.info("Error: Inside upgradeMGVersion: machineName:" + agentName);
		String response = "";
		try {
			response = passiveAgentDao.updateMGVesion(agentName, mgUpgrdVersion);

		} catch (Exception e) {
			log.info("Error: Inside checkConsoleUpgrd: ", e);
		}
		return response;
	}

	@Override
	public Resource downloadZipFile(String agentID) {
		log.info("Inside downloadZipFile: ", agentID);
		String dirPath = "";
		String fileName = "";
		String sourcePath = "";
		String vesion = "";
		try {

			List<Ftp_Agent_Rls_Version_Dtl> resLst = null;/* passiveAgentDao.fetchDirPath(agentID); */

			for (Ftp_Agent_Rls_Version_Dtl agent : resLst) {
				fileName = agent.getFILE_NAME();
				sourcePath = agent.getSOURCE_FILE_PATH();
				vesion = agent.getNEW_AGENT_VERSION();
			}

			Path filePath = Paths.get(dirPath).resolve("").normalize();
			Resource resource = new UrlResource(filePath.toUri());

			if (resource.exists()) {
				passiveAgentDao.updateAgentMst(agentID, vesion);
			}
			return resource;
		} catch (Exception e) {
			log.info("Error: Inside downloadZipFile: ", e);
			return null;
		}

	}

	@Override
	public byte[] getZipByteArray(Map<String, String> inputData) {
		byte[] response = null;
		log.info("Inside getZipByteArray");
		String fileName = "";
		String sourcePath = "";
		String vesion = "";
		String status = "E";
		String downloadMode = "";
		String donwloadURL = "";
		String remark = "Something went wrong.";

		try {
			String agentName = inputData.get("agentName");
			String module = inputData.get("module");
			String downloadVersion = "";
			long agentServerId = 0;

			List<Ftp_Agent_Mst> agentLst = passiveAgentDao.getAgentDtl(agentName);
			for (Ftp_Agent_Mst agent : agentLst) {
				agentServerId = agent.getAGENT_SERVER_ID();
				downloadVersion = agent.getNxtMGConsoleVer();
				remark = "Managment Console Version " + downloadVersion + " downlaoded successfully.";
			}

			List<Ftp_Agent_Rls_Version_Dtl> resLst = passiveAgentDao.fetchDirPath(agentServerId, downloadVersion,
					module);

			for (Ftp_Agent_Rls_Version_Dtl agent : resLst) {
				fileName = agent.getFILE_NAME();
				sourcePath = agent.getSOURCE_FILE_PATH();
				vesion = agent.getNEW_AGENT_VERSION();
				donwloadURL = agent.getDOWNLOAD_LINK();
			}

			response = CreateZipFile.createZipFile(sourcePath + fileName);

			if (response != null && !response.toString().isEmpty()) {
				status = "C";
				passiveAgentDao.updateAgentMst(Utils.safeString(agentServerId), vesion);
			}

			 passiveAgentDao.updateAgentAuditTrail(agentName,status,remark,downloadVersion,donwloadURL,module);

		} catch (Exception e) {
			log.info("ERROR: Inside getZipByteArray", e);
		}

		return response;
	}

	@Override
	public String updateHealthCheckDtl(String input, String machineName) {
		log.info("Inside updateHealthCheckDtl ");
		String response="";
		
		try {
			Ftp_Agent_HeartBeat agentHb = new Ftp_Agent_HeartBeat();
			
			List<Object[]> agentInfo = passiveAgentDao.getAgentDataByName(machineName);
			
			for (Object[] obj : agentInfo) {

				agentHb.setAGENT_SERVER_ID((Long) obj[0]);// AGENT_SERVER_ID
				agentHb.setMACHINE_IP((String) obj[1]);// MACHINE_IP
				agentHb.setMACHINE_NAME((String) obj[2]);// MACHINE_NAME
				agentHb.setMACHINE_OS((String) obj[3]);// MACHINE_OS
				agentHb.setAGENT_PORT_NO((Integer) obj[4]);// AGENT_PORT_NO
				agentHb.setAGENT_VERSION((String) obj[5]);// AGENT_VERSION
				agentHb.setBANK_ID((String) obj[6]);// BANK_ID
			}

			SimpleDateFormat formate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			String[] agentData = input.split(",");
						
			agentHb.setMACHINE_NAME(agentData[0]);	
			agentHb.setNoCPU(Long.parseLong(agentData[1]));
			agentHb.setRamSize(Double.parseDouble(agentData[2]));
			agentHb.setFreeDiscSize(Double.parseDouble(agentData[3]));
			agentHb.setAGENT_VERSION(agentData[4]);
			agentHb.setVERSION_UPDATE_DATE(agentData[12]);
			agentHb.setUpTime(agentData[13]);
			agentHb.setStartTime(formate.parse(agentData[14]));
			agentHb.setFreeRam(Double.parseDouble(agentData[15]));
			agentHb.setSendThread(Long.parseLong(agentData[16]));
			agentHb.setRenvThread(Long.parseLong(agentData[17]));
			agentHb.setSplCmdThreed(Long.parseLong(agentData[18]));
			agentHb.setCmdThreed(Long.parseLong(agentData[19]));
			agentHb.setSendUsedRec(Long.parseLong(agentData[20]));
			agentHb.setRecivedUsedRec(Long.parseLong(agentData[21]));
			agentHb.setSplCmdUsedRec(Long.parseLong(agentData[22]));
			agentHb.setCmdUsedRec(Long.parseLong(agentData[23]));
			agentHb.setLoadAvg1(Double.parseDouble(agentData[24]));
			agentHb.setLoadAvg2(Double.parseDouble(agentData[25]));
			agentHb.setLoadAvg3(Double.parseDouble(agentData[26]));
			
			response = passiveAgentDao.saveFtpAgentHeartbeatsDtls(agentHb);	
			
			if ("SUCCESS".equalsIgnoreCase(response)) {
				log.info("****** Data manipulate into Ftp_Agent_HeartBeat successfully : " + machineName + " *******");
			}
			response = saveHeartBeatAuditTrail(agentData);			
			
		}catch (Exception e) {
			log.error("ERROR: Inside updateHealthCheckDtl", e);
		}
		
		return response;
	}

	public String saveHeartBeatAuditTrail(String[] agentData) {

		log.info("Inside saveHeartBeatAuditTrail : ");
		String response = "";

		try {
			SimpleDateFormat formate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			
			long totalScheduled = passiveAgentDao.getActiveAgentTotalSchduled(agentData[0]);
			
			List<Object[]> agentInfo = passiveAgentDao.getAgentDataByName(agentData[0]);
			
			Ftp_Agent_Heartbeats_Audit_Trial ftpAgentHearBeatAuditTrail = new Ftp_Agent_Heartbeats_Audit_Trial();
			
			for(Object[] obj :agentInfo) {
				
				ftpAgentHearBeatAuditTrail.setAGENT_SERVER_ID((Long) obj[0]);// AGENT_SERVER_ID
				ftpAgentHearBeatAuditTrail.setMACHINE_IP((String) obj[1]);// MACHINE_IP
				ftpAgentHearBeatAuditTrail.setMACHINE_NAME((String) obj[2]);// MACHINE_NAME
				ftpAgentHearBeatAuditTrail.setMACHINE_OS((String) obj[3]);// MACHINE_OS
				ftpAgentHearBeatAuditTrail.setAGENT_PORT_NO((Long.parseLong(obj[4].toString())));// AGENT_PORT_NO
				ftpAgentHearBeatAuditTrail.setAGENT_VERSION((String) obj[5]);// AGENT_VERSION
				ftpAgentHearBeatAuditTrail.setBANK_ID((String) obj[6]);// BANK_ID
			}
			
			ftpAgentHearBeatAuditTrail.setAGENT_HEARTBEAT_STATUS("Y");// AGENT_HEARTBEAT_STATUS
			ftpAgentHearBeatAuditTrail.setLAST_ACTIVE_DATE(new Timestamp(new Date().getTime()));// LAST_ACTIVE_DATE
			ftpAgentHearBeatAuditTrail.setTOTAL_RAM(Double.parseDouble(agentData[2]));// TOTAL_RAM
			ftpAgentHearBeatAuditTrail.setTOTAL_NUMBER_CPU(Integer.parseInt(agentData[1]));// TOTAL_NUMBER_CPU
			ftpAgentHearBeatAuditTrail.setUPTIME(agentData[13]);// UPTIME
			ftpAgentHearBeatAuditTrail.setFREE_DISK(new Double (Double.parseDouble(agentData[3])).longValue());// FREE_DISK
			ftpAgentHearBeatAuditTrail.setSTART_TIME(formate.parse(agentData[14]));
			ftpAgentHearBeatAuditTrail.setFREE_RAM(Double.parseDouble(agentData[15]));
			ftpAgentHearBeatAuditTrail.setSEND_THREAD_COUNT(Integer.parseInt(agentData[16]));
			ftpAgentHearBeatAuditTrail.setRENV_THREAD_COUNT(Integer.parseInt(agentData[17]));
			ftpAgentHearBeatAuditTrail.setSPL_CMD_THREAD_COUNT(Integer.parseInt(agentData[18]));
			ftpAgentHearBeatAuditTrail.setCMD_THREAD_COUNT(Integer.parseInt(agentData[19]));
			ftpAgentHearBeatAuditTrail.setSEND_USED_REC(Integer.parseInt(agentData[20]));
			ftpAgentHearBeatAuditTrail.setRECV_USED_REC(Integer.parseInt(agentData[21]));
			ftpAgentHearBeatAuditTrail.setSPL_CMD_USED_REC(Integer.parseInt(agentData[22]));
			ftpAgentHearBeatAuditTrail.setCMD_USED_REC(Integer.parseInt(agentData[23]));
			ftpAgentHearBeatAuditTrail.setLOAD_AVG_1(Double.parseDouble(agentData[24]));
			ftpAgentHearBeatAuditTrail.setLOAD_AVG_2(Double.parseDouble(agentData[25]));
			ftpAgentHearBeatAuditTrail.setLOAD_AVG_3(Double.parseDouble(agentData[26]));
			ftpAgentHearBeatAuditTrail.setEND_DATE(formate.parse(agentData[27]));
			ftpAgentHearBeatAuditTrail.setTOTAL_SCHEDULE(totalScheduled);

			response = passiveAgentDao.saveFtpAgentHeartbeatsAuditTrial(ftpAgentHearBeatAuditTrail);   
			
			if ("SUCCESS".equalsIgnoreCase(response)) {
				log.info("***** Data insert into FTP_AGENT_HEARTBEATS_AUDIT_TRIAL successfully : " + agentData[0] + " ***** ");
			}

		} catch (Exception e) {
			log.error("ERROR: Inside saveHeartBeatAuditTrail", e);
		}
		return response;
	}
	
	@Override
	public String saveFileListDtlService(Map<String, String> fileDetails, String dirPath, String agentName) {
		log.info("Inside saveFileListDtlService() : "+ agentName);
		String response="";
		try {
			
			  List<Ftp_Pending_File_Dtl> fileList = new ArrayList<>();
			
			for (Map.Entry<String, String> entry : fileDetails.entrySet()) {
				String fileName = entry.getKey();
				String fileSize = entry.getValue();

				log.info(fileName + " : " + fileSize);

				Ftp_Pending_File_Dtl entity = new Ftp_Pending_File_Dtl();

				entity.setAgentName(agentName);
				entity.setStatus("PENDING");
				entity.setFileSize(Long.parseLong(fileSize));
				entity.setFileName(fileName);
				entity.setDirectoryPath(dirPath);
				entity.setAuthStatus("P");
				entity.setDate(new Date());

				fileList.add(entity);
			}
			
			response = passiveAgentDao.saveFileListDtl(fileList);
			
			if ("SUCCESS".equalsIgnoreCase(response)) {
				log.info("***** Data insert into Ftp_Pending_File_Dtl successfully : " + agentName + " ***** ");
			}
			

		} catch (Exception e) {
			log.error("Error : Inside saveFileListDtlService() : ", e);
		}

		return response;
	}

}
