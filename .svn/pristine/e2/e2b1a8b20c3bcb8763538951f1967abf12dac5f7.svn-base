package com.credentek.fantailp.passiveagentcontroller;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletContext;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.credentek.fantailp.common.CryptAPI;
import com.credentek.fantailp.model.PassiveAgentModel;
import com.credentek.fantailp.passiveagentservice.PassiveAgentService;

import brave.Response;

@RestController
public class PassiveAgentController {

	protected Logger log = LogManager.getLogger(PassiveAgentController.class);

	@Autowired
	private PassiveAgentService passiveAgentService;
	
	@Autowired
	private CryptAPI cryptApi;
	
	
	private String mEncKEY = "ABCDEFGHIJKLMNOPQRSTUVWXYZqwertyuioplkjhgfdsazxcvbnm1234567890";
	
	@PostMapping("/getAgentUpgrade")
	public ResponseEntity<Map<String, String>> getAgentUpgrade(@RequestBody PassiveAgentModel ftpAgentUpgradeModel) {
		log.info("Inside PassiveAgentController's getAgentUpgrade :" + ftpAgentUpgradeModel.toString());
		Map<String, String> agentUpgradeDetails = null;
		try {
			agentUpgradeDetails = passiveAgentService.getAgentUpgradeDetails(ftpAgentUpgradeModel);
		} catch (Exception e) {
			log.error("ERROR: Inside PassiveAgentController's getAgentUpgrade", e);
			agentUpgradeDetails = new HashMap<String, String>();
		}
		return new ResponseEntity<Map<String, String>>(agentUpgradeDetails, HttpStatus.OK);
	}

	@PostMapping("/getDateTime")
	public ResponseEntity<Map<String, Object>> getDateTime(@RequestBody PassiveAgentModel passiveAgentModel) {
		log.info("Inside PassiveAgentController's getDateTime :" + passiveAgentModel);
		Map<String, Object> response = new HashMap<>();
		try {
			response = passiveAgentService.getDateTimeAndTokenFromDB(passiveAgentModel);
		} catch (Exception e) {
			log.error("ERROR: Inside DateTimeController's getDateTime", e);
		}
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
	}

	@PostMapping("/getFLSHData")
	public ResponseEntity<Map<String, Object>> getFLSHData(@RequestBody PassiveAgentModel passiveAgentModel) {
		log.info("Inside FLSHDataController's getFLSHData :" + passiveAgentModel);
		Map<String, Object> response = new HashMap<>();
		try {
			response = passiveAgentService.getFLSHDataAndTokenFromDB(passiveAgentModel);
		} catch (Exception e) {
			log.error("ERROR: Inside PassiveAgentController's getFLSHData", e);
		}
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
	}

	@PostMapping("/getHealthCheckDtls")
	public ResponseEntity<String> getHealthCheckDtls(@RequestBody PassiveAgentModel passiveAgentModel) {
		log.info("Inside PassiveAgentController's getHealthCheckDtls :");
		String healthCheckStatus = null;
		try {
			healthCheckStatus = passiveAgentService.getHealthCheck(passiveAgentModel.getMachineName());
		} catch (Exception e) {
			log.error("ERROR: Inside PassiveAgentController's getHealthCheckDtls", e);
		}
		return new ResponseEntity<String>(healthCheckStatus, HttpStatus.OK);
	}

	@PostMapping("/getRequestIdDtls")
	public ResponseEntity<Map<String, Object>> getRequestIdDtls(@RequestBody PassiveAgentModel passiveAgentModel) {
		log.info("Inside PassiveAgentController's getRequestIdDtls :" + passiveAgentModel);
		Map<String, Object> response = new HashMap<>();
		try {
			response = passiveAgentService.getRequestId(passiveAgentModel);
		} catch (Exception e) {
			log.error("ERROR: Inside PassiveAgentController's getRequestIdDtls", e);
		}
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
	}

	@PostMapping("/getscheduleDetails")
	public ResponseEntity<Map<String, Object>> getscheduleDetails(@RequestBody PassiveAgentModel ftpAgentUpgradeModel) {
		log.info("Inside PassiveAgentController's getscheduleDetails :" + ftpAgentUpgradeModel.toString());
		Map<String, Object> scheduleDetails = null;
		try {
			scheduleDetails = passiveAgentService.getScheduleDetails(ftpAgentUpgradeModel);
		} catch (Exception e) {
			log.error("ERROR: Inside PassiveAgentController's getscheduleDetails", e);
			scheduleDetails = new HashMap<String, Object>();
		}
		return new ResponseEntity<Map<String, Object>>(scheduleDetails, HttpStatus.OK);
	}

