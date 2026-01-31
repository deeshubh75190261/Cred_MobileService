package com.credentek.fantailp.controller;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;
import org.springframework.beans.factory.ObjectFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.credentek.fantailp.config.JwtUtil;
import com.credentek.fantailp.model.FtpUserMstModel;
import com.credentek.fantailp.service.LogInService;

@RestController
public class LogInController {

	protected Logger log = LogManager.getLogger(LogInController.class);

	@Autowired
	ObjectFactory<HttpSession> httpSessionFactory;

	@Autowired
	private LogInService logInService;

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private JwtUtil jwtUtil;

	@PostMapping("/authenticate")
	public ResponseEntity<String> getAuthenticate(@RequestBody FtpUserMstModel user) {
		log.info("Inside LogInController's getAuthenticate: " + user);
		String token = "Failed to generate token";
		try {
			Authentication authDtls = new UsernamePasswordAuthenticationToken(user.getUser_name(), user.getUser_pass());
			authDtls = authenticationManager.authenticate(authDtls);
			log.info("Username: " + authDtls.getName() + ", Authorities: " + authDtls.getAuthorities());
			token = jwtUtil.generateToken(authDtls);
			return new ResponseEntity<String>(token, HttpStatus.OK);
		} catch (Exception ex) {
			log.error("ERROR: Inside LogInController's getAuthenticate", ex);
			return new ResponseEntity<String>(token, HttpStatus.BAD_REQUEST);
		}
	}

	@PostMapping("/logIn")
	public ResponseEntity<FtpUserMstModel> login(@RequestBody FtpUserMstModel user) {
		log.info("Indide login User Details: " + user.toString());
		String msg = "";
		HttpSession session = httpSessionFactory.getObject();
		FtpUserMstModel l_user = null;
		try {

			user.setUser_id(user.getUser_id());
			user.setUser_pass(user.getUser_pass());

			l_user = logInService.logIn(user);

			if ("Success".equals(l_user.getErrorMessage())) {

				msg = "Hello " + l_user.getName();
				user.setCurrentLoginDt(l_user.getCurrentLoginDt());
				user.setLastLoginDt(l_user.getLastLoginDt());
				user.setMessage(msg);
				user.setUser_name(l_user.getUser_name());
				user.setEmail(l_user.getEmail());
				user.setRoleID(l_user.getRoleID());
				user.setUserAgentRole(l_user.getUserAgentRole());
				session.setAttribute("userID", l_user.getUser_id()); /**/
				session.setAttribute("username", l_user.getUser_name());
				session.setAttribute("lastlogin", l_user.getLastLoginDt());
				session.setAttribute("role", l_user.getRoleID());

			} else if ("User Already Logged.".equals(l_user.getMessage())) {
				user.setMessage(l_user.getMessage());
				user.setErrorMessage("Error");
				return new ResponseEntity<FtpUserMstModel>(user, HttpStatus.OK);
			} else if ("User validity is expired".equals(l_user.getMessage())) {
				user.setMessage(l_user.getMessage());
				user.setErrorMessage("Error");
				return new ResponseEntity<FtpUserMstModel>(user, HttpStatus.OK);
			} else {
				if ("".equals(l_user.getMessage()) || l_user.getMessage() == null) {
					msg = "Invalid username or password";
					user.setMessage(msg);
				} else {
					user.setMessage(l_user.getMessage());
				}
			}
			user.setErrorMessage(l_user.getErrorMessage());
		} catch (Exception e) {
			log.error("Error", e);
			msg = "Unable to login due to technical issue. Please try after sometime!";
			user.setMessage(msg);
			user.setErrorMessage("Error");

		} catch (Throwable e) {
			log.error("Error", e);
			msg = "Unable to login due to technical issue. Please try after sometime!";
			user.setMessage(msg);
			user.setErrorMessage("Error");

		}
		user.setUser_pass("");
		return new ResponseEntity<FtpUserMstModel>(user, HttpStatus.OK);
	}

