package com.credentek.fantailp.model;

import org.springframework.stereotype.Component;

@Component
public class CustSerReqModel {
	
	private String serviceReqID;
	
	private String reqTital;
	
	private String reqDescription;
	
	private String reqStatus;
	
	private String machineName;
	
	private String userID;
	
	private String bankID;
	
	private String reqDate;
	
	private String closingDate;
	
	private String assignee;
	
	private String remark;

	public String getServiceReqID() {
		return serviceReqID;
	}

	public void setServiceReqID(String serviceReqID) {
		this.serviceReqID = serviceReqID;
	}

	public String getReqTital() {
		return reqTital;
	}

	public void setReqTital(String reqTital) {
		this.reqTital = reqTital;
	}

	public String getReqDescription() {
		return reqDescription;
	}

	public void setReqDescription(String reqDescription) {
		this.reqDescription = reqDescription;
	}

	public String getReqStatus() {
		return reqStatus;
	}

	public void setReqStatus(String reqStatus) {
		this.reqStatus = reqStatus;
	}

	public String getMachineName() {
		return machineName;
	}

	public void setMachineName(String machineName) {
		this.machineName = machineName;
	}

	public String getUserID() {
		return userID;
	}

	public void setUserID(String userID) {
		this.userID = userID;
	}

	public String getBankID() {
		return bankID;
	}

	public void setBankID(String bankID) {
		this.bankID = bankID;
	}

	public String getReqDate() {
		return reqDate;
	}

	public void setReqDate(String reqDate) {
		this.reqDate = reqDate;
	}

	public String getClosingDate() {
		return closingDate;
	}

	public void setClosingDate(String closingDate) {
		this.closingDate = closingDate;
	}

	public String getAssignee() {
		return assignee;
	}

	public void setAssignee(String assignee) {
		this.assignee = assignee;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

}
