package com.credentek.fantailp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.credentek.fantailp.common.SendDownloadLinkOnEmail;
import com.credentek.fantailp.common.Utils;
import com.credentek.fantailp.dao.AgentDao;
import com.credentek.fantailp.entity.Com_Alert_Template_Mst;
import com.credentek.fantailp.entity.Ftp_Agent_HeartBeat;
import com.credentek.fantailp.entity.Ftp_Agent_Mst;
import com.credentek.fantailp.entity.Ftp_Cust_Service_Request;
import com.credentek.fantailp.entity.Ftp_User_Mapping;
import com.credentek.fantailp.entity.Ftp_User_Mst;
import com.credentek.fantailp.model.AgentHeartBeatModel;
import com.credentek.fantailp.model.AgentModel;
import com.credentek.fantailp.model.CustSerReqModel;
import com.credentek.fantailp.model.NotificationModel;

@Service
public class AgentServiceImpl implements AgentService {

	protected Logger log = LogManager.getLogger(AgentServiceImpl.class);

	@Autowired
	private AgentDao agentDao;
	
	@Autowired
	private JavaMailSender javaMailSender;

	@Override
	public AgentModel getAgentInfo(String agentId) {
		log.info("Inside getAgentInfo");
		List<Ftp_Agent_Mst> agentLst = null;
		AgentModel agent = new AgentModel();
		try {
			if(agentId!=null) {
				agentId = extractNumericPart(agentId);
				agentLst = agentDao.getAgentInfo(agentId);

				for (Ftp_Agent_Mst agentMst : agentLst) {
					agent.setAgentId(agentMst.getAGENT_ID());
					agent.setAgentName(agentMst.getMACHINE_NAME());
					agent.setAgentPort(String.valueOf(agentMst.getAGENT_PORT_NO()));
					agent.setAgentServerID(String.valueOf(agentMst.getAGENT_SERVER_ID()));
					agent.setAgentType(agentMst.getAGENT_TYPE());
					agent.setCity(agentMst.getCITY());
					agent.setCountryCode(agentMst.getCOUNTRY_CODE());
					agent.setEmail_To(agentMst.getEMAIL_ID());
					agent.setEmail_CC(agentMst.getCC_EMAIL_ID());
					agent.setLicenseKey(agentMst.getLICENSED_KEY());
					agent.setMachineIP(agentMst.getMACHINE_IP());
					agent.setMachineName(agentMst.getMACHINE_NAME());
					agent.setMachineOS(agentMst.getMACHINE_OS());
					agent.setMobileNo(Utils.safeString(agentMst.getMOBILE_NO()));
					agent.setState(agentMst.getSTATE());
					agent.setEncryptedKey(agentMst.getENCRYPTION_KEY());
				}
			}
		} catch (Exception e) {
			log.error("ERROR", e);
		} catch (Throwable th) {
			log.error("ERROR", th);
		}
		return agent;
	}

	public static String extractNumericPart(String input) {
		try {
			Pattern pattern = Pattern.compile("0*([1-9]\\d*)");
			Matcher matcher = pattern.matcher(input);

			if (matcher.find()) {
				return matcher.group(1); 
			} else {
				return ""; 
			}	
		}catch (Exception e) {
			return ""; 
		}
	}

	@Override
	public List<AgentModel> getAgentlist(String userID, String userAgentRoll) {
		log.info("Inside getAgentlist");
		List<Ftp_Agent_Mst> user = new ArrayList<>();
		AgentModel agent = new AgentModel();
		List<AgentModel> agentLst = new ArrayList<>();
		try {

			if (userAgentRoll != null && !"".equals(userAgentRoll)) {
				String[] userAgentRollArr = userAgentRoll.split(",");

				for (String agentCode : userAgentRollArr) {

					if ("1001".equals(agentCode)) {
						user = agentDao.getRMAgentlist(agentCode);
					} else if ("1002".equals(agentCode)) {
						user = agentDao.getClientAgentlist(agentCode);
					}

					for (Ftp_Agent_Mst fam : user) {
						agent = new AgentModel();

						agent.setAgentId(fam.getAGENT_ID());
						agent.setAgentName(fam.getUSER_NAME());
						agent.setMachineName(fam.getMACHINE_NAME());
						agent.setHearBeatStatus(agentDao.getHeartBeatStatus(fam.getMACHINE_NAME()));
						agent.setAgentStatus(false);

						agentLst.add(agent);
					}

				}
			} else {
				user = agentDao.getAgentlist();

				for (Ftp_Agent_Mst fam : user) {
					agent = new AgentModel();

					agent.setAgentId(fam.getAGENT_ID());
					agent.setAgentName(fam.getUSER_NAME());
					agent.setMachineName(fam.getMACHINE_NAME());
					agent.setHearBeatStatus(agentDao.getHeartBeatStatus(fam.getMACHINE_NAME()));
					agent.setAgentStatus(false);

					agentLst.add(agent);
				}
			}

		} catch (Exception e) {
			log.error("ERROR", e);
		} catch (Throwable th) {
			log.error("ERROR", th);
		}
		return agentLst;
	}

