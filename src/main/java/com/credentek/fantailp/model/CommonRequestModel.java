package com.credentek.fantailp.model;

import java.util.ArrayList;
import java.util.List;

import com.credentek.fantailp.common.Files;

public class CommonRequestModel {

	private String toEmail;
	private String fromEmail;
	private String emailMsg;
	private String mobileNo;
	private String filePasswordFlag;
	private String filePassword;
	private String compressedFileFlag;
	private String compressedFileName;
	private String smtpHost;
	private String smtpAuth;
	private String smtpTlsEnabled;
	private String smtpPort;
	private String newVersion;
	private String apFlag;
	private String filename;
	private String fileContent;
	private String userId;
	private String password;
	private String agentName;
	private String title;
	private String description;
	private String pin;
	private Long fileId;
	private String userName;
	private String otp;
	List<Files> files = new ArrayList<>();
	List<Long> filesIdList = new ArrayList<>();

	public String getPin() {
		return pin;
	}

	public void setPin(String pin) {
		this.pin = pin;
	}

	public Long getFileId() {
		return fileId;
	}

	public void setFileId(Long fileId) {
		this.fileId = fileId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public List<Long> getFilesIdList() {
		return filesIdList;
	}

	public void setFilesIdList(List<Long> filesIdList) {
		this.filesIdList = filesIdList;
	}

	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}

	public String getToEmail() {
		return toEmail;
	}

	public void setToEmail(String toEmail) {
		this.toEmail = toEmail;
	}

	public String getFromEmail() {
		return fromEmail;
	}

	public void setFromEmail(String fromEmail) {
		this.fromEmail = fromEmail;
	}

	public String getEmailMsg() {
		return emailMsg;
	}

	public void setEmailMsg(String emailMsg) {
		this.emailMsg = emailMsg;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getFilePasswordFlag() {
		return filePasswordFlag;
	}

	public void setFilePasswordFlag(String filePasswordFlag) {
		this.filePasswordFlag = filePasswordFlag;
	}

	public String getFilePassword() {
		return filePassword;
	}

	public void setFilePassword(String filePassword) {
		this.filePassword = filePassword;
	}

	public String getCompressedFileFlag() {
		return compressedFileFlag;
	}

	public void setCompressedFileFlag(String compressedFileFlag) {
		this.compressedFileFlag = compressedFileFlag;
	}

	public String getCompressedFileName() {
		return compressedFileName;
	}

	public void setCompressedFileName(String compressedFileName) {
		this.compressedFileName = compressedFileName;
	}

	public String getSmtpHost() {
		return smtpHost;
	}

	public void setSmtpHost(String smtpHost) {
		this.smtpHost = smtpHost;
	}

	public String getSmtpAuth() {
		return smtpAuth;
	}

	public void setSmtpAuth(String smtpAuth) {
		this.smtpAuth = smtpAuth;
	}

	public String getSmtpTlsEnabled() {
		return smtpTlsEnabled;
	}

	public void setSmtpTlsEnabled(String smtpTlsEnabled) {
		this.smtpTlsEnabled = smtpTlsEnabled;
	}

	public String getSmtpPort() {
		return smtpPort;
	}

	public void setSmtpPort(String smtpPort) {
		this.smtpPort = smtpPort;
	}

	public List<Files> getFiles() {
		return files;
	}

	public void setFiles(List<Files> files) {
		this.files = files;
	}

	public String getNewVersion() {
		return newVersion;
	}

	public void setNewVersion(String newVersion) {
		this.newVersion = newVersion;
	}

	public String getApFlag() {
		return apFlag;
	}

	public void setApFlag(String apFlag) {
		this.apFlag = apFlag;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getFileContent() {
		return fileContent;
	}

	public void setFileContent(String fileContent) {
		this.fileContent = fileContent;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getAgentName() {
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return "CommonRequestModel [toEmail=" + toEmail + ", fromEmail=" + fromEmail + ", emailMsg=" + emailMsg
				+ ", mobileNo=" + mobileNo + ", filePasswordFlag=" + filePasswordFlag + ", filePassword=" + filePassword
				+ ", compressedFileFlag=" + compressedFileFlag + ", compressedFileName=" + compressedFileName
				+ ", smtpHost=" + smtpHost + ", smtpAuth=" + smtpAuth + ", smtpTlsEnabled=" + smtpTlsEnabled
				+ ", smtpPort=" + smtpPort + ", newVersion=" + newVersion + ", apFlag=" + apFlag + ", filename="
				+ filename + ", fileContent=" + fileContent + ", userId=" + userId + ", password=" + password
				+ ", agentName=" + agentName + ", title=" + title + ", description=" + description + ", pin=" + pin
				+ ", fileId=" + fileId + ", userName=" + userName + ", otp=" + otp + ", files=" + files
				+ ", filesIdList=" + filesIdList + "]";
	}

}