	@PostMapping("/getUpdateAgentInfo")
	public ResponseEntity<String> getUpdateAgentInfo(@RequestBody PassiveAgentModel passiveAgentModel) {
		log.info("Inside PassiveAgentController's getUpdateAgentInfo: " + passiveAgentModel);
		String status = "";
		try {
			boolean updateAgentInfoStatus = passiveAgentService.getUpdateAgentInfo(passiveAgentModel);
			if (updateAgentInfoStatus) {
				status = "Successfully Updated";
			} else {
				status = "Failed to Update";
			}
		} catch (Exception e) {
			log.error("ERROR: Inside PassiveAgentController's getUpdateAgentInfo, ", e);
		}
		return new ResponseEntity<String>(status, HttpStatus.OK);
	}

	@PostMapping("/getupdateFilesDtlStatus")
	public ResponseEntity<String> getupdateFilesDtlStatus(@RequestBody PassiveAgentModel passiveAgentModel) {
		log.info("Inside PassiveAgentController's getupdateFilesDtlStatus: " + passiveAgentModel);
		String updateFilesDtlStatus = "";
		try {
			updateFilesDtlStatus = passiveAgentService.UpdateFilesDtlStatus(passiveAgentModel);
		} catch (Exception e) {
			log.error("ERROR: Inside PassiveAgentController's getupdateFilesDtlStatus, ", e);
		}
		return new ResponseEntity<String>(updateFilesDtlStatus, HttpStatus.OK);
	}

	@PostMapping("/getStatProcessingDtls")
	public ResponseEntity<Map<String, Object>> getStatProcessingDtls(@RequestBody PassiveAgentModel passiveAgentModel) {
		log.info("Inside PassiveAgentController's getStatProcessingDtls: " + passiveAgentModel);
		Map<String, Object> statProcessingDtlsMap = null;
		try {
			statProcessingDtlsMap = passiveAgentService.statProcessing(passiveAgentModel);
		} catch (Exception e) {
			log.error("ERROR: Inside PassiveAgentController's getStatProcessingDtls", e);
			statProcessingDtlsMap = new HashMap<String, Object>();
		}
		return new ResponseEntity<Map<String, Object>>(statProcessingDtlsMap, HttpStatus.OK);
	}
	
	@PostMapping("/Authentication")
	public ResponseEntity<String> getAuthentication(@RequestBody String massage) {
		log.info("Inside LogInController's getAuthenticate: " + massage);
		
		String str = "-----BEGIN PUBLIC KEY-----" + 
				"MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEApdxvGIlsh35YaEe4i4DC" + 
				"GaWz/brLz4QgSKs0HFFMFnFWiyFPjqI1lTLZ8Jfr7mPVsv0NOsS98SipsVZME7xz" + 
				"Ybq9s/ynk/WISqFn2qlUg4Y6qRmOlNWuDYvSD9RuLEOwlG0R9IxV0h2Hu6t0AHHB" + 
				"zVQSzXmUUH+EA6UAEarodzVx/C2G+7X4Lc0i0ncCz8cn2mqZbRt0QxLLfWDOymE8" + 
				"ZlqdrFN+E3f4aF1RG1Cms3auphNEB9Xt4DAbqzPhTXYQV2gmwgXy3LxteXfeJl8N" + 
				"U7RL3IL89DZrFLAX2bW2HVXMCxqTJgl1IFOdrcI8Xp4NwfRsAJr/dlgOMZ9nreX+" + 
				"gwIDAQAB" + 
				"-----END PUBLIC KEY-----";
		try {

			
			
			return new ResponseEntity<String>(str, HttpStatus.OK);
		} catch (Exception ex) {
			log.error("ERROR: Inside LogInController's getAuthenticate", ex);
			return new ResponseEntity<String>(str, HttpStatus.BAD_REQUEST);
		}
	}
	
