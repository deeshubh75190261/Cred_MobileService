package com.credentek.fantailp.model;

import java.util.Date;

import org.springframework.stereotype.Component;

@Component
public class FtpUserMstModel {

	private String user_id;

	private String user_name;

	private String user_pass;
	
	private String tokenId;
	
	private String errorMessage;

	private String message;

	private String lastLoginDt;
	
	private String logOutDate;

	private String currentLoginDt;
	
	private Long roleID;
	
	private String name;
	
	private String userPermission;
	
	private String employeeNO;

	private String validUpTo;
	
	private String clearLastLogIn;
	
	private String email;
	
	private String userAgentRole;
	
	private String otp;

	public String getUser_id() {
		return user_id;
	}

	public void setUser_id(String user_id) {
		this.user_id = user_id;
	}

	public String getUser_name() {
		return user_name;
	}

	public void setUser_name(String user_name) {
		this.user_name = user_name;
	}

	public String getUser_pass() {
		return user_pass;
	}

	public void setUser_pass(String user_pass) {
		this.user_pass = user_pass;
	}

	public String getTokenId() {
		return tokenId;
	}

	public void setTokenId(String tokenId) {
		this.tokenId = tokenId;
	}

	@Override
	public String toString() {
		return "FtpUserMstModel [user_name=" + user_name + ", user_pass=" + user_pass + ", tokenId=" + tokenId + "]";
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getLastLoginDt() {
		return lastLoginDt;
	}

	public void setLastLoginDt(String lastLoginDt) {
		this.lastLoginDt = lastLoginDt;
	}

	public String getLogOutDate() {
		return logOutDate;
	}

	public void setLogOutDate(String logOutDate) {
		this.logOutDate = logOutDate;
	}

	public String getCurrentLoginDt() {
		return currentLoginDt;
	}

	public void setCurrentLoginDt(String currentLoginDt) {
		this.currentLoginDt = currentLoginDt;
	}

	public Long getRoleID() {
		return roleID;
	}

	public void setRoleID(Long roleID) {
		this.roleID = roleID;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getUserPermission() {
		return userPermission;
	}

	public void setUserPermission(String userPermission) {
		this.userPermission = userPermission;
	}

	public String getEmployeeNO() {
		return employeeNO;
	}

	public void setEmployeeNO(String employeeNO) {
		this.employeeNO = employeeNO;
	}

	public String getValidUpTo() {
		return validUpTo;
	}

	public void setValidUpTo(String validUpTo) {
		this.validUpTo = validUpTo;
	}

	public String getClearLastLogIn() {
		return clearLastLogIn;
	}

	public void setClearLastLogIn(String clearLastLogIn) {
		this.clearLastLogIn = clearLastLogIn;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getUserAgentRole() {
		return userAgentRole;
	}

	public void setUserAgentRole(String userAgentRole) {
		this.userAgentRole = userAgentRole;
	}

	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}

}
