package com.credentek.fantailp.commonagentcontroller;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.credentek.fantailp.common.Utils;
import com.credentek.fantailp.commonagentservice.LicenseKeyService;
import com.credentek.fantailp.model.LicenseKeyModel;

@RestController
public class LicenseKeyController {
	
	protected Logger log = LogManager.getLogger(LicenseKeyController.class);
	
	@Autowired
	private LicenseKeyService keyService;
	
	@PostMapping("/newLicenseKey")
	public ResponseEntity<LicenseKeyModel> newLicenseKey(@RequestBody Map<String, String> inputData) {
		log.info("Inside newLicenseKey :" + inputData);

		LicenseKeyModel resultMap = new LicenseKeyModel();
		try {
			String machineName = inputData.get("machineName");
			
			resultMap = keyService.getNewLicenseKey(machineName);

			log.info("Exit from newLicenseKey :" + resultMap);
		} catch (Exception e) {
			log.error("ERROR: Inside newLicenseKey", e);

		}
		return new ResponseEntity<LicenseKeyModel>(resultMap, HttpStatus.OK);
	}
	
	@PostMapping("/agentKeyUpgrade")
	public ResponseEntity<LicenseKeyModel> agentKeyUpgrd(@RequestBody Map<String, String> inputData) {
		log.info("Inside checkAgentKeyDueDate :" + inputData);

		LicenseKeyModel licKey = new LicenseKeyModel();
		try {
			String machineName = inputData.get("machineName");
			
			licKey = keyService.agentKeyUpgrd(machineName);

			log.info("Exit from checkAgentKeyDueDate");
		} catch (Exception e) {
			log.error("ERROR: Inside checkAgentKeyDueDate", e);

		}
		return new ResponseEntity<LicenseKeyModel>(licKey, HttpStatus.OK);
	}
	
	@PostMapping("/checkAgentKeyDueDate")
	public ResponseEntity<LicenseKeyModel> checkAgentKeyDueDate(@RequestBody Map<String, String> inputData) {
		log.info("Inside checkAgentKeyDueDate :" + inputData);

		LicenseKeyModel licKey = new LicenseKeyModel();
		try {
			String machineName = inputData.get("machineName");
			
			licKey = keyService.checkAgentKeyDueDate(machineName);

			log.info("Exit from checkAgentKeyDueDate");
		} catch (Exception e) {
			log.error("ERROR: Inside checkAgentKeyDueDate", e);

		}
		return new ResponseEntity<LicenseKeyModel>(licKey, HttpStatus.OK);
	}

	
	@PostMapping("/agentKeyUpgradeThirdParty")
	public ResponseEntity<LicenseKeyModel> agentKeyUpgradeThirdParty(@RequestBody Map<String, String> inputData) {
		log.info("Inside agentKeyUpgradeThirdParty :" + inputData);

		LicenseKeyModel licKey = new LicenseKeyModel();
		try {
			String machineName = inputData.get("machineName");
			String encryptionKey = inputData.get("encryptionKey");
			
			licKey = keyService.agentKeyUpgradeThirdParty(machineName,encryptionKey);

			log.info("Exit from agentKeyUpgradeThirdParty");
		} catch (Exception e) {
			log.error("ERROR: Inside agentKeyUpgradeThirdParty", e);

		}
		return new ResponseEntity<LicenseKeyModel>(licKey, HttpStatus.OK);
	}
}