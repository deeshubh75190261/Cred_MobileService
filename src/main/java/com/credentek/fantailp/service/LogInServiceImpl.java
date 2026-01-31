package com.credentek.fantailp.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.credentek.fantailp.common.Utils;
import com.credentek.fantailp.dao.AgentDaoImpl;
import com.credentek.fantailp.dao.LogInDao;
import com.credentek.fantailp.entity.Ftp_User_Mst;
import com.credentek.fantailp.model.FtpUserMstModel;

@Service
public class LogInServiceImpl implements LogInService {

	protected Logger log = LogManager.getLogger(AgentDaoImpl.class);

	@Autowired
	private LogInDao loginDao;

	@Autowired
	private JavaMailSender javaMailSender;

	@Override
	public FtpUserMstModel logIn(FtpUserMstModel user) {
		log.info("Inside logIn : " + user.getUser_id());

		List<Ftp_User_Mst> ftpUserMstLst = new ArrayList<>();
		FtpUserMstModel userModel = new FtpUserMstModel();
		String result = null;
		String password = user.getUser_pass();
		Date validUpto = null;

		try {
			ftpUserMstLst = loginDao.getUserInfo(user.getUser_id());

			if (!ftpUserMstLst.isEmpty()) { /**/
				for (Ftp_User_Mst fum : ftpUserMstLst) {

					userModel.setRoleID(Utils.safeLong(fum.getRole_id()));
					userModel.setUser_name(fum.getUser_name());

					userModel.setCurrentLoginDt(Utils.convertDateFormat(new Date(), "dd-MMM-yyyy hh:mm:ss"));
					if (fum.getLast_login_date() != null) {

						Date lastLoginDate = fum.getLast_login_date(); /**/

						userModel.setLastLoginDt(Utils.convertDateFormat(lastLoginDate, "dd-MMM-yyyy hh:mm:ss"));

					}

					if (fum.getValid_upto() != null) {
						validUpto = fum.getValid_upto();
					}

					userModel.setName(fum.getUser_name());
					userModel.setEmail(fum.getEmail());
					userModel.setUserAgentRole(fum.getUserAgentRole());
					userModel.setRoleID(Utils.safeLong(fum.getRole_id()));

					if (validUpto.compareTo(new Date()) < 0) {
						userModel.setMessage("User validity is expired");
						userModel.setErrorMessage("User validity is expired");
						return userModel;
					}

					if (password.equals(fum.getUser_pass())) {
						result = "Success";
					} else {
						result = "Error";
					}

					String resultMsg = loginDao.validateUserLogged(user.getUser_id(), user.getClearLastLogIn());
					if ("User Already Logged".equals(resultMsg)) {
						userModel.setMessage(resultMsg);
						result = resultMsg;
						return userModel;
					}

				}

			} else {
				log.info("Either User not found or User is Inactive or Entered invalid credentials!!!!");
				result = "Error";
			}

		} catch (Exception e) {
			log.info("ERROR : Inside logIn");
		}

		userModel.setErrorMessage(result);
		log.info("Exit from logIn :" + userModel.getErrorMessage());
		return userModel;
	}

	@Override
	public String appLogout(FtpUserMstModel user) {
		log.info("Inside appLogout");
		String resp = "";
		resp = loginDao.appLogout(user);
		return resp;
	}

	@Override
	public boolean sendOtp(String userId, String userEmail) {
		log.info("Inside sendOtp : userId=" + userId + ", userEmail=" + userEmail);
		Ftp_User_Mst exiUser = loginDao.fetchUserByuserIdAndEmail(userId, userEmail);
		boolean sendOtpStatus = false;
		if (exiUser != null) {
			String otp = generateOtp(userId, userEmail);
			LocalDateTime otpExpiration = LocalDateTime.now().plusMinutes(10);
			exiUser.setOtp(otp);
			exiUser.setOtpExpiration(otpExpiration);
			loginDao.updateUserOTpDtls(exiUser);
			try {
				sendOtpEmail(exiUser.getEmail(), otp);
				sendOtpStatus = true;
			} catch (RuntimeException ex) {
				sendOtpStatus = false;
			}
		}
		return sendOtpStatus;
	}

	public void sendOtpEmail(String email, String otp) {
		SimpleMailMessage mailMessage = new SimpleMailMessage();
		mailMessage.setTo(email);
		mailMessage.setSubject("Password Reset OTP");
		mailMessage.setText("Your OTP for password reset is: " + otp + ". OTP will be valid for 10 minutes");

		try {
			javaMailSender.send(mailMessage);
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Error sending OTP email");
		}

	}

	public String generateOtp(String userId, String userEmail) {
		Random random = new Random();
		int otp = 100000 + random.nextInt(900000);
		return String.valueOf(otp);
	}

	@Override
	public boolean getValidateUser(String userId, String password, String userEmail) {
		log.info("Inside getValidateUser : userId=" + userId + ", userEmail=" + userEmail + ", password=" + password);
		boolean isUserValid = false;
		List<Ftp_User_Mst> exiUserList = loginDao.getUserInfo(userId);
		if (!exiUserList.isEmpty()) {
			Ftp_User_Mst exiUser = exiUserList.get(0);
			if (exiUser != null) {
				String exiUserid = exiUser.getUser_id();
				String exiPassword = exiUser.getUser_pass();
				String exiEmail = exiUser.getEmail();
				if (userId.equals(exiUserid) && userEmail.equals(exiEmail)) {
					isUserValid = true;
				} else if (userId.equals(exiUserid) && password.equals(exiPassword)) {
					isUserValid = true;
				}
			}
		}
		return isUserValid;
	}

	@Override
	public String validateOtp(FtpUserMstModel user) {
		log.info("Inside validateOtp : userId=" + user.getUser_id() + ", userEmail=" + user.getEmail() + ", OTP="
				+ user.getOtp());
		String isValidOtpStatus = "";
		if (user != null) {
			String userId = user.getUser_id();
			String userEmail = user.getEmail();
			String userOtp = user.getOtp();
			LocalDateTime currentDateTime = LocalDateTime.now();
			Ftp_User_Mst exiUser = loginDao.fetchUserByuserIdAndEmail(userId, userEmail);
			if (exiUser == null) {
				isValidOtpStatus = "User not found.";
			} else if (exiUser != null && !userOtp.equals(exiUser.getOtp())) {
				isValidOtpStatus = "Invalid OTP.";
			} else if (exiUser != null && exiUser.getOtpExpiration().isBefore(currentDateTime)) {
				isValidOtpStatus = "OTP has expired.";
			} else {
				isValidOtpStatus = "Success";
			}
		}
		return isValidOtpStatus;
	}

	@Override
	public boolean setPassword(FtpUserMstModel user) {
		log.info("Inside setPassword : userId=" + user.getUser_id() + ", userEmail=" + user.getEmail());
		boolean isPasswordChange = false;
		if (user != null) {
			String userId = user.getUser_id();
			String userEmail = user.getEmail();
			Ftp_User_Mst exiUser = loginDao.fetchUserByuserIdAndEmail(userId, userEmail);
			if (exiUser != null) {
				if (loginDao.updateExiUser(userId, user.getUser_pass())) {
					isPasswordChange = true;
				}
			}
		}

		return isPasswordChange;
	}

}