	@PostMapping("/getHandShakeDts")
	public ResponseEntity<Map<String, Object>> getHandShakeDts(@RequestBody PassiveAgentModel passiveAgentModel) {
		log.info("Inside PassiveAgentController's getHandShakeDts: " + passiveAgentModel);
		Map<String, Object> handShakeDtlsMap = null;
		try {
			handShakeDtlsMap = passiveAgentService.handShake(passiveAgentModel);
		} catch (Exception e) {
			log.error("ERROR: Inside PassiveAgentController's getHandShakeDts", e);
			handShakeDtlsMap = new HashMap<String, Object>();
		}
		return new ResponseEntity<Map<String, Object>>(handShakeDtlsMap, HttpStatus.OK);
	}
	
	
	@PostMapping("/checkConsoleUpgrd")
	public ResponseEntity<PassiveAgentModel> checkConsoleUpgrd(@RequestBody PassiveAgentModel passiveAgentModel) {
		log.info("Inside PassiveAgentController's checkConsoleUpgrd: " + passiveAgentModel.getMachineName());
		PassiveAgentModel respObj = new PassiveAgentModel();
		try {
			respObj = passiveAgentService.checkConsoleUpgrd(passiveAgentModel.getMachineName());
		} catch (Exception e) {
			log.error("ERROR: Inside PassiveAgentController's checkConsoleUpgrd", e);
			respObj = new PassiveAgentModel();
		}
		return new ResponseEntity<PassiveAgentModel>(respObj, HttpStatus.OK);
	}
	
	
	@PostMapping("/upgradeMGVesion")
	public ResponseEntity<Map<String,String>> upgradeMGVersion(@RequestBody Map<String,String> inputData) {
		log.info("Inside upgradeMGVersion: " + inputData);
		Map<String,String> respMap = new HashMap<String, String>();
		try {
			String agentName=inputData.get("agentName");
			String mgUpgrdVersion = inputData.get("mgUpgrdVersion");
			String resp = passiveAgentService.upgradeMGVersion(agentName,mgUpgrdVersion);
			
			respMap.put("response", resp);
		} catch (Exception e) {
			log.error("ERROR: Inside upgradeMGVersion", e);
			respMap.put("response", "Something went wrong");
		}
		return new ResponseEntity<Map<String,String>>(respMap, HttpStatus.OK);
	}
	
