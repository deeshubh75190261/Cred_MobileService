package com.credentek.fantailp.commonagentservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.credentek.fantailp.common.Utils;
import com.credentek.fantailp.commonagentcontroller.LicenseKeyController;
import com.credentek.fantailp.commonagentdao.LicenseKeyDao;
import com.credentek.fantailp.dao.AgentDao;
import com.credentek.fantailp.entity.Com_Gen_Param_Mst;
import com.credentek.fantailp.entity.Ftp_Agent_Mst;
import com.credentek.fantailp.model.LicenseKeyModel;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Service
public class LicenseKeyServiceImpl implements LicenseKeyService {

	protected Logger log = LogManager.getLogger(LicenseKeyController.class);

	@Autowired
	private LicenseKeyDao licKeyDao;
	
	@Autowired
	private AgentDao agentDao;

	@Override
	public LicenseKeyModel getNewLicenseKey(String machineName) {
		log.info("Inside getNewLicenseKey. machineName :-" + machineName);
		LicenseKeyModel licKey = new LicenseKeyModel();
		String newKey = "";
		try {
			List<Ftp_Agent_Mst> lst = new ArrayList<>();
			
			lst = licKeyDao.fetchFtpAgentMst(machineName);
			
			for(Ftp_Agent_Mst agent : lst) {
				newKey = agent.getNEW_LICENSED_KEY();
			}
			
			licKey.setNewLicenseKey(newKey);
			licKey.setErrorMsg("Success");

		} catch (Exception e) {
			log.error("ERROR getNewLicenseKey", e);
		} catch (Throwable e) {
			log.error("ERROR getNewLicenseKey", e);
		}
		return licKey;
	}

	@Override
	public LicenseKeyModel checkAgentKeyDueDate(String machineName) {
		log.info("Inside checkAgentKeyDueDate. machineName :-" + machineName);
		LicenseKeyModel licKey = new LicenseKeyModel();
		Date lastRenewDate=null;
		try {
			
			List<Ftp_Agent_Mst> agentList = licKeyDao.fetchFtpAgentMst(machineName);
			for(Ftp_Agent_Mst agentMst : agentList) {
				lastRenewDate =Utils.stringToDate(Utils.safeString(agentMst.getLAST_KEY_RENEW_DATE()), "yyyy-MM-dd HH:mm:ss");
			}
			
			long systemDateTime = System.currentTimeMillis();
			
			String renewKeyFreq = agentDao.loadParamMst("RENEW_KEY_FREQUENCY");
			
			if(lastRenewDate == null || (systemDateTime - lastRenewDate.getTime()>= (Utils.safeLong(renewKeyFreq) * 24 * 60 * 60 * 1000))) {
				licKey.setLicenseKeyDue(true);
			}else {
				licKey.setLicenseKeyDue(false);
			}
			
			licKey.setErrorMsg("Success");
			
		}catch (Exception e) {
			log.error("ERROR checkAgentKeyDueDate", e);
		} catch (Throwable e) {
			log.error("ERROR checkAgentKeyDueDate", e);
		}
		return licKey;
	}

	@Override
	public LicenseKeyModel agentKeyUpgradeThirdParty(String machineName, String encryptionKey) {
		log.info("Inside agentKeyUpgradeThirdParty. machineName :-" + machineName);
		LicenseKeyModel licKey = new LicenseKeyModel();
		String response="";
		try {
			
			int upgrdCount = licKeyDao.getKeyUpgrdCount(encryptionKey);
			
			if(upgrdCount == 0) {
				response = licKeyDao.upgrdAgentKey(encryptionKey,machineName);
				licKey.setErrorMsg(response);
			}else {
				licKey.setErrorMsg("Key already in Use.");
			}
			
		}catch (Exception e) {
			log.error("ERROR agentKeyUpgradeThirdParty", e);
		} catch (Throwable e) {
			log.error("ERROR agentKeyUpgradeThirdParty", e);
		}
		return licKey;
	}

	@Override
	public LicenseKeyModel agentKeyUpgrd(String machineName) {
		log.info("Inside agentKeyUpgrd. MachineName -"+machineName);
		LicenseKeyModel licKey=  new LicenseKeyModel();
		
		String agentKey =machineName;
		String errorMsg="";
		boolean upgradeFlag =false;
		String key="SUCCESS";
		try {
			
			agentKey = agentKey +"ABCDEFGHIJKLMNOPQRSTUVWXYZqwertyuioplkjhgfdsazxcvbnm1234567890";
			agentKey = agentKey.substring(0,32);
			
			agentKey = Utils.getMessageDigest(agentKey);
			
			agentKey = Utils.decryptString(key, key.length(), "", 0, agentKey);
			
			String renewKeyFreq = agentDao.loadParamMst("RENEW_KEY_FREQUENCY");
			
			Date l_newDate = Utils.AddDay(new Date(), Integer.valueOf(renewKeyFreq));
			
			String resp =licKeyDao.updateAgentKey(agentKey,l_newDate,machineName);
			
			if("SUCCESS".equals(resp)) {
				errorMsg = "Key Upgrade Successfully.";
				upgradeFlag =true;
			}else {
				errorMsg = "Something went wrong";
				upgradeFlag =false;
			}
			
		}catch (Exception e) {
			log.error("ERROR agentKeyUpgrd", e);
			errorMsg = "Something went wrong";
		} catch (Throwable e) {
			log.error("ERROR agentKeyUpgrd", e);
			errorMsg = "Something went wrong";
		}
		
		licKey.setErrorMsg(errorMsg);
		licKey.setAgentLicenceKeyUpgrade(upgradeFlag);
		
		return licKey;
	}

}