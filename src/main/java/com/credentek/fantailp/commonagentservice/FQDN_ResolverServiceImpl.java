package com.credentek.fantailp.commonagentservice;

import java.net.InetAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.credentek.fantailp.model.PassiveAgentModel;
import com.credentek.fantailp.passiveagentservice.PassiveAgentService;

@Service
public class FQDN_ResolverServiceImpl implements FQDN_ResolverService {
	
	protected Logger log = LogManager.getLogger(FQDN_ResolverServiceImpl.class);
	
	private List<String> filesListInDir = new ArrayList<String>();
	
	@Autowired
	private PassiveAgentService passiveAgentService;
	
	@Override
	public Map<String, Object> FQDN_ResolverAndTokenFromDB(PassiveAgentModel ftpAgentUpgradeModel) {
		Map<String, Object> responseMap = new HashMap<>();
		if(ftpAgentUpgradeModel!=null) {
			String machineName = ftpAgentUpgradeModel.getMachineName();
			if(machineName!=null) {
				Map<String, String> fqdn_Resolver = FQDN_Resolver(ftpAgentUpgradeModel);
				String tokenFromDB = passiveAgentService.getTokenFromDB(machineName);
				responseMap.put("FQDN_Resolver Details", fqdn_Resolver);
				responseMap.put("Token From DB", tokenFromDB);
			}
		}
		return responseMap;
	}

	@Override
	public Map<String, String> FQDN_Resolver(PassiveAgentModel ftpAgentUpgradeModel) {
		log.info("Inside FQDN_ResolverServiceImpl's FQDN_Resolver");
		Map<String, String> FQDN_ResolverDetailsMap = new HashMap<>();
		String l_IP="";
		InetAddress address = null;
		if(ftpAgentUpgradeModel!=null) {
			String fqdnName = ftpAgentUpgradeModel.getFqdnName();
			try {
				if(fqdnName!=null) {
					address = InetAddress.getByName(fqdnName);
					l_IP =address.getHostAddress();
					FQDN_ResolverDetailsMap.put("FQDN_IP", l_IP);
				}else {
					throw new RuntimeException("Name or service not known");
				}
			}catch(Exception ex) {
				log.info("Exception ",ex);
				l_IP="ERROR";
			}
		}
		return FQDN_ResolverDetailsMap;
	}

	

}