	@PostMapping("/downloadZipFile")
	public ResponseEntity<byte[]> downloadZipFiles(@RequestBody Map<String,String> inputData) {
		log.info("Inside downloadZipFiles Method "+inputData);
		try {
			byte[] zipFile = passiveAgentService.getZipByteArray(inputData);
			
			if (zipFile == null) {
				return new ResponseEntity<byte[]>(zipFile, HttpStatus.OK);
			}
			
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
			headers.setContentDispositionFormData("attachment", "pdfs.zip");
			headers.setContentLength(zipFile.length);

			return new ResponseEntity<byte[]>(zipFile, headers, HttpStatus.OK);
		} catch (Exception e) {
			log.info("Exception : ", e);
			return new ResponseEntity<byte[]>(HttpStatus.INTERNAL_SERVER_ERROR);
		} catch (Throwable e) {
			log.info("Exception : ", e);
			return new ResponseEntity<byte[]>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@PostMapping("/HealthCheck")
	public ResponseEntity<String> updateHealthCheckDtl(@RequestBody String inputData) {
		log.info("Inside PassiveAgentController's updateHealthCheckDtl : ");
		String healthCheckStatus = null;
		try {
			String[] res = inputData.split("&");
			String splitData = res[0];
			String[] lAgentNameTemp = splitData.split("=");
			String lAgentName = lAgentNameTemp[1];

			String lAgenEncKey = cryptApi.getMessageDigest(mEncKEY.substring(0, 32));

			String pAgentName = cryptApi.decryptString(lAgentName, lAgentName.length(), "", 0, lAgenEncKey);

			String allPassiveAgentData = res[1];
			String l_encryptKey = pAgentName + mEncKEY;

			// String passiveAgentDataKey="APARNA_PASSIVEABCDEFGHIJKLMNOPQR";
			String passiveAgentDataKey = cryptApi.getMessageDigest(l_encryptKey.substring(0, 32));

			String passiveAgentData = cryptApi.decryptString(
					allPassiveAgentData.substring(0, allPassiveAgentData.length() - 1),
					allPassiveAgentData.length() - 1, "", 0, passiveAgentDataKey);

			healthCheckStatus = passiveAgentService.updateHealthCheckDtl(passiveAgentData, pAgentName);
			
		} catch (Exception e) {
			log.error("ERROR: Inside PassiveAgentController's updateHealthCheckDtl", e);
		}
		return new ResponseEntity<String>(healthCheckStatus, HttpStatus.OK);
	}
	
//	@PostMapping("/flistCheck")
//	public ResponseEntity<String> saveFileListDtl(@RequestBody Map<String,String> inputData) {
//		log.info("Inside PassiveAgentController's saveFileListDtl : ");
//		String fileCheckStatus = null;
//		String result = inputData.get("inputData");
//		try {
//			String[] res = result.split("&");
//			String lAgentName1 = res[0];
//			String[] lAgentNameTemp = lAgentName1.split("=");
//			String lAgentName = lAgentNameTemp[1];			
//
//			String lAgenEncKey = cryptApi.getMessageDigest(mEncKEY.substring(0, 32));
//
//			String pAgentName = cryptApi.decryptString(lAgentName, lAgentName.length(), "", 0, lAgenEncKey);
//			
//			String allFileDtl = res[1];
//			String l_encryptKey = pAgentName + mEncKEY;
//
//			String passiveAgentDataKey = cryptApi.getMessageDigest(l_encryptKey.substring(0, 32));
//
//			String filesDetail = cryptApi.decryptString(allFileDtl.substring(0, allFileDtl.length() - 1),allFileDtl.length() - 1, "", 0, passiveAgentDataKey);
//			
//			String[] dirpathTemp = filesDetail.split("PATH:");
//			String dirPath = dirpathTemp[1];
//			
//			String[] details = filesDetail.split("\\|");
//			Map<String, String> fileDetailsMap = new HashMap<String, String>();
//			
//			for (String singleFileDetail : details) 
//			{
//				if (singleFileDetail.contains("~")) 
//				{
//					String[] fileDetailsSplit = singleFileDetail.split("~");
//					fileDetailsMap.put(fileDetailsSplit[0], fileDetailsSplit[1]);
//				}
//			}
//						
//			fileCheckStatus = passiveAgentService.saveFileListDtlService(fileDetailsMap,dirPath,pAgentName);
//			log.info("PassiveAgentController's saveFileListDtl handler : " + fileCheckStatus);
//
//		} catch (Exception e) {
//			log.error("ERROR: Inside PassiveAgentController's saveFileListDtl", e);
//		}
//		return new ResponseEntity<String>(fileCheckStatus, HttpStatus.OK);
//	}
	
	@PostMapping("/FlistCheck")
	public ResponseEntity<String> saveFileListDtl(@RequestBody String inputData) {
		log.info("Inside PassiveAgentController's saveFileListDtl : ");
		String fileCheckStatus = null;
		
		try {
			String[] res = inputData.split("&");
			String lAgentName1 = res[0];
			String[] lAgentNameTemp = lAgentName1.split("=");
			String lAgentName = lAgentNameTemp[1];			

			String lAgenEncKey = cryptApi.getMessageDigest(mEncKEY.substring(0, 32));

			String pAgentName = cryptApi.decryptString(lAgentName, lAgentName.length(), "", 0, lAgenEncKey);
			
			String allFileDtl = res[1];
			String lEncryptKey = pAgentName + mEncKEY;

			String passiveAgentDataKey = cryptApi.getMessageDigest(lEncryptKey.substring(0, 32));

			String filesDetail = cryptApi.decryptString(allFileDtl.substring(0, allFileDtl.length() - 1),allFileDtl.length() - 1, "", 0, passiveAgentDataKey);
			
			String[] dirpathTemp = filesDetail.split("PATH:");
			String dirPath = dirpathTemp[1];
			
			String[] details = filesDetail.split("\\|");
			Map<String, String> fileDetailsMap = new HashMap<String, String>();
			
			for (String singleFileDetail : details) 
			{
				if (singleFileDetail.contains("~")) 
				{
					String[] fileDetailsSplit = singleFileDetail.split("~");
					fileDetailsMap.put(fileDetailsSplit[0], fileDetailsSplit[1]);
				}
			}
						
			fileCheckStatus = passiveAgentService.saveFileListDtlService(fileDetailsMap,dirPath,pAgentName);
			log.info("PassiveAgentController's saveFileListDtl handler : " + fileCheckStatus);			

		} catch (Exception e) {
			log.error("ERROR: Inside PassiveAgentController's saveFileListDtl", e);
		}
		return new ResponseEntity<String>(fileCheckStatus, HttpStatus.OK);
	}
}
