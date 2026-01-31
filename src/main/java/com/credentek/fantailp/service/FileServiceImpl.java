package com.credentek.fantailp.service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.credentek.fantailp.common.Utils;
import com.credentek.fantailp.dao.FileDao;
import com.credentek.fantailp.entity.Ftp_Pending_File_Dtl;
import com.credentek.fantailp.entity.Ftp_Service_Request;
import com.credentek.fantailp.model.FileDetailsModel;
import com.credentek.fantailp.model.GraphDetailsModel;
import com.credentek.fantailp.model.PendingFileDtlModel;

@Service
public class FileServiceImpl implements FileService {

	protected Logger log = LogManager.getLogger(AgentServiceImpl.class);

	@Autowired
	private FileDao fileDao;

	@Override
	public Map<String, String> getAgentFileTransferCount(String sourceDestinationName, String requestedDate) {
		log.info("Inside getAgentFileTransferCount");
		Object todayCount = null;
		Object yesterdayCount = null;
		List todayCountLst = null;
		List yesterdayCountLst = null;
		Map<String, String> countLst = new HashMap<String, String>();

		try {

			todayCountLst = fileDao.getTodayFileCount(sourceDestinationName, requestedDate);
			if (todayCountLst.size() > 0) {
				for (int i = 0; i < todayCountLst.size(); i++) {
					todayCount = todayCountLst.get(i);
				}
			}

			if (todayCount == null || todayCount == "") {
				countLst.put("Today", "0");
			} else {
				countLst.put("Today", todayCount.toString());
			}

			yesterdayCountLst = fileDao.getYesterdayFileCount(sourceDestinationName, requestedDate);

			if (yesterdayCountLst.size() > 0) {
				for (int i = 0; i < yesterdayCountLst.size(); i++) {
					yesterdayCount = yesterdayCountLst.get(i);
				}
			}

			if (yesterdayCount == null || yesterdayCount == "") {
				countLst.put("Yesterday", "0");
			} else {
				countLst.put("Yesterday", yesterdayCount.toString());
			}

		} catch (Exception e) {
			log.error("ERROR", e);
		} catch (Throwable th) {
			log.error("ERROR", th);
		}
		return countLst;
	}

	@Override
	public String getFileNameByRequestNo(String requestNo) {
		log.info("Inside getFileNameByRequestNo");
		String fileName = null;
		List<Ftp_Service_Request> ftpServiceLst = new ArrayList<>();
		try {

			ftpServiceLst = fileDao.getFileNameByRequestNo(requestNo);

			for (Ftp_Service_Request fsr : ftpServiceLst) {
				fileName = fsr.getRESP_FILE_NAME();
			}

		} catch (Exception e) {
			log.error("ERROR", e);
		} catch (Throwable th) {
			log.error("ERROR", th);
		}
		return fileName;
	}

