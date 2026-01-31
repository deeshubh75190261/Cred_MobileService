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

import com.credentek.fantailp.entity.Ftp_Agent_Mst;
import com.credentek.fantailp.entity.Ftp_User_Mst;
import com.credentek.fantailp.model.AgentHeartBeatModel;
import com.credentek.fantailp.model.AgentModel;
import com.credentek.fantailp.model.CommonRequestModel;
import com.credentek.fantailp.model.CustSerReqModel;
import com.credentek.fantailp.model.NotificationModel;
import com.credentek.fantailp.service.AgentService;

@RestController
public class AgentController {

	protected Logger log = LogManager.getLogger(AgentController.class);

	@Autowired
	private AgentService agentService;

	@PostMapping("/validateUser")
	public ResponseEntity<Ftp_User_Mst> validateUser(@RequestBody Map<String, String> inputData) {
		log.info("Inside validateUser :" + inputData);

		String result = null;
		Ftp_User_Mst responseMap = new Ftp_User_Mst();
		try {
			String userId = inputData.get("userID");
			String password = inputData.get("password");
			// result = agentService.validateUser(userId,password);

		} catch (Exception e) {
			log.error("ERROR: Inside validateUser", e);

		}
		return new ResponseEntity<Ftp_User_Mst>(responseMap, HttpStatus.OK);
	}