	@PostMapping("/logOut")
	public ResponseEntity<FtpUserMstModel> logout(@RequestBody FtpUserMstModel user) {

		log.info("In LogOut Method User Details: " + user.toString());
		String resp = "";
		// HttpSession session = httpSessionFactory.getObject();

		JSONObject l_mainObj = new JSONObject();
		FtpUserMstModel l_user = null;
		try {

			resp = logInService.appLogout(user);
			if ("success".equals(resp)) {
				user.setMessage(resp);
				/*
				 * session.removeAttribute("username"); session.removeAttribute("lastlogin");
				 * session.removeAttribute("role");
				 */
			} else {
				if (resp == null || "".equals(resp)) {
					resp = "Sorry ..! Unable to logOut due to technical issue. Please try after sometime!";
					user.setMessage(resp);
				} else {
					user.setMessage(resp);
				}
			}

		} catch (Exception e) {
			log.error("Error", e);
			resp = "Sorry ..! Unable to logOut due to technical issue. Please try after sometime!";
			user.setMessage(resp);
			user.setErrorMessage("Error");

		} catch (Throwable e) {
			log.error("Error", e);
			resp = "Sorry " + user.getUser_name()
					+ ", Unable to logOut due to technical issue. Please try after sometime!";
			user.setMessage(resp);
			user.setErrorMessage("Error");

		}
		user.setUser_pass("");

		return new ResponseEntity<FtpUserMstModel>(user, HttpStatus.OK);
	}

	@PostMapping("/sendOtp")
	public ResponseEntity<Map<String, String>> sendOtp(@RequestBody FtpUserMstModel user) {
		log.info("In sendOtp Method User Details: " + user.toString());
		Map<String, String> responseMap = new HashMap<>();
		try {
			String userId = user.getUser_id();
			String userEmail = user.getEmail();
			String password = user.getUser_pass();
			boolean isUserValid = logInService.getValidateUser(userId, password, userEmail);
			if (isUserValid) {
				boolean otpSentStatus = logInService.sendOtp(userId, userEmail);
				if (otpSentStatus) {
					responseMap.put("status", "SUCCESS");
					return new ResponseEntity<Map<String, String>>(responseMap, HttpStatus.OK);
				} else {
					responseMap.put("status", "FAILED");
					return new ResponseEntity<Map<String, String>>(responseMap, HttpStatus.OK);
				}
			} else {
				responseMap.put("status", "Sorry, You have entered an incorrect User Name/Email Id");
				return new ResponseEntity<Map<String, String>>(responseMap, HttpStatus.OK);
			}
		} catch (Exception ex) {
			responseMap.put("status", "Error occured");
			return new ResponseEntity<Map<String, String>>(responseMap, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PostMapping("/validateOtp")
	public ResponseEntity<Map<String, String>> validateOtp(@RequestBody FtpUserMstModel user) {
		log.info("In validateOtp Method User Details: " + user.toString());
		Map<String, String> responseMap = new HashMap<>();
		try {
			String validateOtpStatus = logInService.validateOtp(user);
			if ("Success".equals(validateOtpStatus)) {
				responseMap.put("status", "SUCCESS");
				return new ResponseEntity<Map<String, String>>(responseMap, HttpStatus.OK);
			} else {
				responseMap.put("status", validateOtpStatus);
				return new ResponseEntity<Map<String, String>>(responseMap, HttpStatus.OK);
			}
		} catch (Exception ex) {
			responseMap.put("status", "Error occured");
			return new ResponseEntity<Map<String, String>>(responseMap, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@PostMapping("/setPassword")
	public ResponseEntity<Map<String,String>> setPassword(@RequestBody FtpUserMstModel user){
		log.info("In setPassword Method User Details: " + user.toString());
		Map<String, String> responseMap = new HashMap<>();
		try {
			boolean passwordChangeStatus = logInService.setPassword(user);
			if(passwordChangeStatus) {
				responseMap.put("status", "SUCCESS");
				return new ResponseEntity<Map<String, String>>(responseMap, HttpStatus.OK);
			} else {
				responseMap.put("status", "FAILED");
				return new ResponseEntity<Map<String, String>>(responseMap, HttpStatus.OK);
			}
		} catch (Exception ex) {
			responseMap.put("status", "Error occured");
			return new ResponseEntity<Map<String, String>>(responseMap, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