	@Override
	public FileDetailsModel getFileDetails(String sourceMachine, String startDate, String endDate) {
		log.info("Inside getFileDetails");
		List<Ftp_Service_Request> serviceReqLst = new ArrayList<>();
		FileDetailsModel file = new FileDetailsModel();

		List<Map<String, String>> sendDataLst = new ArrayList<>();
		List<Map<String, String>> reciveDataLst = new ArrayList<>();
		try {

			SimpleDateFormat l_format = new SimpleDateFormat("dd-MM-yy hh:mm:ss a");
			Date l_formatedstartDate = l_format.parse(startDate);
			Date l_formatedendDate = l_format.parse(endDate);
			serviceReqLst = fileDao.fetchFtpServiceRequest(sourceMachine, l_formatedstartDate, l_formatedendDate);

			for (Ftp_Service_Request fsr : serviceReqLst) {

				Map<String, String> sendDataMap = new HashMap<>();

				sendDataMap.put("requestNo", Utils.safeString(fsr.getREQUEST_NO()));
				sendDataMap.put("sourceFileStatus", fsr.getPROCESSING_STATUS());
				sendDataMap.put("sourceFileName", fsr.getSOURCE_FILE_NAME());
				sendDataMap.put("executionDate", Utils.convertDateFormat(fsr.getREQUEST_EXECUTION_TIME(), "dd MMM, yyyy hh:mm:ss"));
				sendDataMap.put("sourceMachineName", fsr.getSOURCE_MACHINE_NAME());

				sendDataLst.add(sendDataMap);

			}
			file.setSendData(sendDataLst);

			serviceReqLst = new ArrayList<>();
			serviceReqLst = fileDao.fetchFtpServiceRequestByDestMachine(sourceMachine, l_formatedstartDate,
					l_formatedendDate);

			for (Ftp_Service_Request fsr : serviceReqLst) {

				Map<String, String> reciveDataMap = new HashMap<>();

				reciveDataMap.put("requestNo", Utils.safeString(fsr.getREQUEST_NO()));
				reciveDataMap.put("destFileStatus", fsr.getPROCESSING_STATUS());
				reciveDataMap.put("destFileName", fsr.getDEST_FILE_NAME());
				reciveDataMap.put("destMachineName", fsr.getDEST_MACHINE_NAME());
				reciveDataMap.put("executionDate", Utils.convertDateFormat(fsr.getREQUEST_EXECUTION_TIME(), "dd MMM, yyyy hh:mm:ss"));

				reciveDataLst.add(reciveDataMap);
			}

			file.setReceivedData(reciveDataLst);

		} catch (Exception e) {
			log.error("ERROR", e);
		} catch (Throwable th) {
			log.error("ERROR", th);
		}
		return file;
	}

	@Override
	public FileDetailsModel getFileDetailsByReqNo(String requestNo) {
		log.info("Inside getFileDetailsByReqNo");

		List<Ftp_Service_Request> serviceReqLst = new ArrayList<>();
		FileDetailsModel file = new FileDetailsModel();
		try {
			serviceReqLst = fileDao.getServiceDetailsByReqNo(requestNo);

			for (Ftp_Service_Request fse : serviceReqLst) {
				file.setRequestNo(Utils.safeString(fse.getREQUEST_NO()));
				file.setResponseFileCount(Utils.safeString(fse.getRESP_FILE_COUNT()));
				file.setResponseFileName(fse.getRESP_FILE_NAME());
				file.setResponseFileSize(
						Utils.safeString(fse.getRESP_FILE_SIZE() == null ? 0 : fse.getRESP_FILE_SIZE()) + " byte");
				file.setProcessingStatus(fse.getPROCESSING_STATUS());
				file.setLastUpdateTime(Utils.convertDateFormat(fse.getLAST_UPDATE_TIME(), "dd MMM, yyyy hh:mm:ss"));
			}

		} catch (Exception e) {
			log.error("ERROR", e);
		} catch (Throwable th) {
			log.error("ERROR", th);
		}
		return file;
	}

	@Override
	public List<Map<String, String>> getPendingFileCount(String agentName) {
		log.info("Inside getPendingFileCount " + agentName);

		List<Map<String, String>> responseLst = new ArrayList<>();
		try {
			responseLst = fileDao.getPendingFileCount(agentName);

		} catch (Exception e) {
			log.error("ERROR", e);
		} catch (Throwable th) {
			log.error("ERROR", th);
		}
		return responseLst;
	}

