package com.credentek.fantailp.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.credentek.fantailp.commonagentservice.FileUploadService;
import com.credentek.fantailp.model.CommonRequestModel;
import com.credentek.fantailp.model.FileDetailsModel;
import com.credentek.fantailp.model.GraphDetailsModel;
import com.credentek.fantailp.model.PendingFileDtlModel;
import com.credentek.fantailp.service.FileService;

@RestController
public class FileController {

	protected Logger log = LogManager.getLogger(FileController.class);

	@Autowired
	private FileService fileService;

	@Autowired
	private FileUploadService fileUploadService;

	@PostMapping("/getAgentFileTransferCount")
	public ResponseEntity<Map<String, String>> getAgentFileTransferCount(@RequestBody Map<String, String> inputData) {
		Map<String, String> countLst = null;
		log.info("Inside getAgentFileTransferCount :" + inputData.toString());

		try {
			String sourceDestinationName = inputData.get("sourceDestinationName");
			String requestedDate = ""/* inputData.get("requestExecutionDate") */;

			countLst = fileService.getAgentFileTransferCount(sourceDestinationName, requestedDate);

		} catch (Exception e) {
			log.error("ERROR: Inside getAgentFileTransferCount", e);
			countLst = new HashMap<String, String>();
		}
		return new ResponseEntity<Map<String, String>>(countLst, HttpStatus.OK);
	}

	@PostMapping("/getFileName")
	public ResponseEntity<Map<String, String>> getFileName(@RequestBody Map<String, String> inputData) {
		log.info("Inside getFileName :" + inputData);

		String resultLst = null;
		Map<String, String> responseMap = new HashMap<>();
		try {
			String requestNo = inputData.get("requestNo");

			resultLst = fileService.getFileNameByRequestNo(requestNo);

			responseMap.put("fileName", resultLst);

		} catch (Exception e) {
			log.error("ERROR: Inside getFileName", e);

		}
		return new ResponseEntity<Map<String, String>>(responseMap, HttpStatus.OK);
	}

	@PostMapping("/getFileSize")
	public ResponseEntity<FileDetailsModel> getFileSize(@RequestBody Map<String, String> inputData) {
		log.info("Inside getFileSize :" + inputData);

		FileDetailsModel fileModel = new FileDetailsModel();
		try {

			String sourceMachine = inputData.get("sourceMachineName");
			String startDate = inputData.get("startDate");
			String endDate = inputData.get("endDate");

			fileModel = fileService.getFileDetails(sourceMachine, startDate, endDate);

		} catch (Exception e) {
			log.error("ERROR: Inside getFileSize", e);

		}
		return new ResponseEntity<FileDetailsModel>(fileModel, HttpStatus.OK);
	}

	@PostMapping("/getFileDetails")
	public ResponseEntity<FileDetailsModel> getFileDetails(@RequestBody Map<String, String> inputData) {
		log.info("Inside getFileDetails :" + inputData);

		FileDetailsModel responseData = new FileDetailsModel();
		try {

			String requestNo = inputData.get("requestNo");

			responseData = fileService.getFileDetailsByReqNo(requestNo);

		} catch (Exception e) {
			log.error("ERROR: Inside getFileDetails", e);

		}
		return new ResponseEntity<FileDetailsModel>(responseData, HttpStatus.OK);
	}

	@PostMapping("/getPendingFileCount")
	public ResponseEntity<List<Map<String, String>>> getPendingFileCount(@RequestBody Map<String, String> inputData) {
		log.info("Inside getPendingFileCount :" + inputData);

		List<Map<String, String>> responseLst = new ArrayList<>();
		try {
			String requestNo = inputData.get("agentName");

			responseLst = fileService.getPendingFileCount(requestNo);

		} catch (Exception e) {
			log.error("ERROR: Inside getPendingFileCount", e);

		}
		return new ResponseEntity<List<Map<String, String>>>(responseLst, HttpStatus.OK);
	}

	@PostMapping("/getPendingFileDtl")
	public ResponseEntity<List<PendingFileDtlModel>> getPendingFileDtl(@RequestBody Map<String, String> inputData) {
		log.info("Inside getPendingFileDtl :" + inputData);

		List<PendingFileDtlModel> responseLst = new ArrayList<>();
		try {
			String agentName = inputData.get("agentName");
			String dirtPath = inputData.get("directoryPath");
			String pageSize = inputData.get("limit");
			String pageNo = inputData.get("page");

			responseLst = fileService.getPendingFileDtl(agentName, dirtPath, pageSize, pageNo);

		} catch (Exception e) {
			log.error("ERROR: Inside getPendingFileDtl", e);

		}
		return new ResponseEntity<List<PendingFileDtlModel>>(responseLst, HttpStatus.OK);
	}

	@PostMapping("/statistics")
	public ResponseEntity<GraphDetailsModel> getGraphDtl(@RequestBody GraphDetailsModel gdm) {
		log.info("Inside getGraphDtl :Days :" + gdm.getRequestDays() + " Category :" + gdm.getCategory());

		GraphDetailsModel responseLst = new GraphDetailsModel();
		try {
			responseLst = fileService.fetchGraphDetails(gdm);

		} catch (Exception e) {
			log.error("ERROR: Inside getGraphDtl", e);

		}
		return new ResponseEntity<GraphDetailsModel>(responseLst, HttpStatus.OK);
	}

	@PostMapping("/getFileUploadDtls")
	public ResponseEntity<Map<String, Object>> getFileUploadDtls(@RequestBody CommonRequestModel commonRequestModel) {
		log.info("Inside DownloadPackageController's getDownloadPackage: " + commonRequestModel);
		Map<String, Object> fileUploadDtls = null;
		try {
			fileUploadDtls = fileUploadService.fileUploadAPI(commonRequestModel);
		} catch (Exception e) {
			log.error("ERROR: Inside DownloadPackageController's getDownloadPackage", e);
		}
		return new ResponseEntity<Map<String, Object>>(fileUploadDtls, HttpStatus.OK);
	}

}