	@PostMapping("/getAgentInfo")
	public ResponseEntity<?> getAgentInfo(@RequestBody Map<String, String> inputData) {
		AgentModel agent = new AgentModel();
		log.info("Inside getAgentInfo :" + inputData.toString());
		try {
			String agentId = inputData.get("agent_Id");
			agent = agentService.getAgentInfo(agentId);
			if(agent!=null && agent.getAgentId()!=null) {
				return new ResponseEntity<AgentModel> (agent, HttpStatus.OK);
			}else {
				return new ResponseEntity<String> ("No Data Available",HttpStatus.OK);
			}
		} catch (Exception e) {
			log.error("ERROR: Inside getAgentInfo", e);
			return new ResponseEntity<String> ("Error Occured",HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PostMapping("/getAgentList")
	public ResponseEntity<List<AgentModel>> getAgentlist(@RequestBody Map<String, String> inputData) {
		List<AgentModel> agent = new ArrayList<AgentModel>();
		log.info("Inside getAgentInfo :");

		try {
			String userID = "";
			String userAgentRoll = "";

			if (inputData.containsKey("userID")) {
				userID = inputData.get("userID");
			}
			if (inputData.containsKey("userAgentRoll")) {
				userAgentRoll = inputData.get("userAgentRoll");
			}

			agent = agentService.getAgentlist(userID, userAgentRoll);

		} catch (Exception e) {
			log.error("ERROR: Inside getAgentInfo", e);
			agent = new ArrayList<AgentModel>();
		}
		return new ResponseEntity<List<AgentModel>>(agent, HttpStatus.OK);
	}

	@PostMapping("/fetchServerSourceAndDestination")
	public ResponseEntity<String> fetchServerSourceAndDestination() {
		log.info("Inside fetchServerSourceAndDestination :");

		try {

		} catch (Exception e) {
			log.error("ERROR: Inside fetchServerSourceAndDestination", e);

		}
		return new ResponseEntity<String>("", HttpStatus.OK);
	}

	@PostMapping("/getHeartBeatData")
	public ResponseEntity<List<AgentModel>> getHeartBeatData(@RequestBody AgentHeartBeatModel agentList) {
		log.info("Inside getHeartBeatData :");
		List<AgentModel> returnList = new ArrayList<AgentModel>();
		try {

			returnList = agentService.getHeartBeatDetails(agentList);

		} catch (Exception e) {
			log.error("ERROR: Inside getHeartBeatData", e);

		}
		return new ResponseEntity<List<AgentModel>>(returnList, HttpStatus.OK);
	}

	@PostMapping("/getSRRequestDetails")
	public ResponseEntity<Map<String, String>> getSRRequestDetails(@RequestBody Map<String, String> inputData) {
		log.info("Inside getSRRequestDetails :" + inputData);

		Map<String, String> resultMap = new HashMap<String, String>();
		String result = "";
		try {

			String agentName = inputData.get("agentName");
			String userID = inputData.get("userID");
			String title = inputData.get("title");
			String description = inputData.get("description");

			result = agentService.getSRRequestDetails(agentName, userID, title, description);

			if ("Success".equals(result)) {
				resultMap.put("response", "SR Details download mail send to your provided mail ID.");
			} else {
				resultMap.put("response", "Something wents wrong!");
			}

			log.info("Exit from getSRRequestDetails :" + resultMap);
		} catch (Exception e) {
			log.error("ERROR: Inside getSRRequestDetails", e);
			resultMap.put("response", "Something wents wrong!");

		}
		return new ResponseEntity<Map<String, String>>(resultMap, HttpStatus.OK);
	}

	@PostMapping("/getPendingSRRequestDetails")
	public ResponseEntity<List<CustSerReqModel>> getPendingSRRequestDetails(
			@RequestBody Map<String, String> inputData) {
		log.info("Inside getPendingSRRequestDetails :" + inputData);

		List<CustSerReqModel> resultLst = new ArrayList<>();

		try {

			String userID = inputData.get("user_Id");
			resultLst = agentService.getPendingSRList(userID);

			log.info("Exit from getPendingSRRequestDetails :" + resultLst);
		} catch (Exception e) {
			log.error("ERROR: Inside getPendingSRRequestDetails", e);
		}
		return new ResponseEntity<List<CustSerReqModel>>(resultLst, HttpStatus.OK);
	}

	@PostMapping("/getNotificationSubject")
	public ResponseEntity<List<NotificationModel>> getNotificationSubject(@RequestBody Map<String, String> inputData) {
		log.info("Inside getNotificationSubject :" + inputData);

		NotificationModel resultLst = new NotificationModel();
		List<NotificationModel> n = new ArrayList<>();

		try {

			String userID = inputData.get("user_Id");
			n = agentService.getNotificationTopic(userID);

			log.info("Exit from getNotificationSubject :" + resultLst);
		} catch (Exception e) {
			log.error("ERROR: Inside getNotificationSubject", e);
		}
		return new ResponseEntity<List<NotificationModel>>(n, HttpStatus.OK);
	}

	@PostMapping("/updateNotificationTopic")
	public ResponseEntity<Map<String, String>> updateNotificationTopic(@RequestBody List<NotificationModel> inputData) {
		log.info("Inside updateNotificationTopic :" + inputData.size());

		Map<String, String> resultMap = new HashMap<>();

		try {

			String response = agentService.updateNotificationTopic(inputData);

			if (response == null || "".equals(response) || response.isEmpty()) {
				response = "Something went wrong!";
			}

			resultMap.put("response", response);

			log.info("Exit from updateNotificationTopic." + response);
		} catch (Exception e) {
			resultMap.put("response", "Something went wrong!");
			log.error("ERROR: Inside updateNotificationTopic", e);
		}
		return new ResponseEntity<Map<String, String>>(resultMap, HttpStatus.OK);
	}

	@PostMapping("/getFilePathList")
	public ResponseEntity<List<Ftp_Agent_Mst>> getFileList(@RequestBody Map<String, String> inputData) {
		List<Ftp_Agent_Mst> agent = new ArrayList<>();
		log.info("Inside getFileList :" + inputData.toString());

		try {
			String agentId = inputData.get("agent_Id");
			agent = agentService.getFileList(agentId);

		} catch (Exception e) {
			log.error("ERROR: Inside getAgentInfo", e);
			agent = new ArrayList<>();
		}
		return new ResponseEntity<List<Ftp_Agent_Mst>>(agent, HttpStatus.OK);
	}

	@PostMapping("/getGeneratePin")
	public ResponseEntity<Map<String, String>> getGeneratePin(@RequestBody Map<String, String> inputData) {
		Map<String, String> responseMap = new HashMap<>();
		try {

			String userID = inputData.get("userId");

			ResponseEntity<String> generatedPin = agentService.generateAndSavePin(userID);

			if (generatedPin != null) {
				responseMap.put("status", "SUCCESS");
				return new ResponseEntity<>(responseMap, HttpStatus.OK);
			} else {
				responseMap.put("status", "FAIL");
				return new ResponseEntity<>(responseMap, HttpStatus.INTERNAL_SERVER_ERROR);
			}
		} catch (Exception e) {
			responseMap.put("error", "Something went wrong!");
			return new ResponseEntity<>(responseMap, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PostMapping("/fileVerify")
	public ResponseEntity<Map<String, String>> fileAuthorizationByOTP(
			@RequestBody CommonRequestModel commonRequestModel) {
		log.info("Inside FileController's fileAuthorizationByOTP: OTP=" + commonRequestModel.getOtp() + ", UserName="
				+ commonRequestModel.getUserName() + ", FileId's=" + commonRequestModel.getFilesIdList());
		Map<String, String> response = new HashMap<>();
		try {
			String fileAuthorizationStatus = "FAILED";
			if (commonRequestModel != null) {
				String pin = commonRequestModel.getPin();
				String userId = commonRequestModel.getUserId();
				List<Long> fileIdList = commonRequestModel.getFilesIdList();
				fileAuthorizationStatus = agentService.getFileAuthorizationStatus(userId, pin, fileIdList);
			}
			response.put("status", fileAuthorizationStatus);

			return new ResponseEntity<>(response, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error occurred", e);
			response.put("status", "FAILED");
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