	@Override
	public List<PendingFileDtlModel> getPendingFileDtl(String agentName, String dirtPath, String pageSize,String pageNo) {
		log.info("Inside getPendingFileDtl ");
		int pageNumber = Integer.parseInt(pageNo);
		int pageSize1 = Integer.parseInt(pageSize);
		Pageable pageable = PageRequest.of(pageNumber, pageSize1,
				Sort.by("id", "agentName"));
		List<PendingFileDtlModel> respLst = new ArrayList<>();
		try {

			Page<Ftp_Pending_File_Dtl> pendingFileDtlLst = fileDao.fetchFtpPendingFileDtl(agentName, dirtPath, pageable);
			for (Ftp_Pending_File_Dtl pendFile : pendingFileDtlLst) {
				PendingFileDtlModel file = new PendingFileDtlModel();
				file.setId(pendFile.getId());
				file.setAgentName(pendFile.getAgentName());
				file.setAuthStatus(pendFile.getAuthStatus());
				file.setDirectoryPath(pendFile.getDirectoryPath());
				file.setFileName(pendFile.getFileName());
				file.setFileSize(getFileSizeConversion(pendFile.getFileSize()));
				file.setStatus(pendFile.getStatus());
				file.setDate(Utils.safeString(pendFile.getDate()));

				respLst.add(file);
			}

		} catch (Exception e) {
			log.error("ERROR", e);
		} catch (Throwable th) {
			log.error("ERROR", th);
		}
		return respLst;
	}

	private String getFileSizeConversion(Long fileSize) {
		log.debug("Inside getFileSizeConversion " + fileSize);
		String response = "";

		long byteSize = 1024;
		long kbSize = byteSize;
		long mbSize = kbSize * byteSize;
		long gbSize = mbSize * byteSize;

		try {
			if (fileSize < byteSize) {
				response = fileSize + " bytes";
			} else if (fileSize < mbSize) {
				response = String.format("%.2f KB", (double) fileSize / kbSize);
			} else if (fileSize < gbSize) {
				response = String.format("%.2f MB", (double) fileSize / mbSize);
			} else {
				response = String.format("%.2f GB", (double) fileSize / gbSize);
			}
		} catch (Exception e) {
			log.error("ERROR", e);
		} catch (Throwable th) {
			log.error("ERROR", th);
		}
		return response;
	}

	@Override
	public GraphDetailsModel fetchGraphDetails(GraphDetailsModel gdm) {
		log.info("Inside fetchGraphDetails ");
		GraphDetailsModel respModel = new GraphDetailsModel();
		List<Object[]> dashBoardLst = new ArrayList<>();
		List<Map<String, String>> errorLst = new ArrayList<>();
		List<Map<String, String>> ftdLst = new ArrayList<>();
		List<Map<String, String>> ftsOrFtaLst = new ArrayList<>();
		try {

			int days = Integer.valueOf(gdm.getRequestDays());

			if ("EDB".equals(gdm.getCategory())) {
				dashBoardLst = fileDao.getErrorDashBoard(days, gdm.getCategory());
			} else {
				dashBoardLst = fileDao.getDashBoardData(days, gdm.getCategory());
			}

			for (Object[] obj : dashBoardLst) {
				Map<String, String> map = new HashMap<>();

				if ("EDB".equals(gdm.getCategory())) {
					map.put("totalCnt", obj[0].toString());
					map.put("errorDescription", obj[1].toString());
					errorLst.add(map);
				} else {

					if ("FTD".equals(gdm.getCategory())) {

						map.put("Total File Count", obj[1].toString());
						map.put("File Not Available", obj[2].toString());
						map.put("Error", obj[3].toString());
						map.put("requestDate", obj[0].toString());

						ftdLst.add(map);

					} else if ("FTS".equals(gdm.getCategory()) || "FTA".equals(gdm.getCategory())) {

						map.put("Active", obj[2].toString());
						map.put("Inactive", obj[3].toString());
						map.put("requestDate", obj[0].toString());

						ftsOrFtaLst.add(map);
					}
					respModel.setRequestMonth(obj[4].toString());
					respModel.setRequestDate(obj[0].toString().substring(0, 10));
				}
			}

			respModel.setErrorDashBoard(errorLst);
			respModel.setFtdDashBoard(ftdLst);
			respModel.setFtsOrFtaDashBoard(ftsOrFtaLst);
			respModel.setRequestDays(Utils.safeString(days));
			respModel.setCategory(gdm.getCategory());

		} catch (Exception e) {
			log.error("ERROR", e);
		} catch (Throwable th) {
			log.error("ERROR", th);
		}
		return respModel;
	}
}