	@Override
	public List<AgentModel> getHeartBeatDetails(AgentHeartBeatModel agentList) {
		List<AgentModel> agentModelLst = new ArrayList<>();
		List<AgentModel> returnList = new ArrayList<>();
		AgentModel agent1 = new AgentModel();

		try {
			agentModelLst = agentList.getAgentList();
			for (AgentModel agent : agentModelLst) {

				if (agent.isAgentStatus()) {

					List<Ftp_Agent_HeartBeat> agentHeartBeatLst = agentDao.fetchAgentHeartBeat(agent.getMachineName());

					if (!agentHeartBeatLst.isEmpty() && agentHeartBeatLst.size() >= 1) {

						for (Ftp_Agent_HeartBeat heart : agentHeartBeatLst) {
							agent1 = new AgentModel();
							agent1.setAgentId(Utils.safeString(heart.getAGENT_SERVER_ID()));
							agent1.setHearBeatStatus(heart.getAGENT_HEARTBEAT_STATUS());
							agent1.setAgentName(heart.getMACHINE_NAME());
							agent1.setLastActiveDate(Utils.safeString(heart.getLAST_ACTIVE_DATE()));
							returnList.add(agent1);
						}
					} else {
						agent1 = new AgentModel();
						agent1.setHearBeatStatus("U");
						agent1.setAgentName(agent.getMachineName());
						agent1.setLastActiveDate("Unknown");
						returnList.add(agent1);
					}
				} else {
					agent1 = new AgentModel();
					agent1.setHearBeatStatus("U");
					agent1.setAgentName(agent.getMachineName());
					agent1.setLastActiveDate("Unknown");
					returnList.add(agent1);
				}
			}

		} catch (Exception e) {
			log.error("ERROR", e);
		} catch (Throwable th) {
			log.error("ERROR", th);
		}
		return returnList;

	}

	@Override
	public String getSRRequestDetails(String agentName, String userID, String title, String description) {
		log.info("Inside getSRRequestDetails: userId :-" + userID + " agentName :-" + agentName);
		String result = "Error";
		String functionCode = "SU";
		String eventID = "EXP-804";
		String module = "FANTAILP";
		Com_Alert_Template_Mst comAlertTempMstObj = new Com_Alert_Template_Mst(); /**/
		String[] tagData = new String[6];
		try {

			String serReqId = agentDao.insertCustServiceRequest(agentName, userID, title, description);

			if (!"".equals(serReqId) && !serReqId.isEmpty()) {
				List<Ftp_Cust_Service_Request> custSerReqLst = agentDao
						.fetchCustomerServiceReqLst(Utils.safeLong(serReqId));

				if (!custSerReqLst.isEmpty()) {
					for (Ftp_Cust_Service_Request custSerReq : custSerReqLst) {
						tagData[0] = Utils.safeString(custSerReq.getSERVICE_REQUEST_ID());
						tagData[1] = custSerReq.getSERVICE_REQUEST_TITLE();
						tagData[2] = custSerReq.getSERVICE_REQUEST_DESCRIPTION();
						tagData[3] = custSerReq.getMACHINE_NAME();
						tagData[4] = custSerReq.getUSER_ID();
						tagData[5] = Utils.safeString(custSerReq.getREQUEST_DATE());
					}

					boolean recFound = agentDao.getEmailTemplateText("1", module, functionCode, eventID,
							comAlertTempMstObj);

					if (recFound) {
						String emailTemplateText = comAlertTempMstObj.getEMAIL_TEMPLATE_TEXT();
						String emailSubjectText = comAlertTempMstObj.getEMAIL_SUBJECT_TEXT();
						String tagName = "";

						for (int i = 0; i < 6; i++) {
							if (tagData[i] != null && tagData[i].length() > 0 && i != 11) {
								tagName = "Val_" + i;
								emailSubjectText = emailSubjectText.replace(tagName, /**/
										java.util.regex.Matcher.quoteReplacement(tagData[i]));

								emailTemplateText = emailTemplateText.replace(tagName, /**/
										java.util.regex.Matcher.quoteReplacement(tagData[i]));
							}
						}

						String userName = agentDao.loadParamMst("SMTP_SENDER_EMAIL_ID");
						String password = agentDao.loadParamMst("SMTP_PASSWORD");
						String toEmail = agentDao.loadParamMst("SUPPORT_EMAIL_ADDRESS");
						String senderMailName = agentDao.loadParamMst("SENDER_EMAIL_NAME");

						JSONObject json = agentDao.getSMTPdata();

						SendDownloadLinkOnEmail.sendEmail(toEmail, senderMailName, userName, password, "",
								emailSubjectText, emailTemplateText, json);
						result = "Success";

					}

				}
			} else {
				log.info("ERROR: Customer Service Request Not Found!!!");
				result = "Error";
			}

		} catch (Exception e) {
			log.error("ERROR", e);
		} catch (Throwable th) {
			log.error("ERROR", th);
		}
		return result;
	}

