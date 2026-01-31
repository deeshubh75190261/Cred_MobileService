package com.credentek.fantailp.commonagentcontroller;

import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.credentek.fantailp.commonagentservice.DownloadPackageService;
import com.credentek.fantailp.commonagentservice.FQDN_ResolverService;
import com.credentek.fantailp.commonagentservice.RequestService;
import com.credentek.fantailp.model.CommonRequestModel;
import com.credentek.fantailp.model.PassiveAgentModel;

@RestController
public class CommonAgentController {

	protected Logger log = LogManager.getLogger(CommonAgentController.class);

	@Autowired
	private DownloadPackageService downloadPackageService;

	@Autowired
	private FQDN_ResolverService fQDN_ResolverService;

	@Autowired
	private RequestService requestService;

	// @Autowired
	// private SendDownloadByAPIService sendDownloadByAPIService;

	@PostMapping("/getDownloadPackage")
	public ResponseEntity<byte[]> getDownloadPackage(@RequestBody CommonRequestModel commonRequestModel) {
		log.info("Inside CommonAgentController's getDownloadPackage: " + commonRequestModel);
		byte[] downloadPackageData = null;
		try {
			downloadPackageData = downloadPackageService.downloadPackage(commonRequestModel);
			return new ResponseEntity<byte[]>(downloadPackageData, HttpStatus.OK);
		} catch (Exception e) {
			log.error("ERROR: Inside CommonAgentController's getDownloadPackage", e);
			return new ResponseEntity<byte[]>(downloadPackageData, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PostMapping("/getFQDN_ResolverDtls")
	public ResponseEntity<Map<String, Object>> getFQDN_ResolverDtls(@RequestBody PassiveAgentModel passiveAgentModel) {
		log.info("Inside CommonAgentController's getFQDN_ResolverDtls: " + passiveAgentModel);
		Map<String, Object> responseMap = null;
		try {
			responseMap = fQDN_ResolverService.FQDN_ResolverAndTokenFromDB(passiveAgentModel);
		} catch (Exception e) {
			log.error("ERROR: Inside CommonAgentController's getFQDN_ResolverDtls", e);
			responseMap = new HashMap<String, Object>();
		}
		return new ResponseEntity<Map<String, Object>>(responseMap, HttpStatus.OK);
	}

	@PostMapping("/getPendingSRList")
	public ResponseEntity<String> getPendingSRList(@RequestBody CommonRequestModel commonRequestModel) {
		log.info("Inside CommonAgentController's getPendingSRList: " + commonRequestModel.getUserId());
		String responseList = "";
		try {
			responseList = requestService.getPendingSRList(commonRequestModel);
		} catch (Exception e) {
			log.error("ERROR: Inside CommonAgentController's getPendingSRList", e);
		}

		return new ResponseEntity<String>(responseList, HttpStatus.OK);
	}

	@PostMapping("/saveFtpCustServiceRequest")
	public ResponseEntity<String> saveFtpCustServiceRequest(@RequestBody CommonRequestModel commonRequestModel) {
		log.info("Inside CommonAgentController's saveFtpCustServiceRequest: " + commonRequestModel);
		Integer savedFtpCustServiceRequestID = 0;
		try {
			savedFtpCustServiceRequestID = requestService.saveFtpCustServiceRequest(commonRequestModel);
			log.info("Inside CommonAgentController's saveFtpCustServiceRequest: SavedFtpCustServiceRequestID="
					+ savedFtpCustServiceRequestID);
		} catch (Exception e) {
			log.error("ERROR: Inside CommonAgentController's getPendingSRList", e);
		}

		return new ResponseEntity<String>(String.valueOf(savedFtpCustServiceRequestID), HttpStatus.OK);
	}
}