	@Override
	public List<CustSerReqModel> getPendingSRList(String userID) {
		log.info("Inside getPendingSRList: " + userID);
		List<CustSerReqModel> responseLst = new ArrayList<>();
		try {

			List<Ftp_Cust_Service_Request> custList = agentDao.getCustReqLstByUserID(userID);

			for (Ftp_Cust_Service_Request req : custList) {
				CustSerReqModel cust = new CustSerReqModel();

				cust.setUserID(req.getUSER_ID());
				cust.setAssignee(req.getASSIGNEE());
				cust.setBankID(req.getBANK_ID());
				cust.setClosingDate(Utils.safeString(req.getCLOSE_DATE()));
				cust.setMachineName(req.getMACHINE_NAME());
				cust.setRemark(req.getREMARK());
				cust.setReqDate(Utils.safeString(req.getREQUEST_DATE()));
				cust.setReqDescription(req.getSERVICE_REQUEST_DESCRIPTION());
				cust.setReqStatus(req.getSERVICE_REQUEST_STATUS());
				cust.setReqTital(req.getSERVICE_REQUEST_TITLE());
				cust.setServiceReqID(Utils.safeString(req.getSERVICE_REQUEST_ID()));

				responseLst.add(cust);
			}

		} catch (Exception e) {
			log.error("ERROR", e);
		} catch (Throwable th) {
			log.error("ERROR", th);
		}
		return responseLst;
	}

	@Override
	public List<NotificationModel> getNotificationTopic(String userID) {
		log.info("Inside getNotificationTopic :" + userID);
		NotificationModel notifyModel = new NotificationModel();
		List<NotificationModel> rlst = new ArrayList<>();

		List<Ftp_User_Mapping> userMapping = new ArrayList<>();

		try {

			userMapping = agentDao.fetchFtpUserMapping(userID);

			if (!userMapping.isEmpty()) {
				for (Ftp_User_Mapping map : userMapping) {
					notifyModel = new NotificationModel();

					notifyModel.setMapId(map.getMapId());
					notifyModel.setUserID(map.getUserId());
					notifyModel.setNotifyTopic(map.getSubscriptionTopic());

					if ("Y".equals(map.getSubscriptionFlag())) { /**/
						notifyModel.setSubscribe(true);
					} else {
						notifyModel.setSubscribe(false);
					}
					rlst.add(notifyModel);
				}
			} else {
				for (int i = 0; i < 3; i++) {
					String notifyTopic = "";
					if (i == 0) {
						notifyTopic = "Notify Me on File Error";
					}
					if (i == 1) {
						notifyTopic = "Notify Me on File Success";
					}
					if (i == 2) {
						notifyTopic = "Notify Me on Agent Down";
					}

					notifyModel = new NotificationModel();

					notifyModel.setUserID(userID);
					notifyModel.setNotifyTopic(notifyTopic);
					notifyModel.setSubscribe(false);

					rlst.add(notifyModel);
				}

			}

		} catch (Exception e) {
			log.error("ERROR", e);
		} catch (Throwable th) {
			log.error("ERROR", th);
		}
		return rlst;
	}

	@Override
	public String updateNotificationTopic(List<NotificationModel> inputData) {
		String response = "";

		log.info("Inside updateNotificationTopic");
		List<Ftp_User_Mapping> userMapLst = new ArrayList<Ftp_User_Mapping>();
		try {
			for (NotificationModel notify : inputData) {
				Ftp_User_Mapping userMapping = new Ftp_User_Mapping();

				if (notify.isSubscribe()) {
					userMapping.setSubscriptionFlag("Y");
				} else {
					userMapping.setSubscriptionFlag("N");
				}

				userMapping.setSubscriptionTopic(notify.getNotifyTopic());
				userMapping.setUserId(notify.getUserID());
				userMapping.setMapId(notify.getMapId());

				userMapLst.add(userMapping);
			}
			response = agentDao.updateNotificationTopic(userMapLst);

		} catch (Exception e) {
			log.error("ERROR", e);
		} catch (Throwable th) {
			log.error("ERROR", th);
		}
		return response;
	}

	@Override
	public List<Ftp_Agent_Mst> getFileList(String agentId) {
		log.info("Inside getAgentInfo");
		List<Ftp_Agent_Mst> agentLst = null;
		try {
			agentId = extractNumericPart(agentId);
			agentLst = agentDao.getAgentInfo(agentId);
		} catch (Exception e) {
			log.error("ERROR", e);
		} catch (Throwable th) {
			log.error("ERROR", th);
		}
		return agentLst;
	}
	
	@Override
	public ResponseEntity<String> generateAndSavePin(String userID) {
		
		Random random = new Random();
		int pin = 100000 + random.nextInt(900000);
		String generatedPin = String.valueOf(pin);
		/*StringBuilder pinBuilder = new StringBuilder();
		
		pinBuilder.append((int) (Math.random() * 9) + 1);
		for (int i = 1; i < 6; i++) {
			pinBuilder.append((int) (Math.random() * 10));
		}
		String generatedPin = pinBuilder.toString();*/

		agentDao.updateUserPin(userID, generatedPin);

		
		String email = ""; 
		List<String> emailList = agentDao.getUserEmail(userID, email);
		String newEmailString = String.join(",", emailList); 

		SimpleMailMessage mailResponse = new SimpleMailMessage();
		try {
	        if (newEmailString != null && !newEmailString.equals("")) {
	            mailResponse.setTo(newEmailString);
	            mailResponse.setSubject("OTP Generation: ");
	            mailResponse.setText("Dear Sir/Madam" + "\n" + "\n"
	                    + "      Your one time OTP is " + generatedPin + "\n"
	                    + "      Your OTP will expire in 3 min." + "\n"
	                    + "      Do not share your OTP with anyone" + "\n"
	                    + "\n"
	                    + "Thank you & Regards" + "\n"
	                    + "Fantail-P Team");
	            javaMailSender.send(mailResponse);
			} else {

				log.error("Email address not found for user: " + userID);

			}

			return ResponseEntity.ok(generatedPin); 
		} catch (Exception e) {
			log.error("Error generating and sending email", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Error generating and sending email: " + e.getMessage());
		}
	}
	


	@Override
	public String getFileAuthorizationStatus(String userId, String pin, List<Long> fileIdList) {
	    log.info("Inside FileUploadServiceImpl's getFileAuthorizationStatus: ");
	    String fileAuthorizationStatus = "FAILED";
	    List<Ftp_User_Mst> exiUsersList = agentDao.fetchExiFileDetails(userId);
	    if (!exiUsersList.isEmpty()) {
	        Ftp_User_Mst exiUser = exiUsersList.get(0);
	        Integer otp = exiUser.getPIN();
	        String exiOtp = String.valueOf(otp);
	        if (exiOtp != null && !exiOtp.equals("") && pin != null && !pin.equals("")) {
	            if (exiOtp.equals(pin) && !fileIdList.isEmpty()) {
                    for (Long inputFileId : fileIdList) {
                        String currentStatus = agentDao.updateExiFileDtls(inputFileId);
                        if (currentStatus.equals("SUCCESS")) {
                            fileAuthorizationStatus = "SUCCESS"; 
                        }
                    }
	            }
	        }
	    }
	    String status;
	    if (fileAuthorizationStatus.equals("SUCCESS")) {
	        status = "SUCCESS";
	    } else {
	        status = "FAILED";
	    }
	    return status;
	}


}
