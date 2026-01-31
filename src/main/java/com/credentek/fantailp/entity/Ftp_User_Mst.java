package com.credentek.fantailp.entity;

import java.time.LocalDateTime;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.GenericGenerator;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name = "FTP_USER_MST")
public class Ftp_User_Mst {

	@Id
	@Column(name = "USER_ID")
	private String user_id;

	@Column(name = "USER_NAME")
	private String user_name;

	@Column(name = "USER_PASS")
	private String user_pass;

	@Column(name = "DEPT_ID")
	private String dept_id;

	@Column(name = "USER_LEVEL")
	private Integer user_level;

	@Column(name = "OVERRIDE")
	private String override;

	@Column(name = "ADMN")
	private String admn;

	@Column(name = "TEMPL_CREATION")
	private String templ_creation;

	@Column(name = "MATCH_CRITERIA")
	private String match_criteria;

	@Column(name = "OVRD_AMOUNT")
	private Integer ovrd_amount;

	@Column(name = "UPLOAD")
	private String upload;

	@Column(name = "TABLE_GEN")
	private String table_gen;

	@Column(name = "TMPDEPT_MAPP")
	private String tmpdept_mapp;

	@Column(name = "APP_ID_LIST")
	private String app_id_list;

	@Column(name = "REVERSAL")
	private String reversal;

	@Column(name = "FORCED_RECO")
	private String forced_reco;

	@Column(name = "FORCED_OVRD_AMOUNT")
	private Integer forced_ovrd_amount;

	@Column(name = "DISABLE_FLAG")
	private String disable_flag;

	@Temporal(TemporalType.TIMESTAMP)
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "LAST_LOGIN_DATE")
	private Date last_login_date;

	@Column(name = "REMARK")
	private String remark;

	@Column(name = "USER_PERMISSION")
	private String user_permission;

	@Column(name = "LOGIN_ATTEMPTS")
	private Integer login_attempts;

	@Column(name = "LASTPASSWDCHANGEDT")
	private Date lastpasswdchangedt;

	@Column(name = "STATUS")
	private String status;

	@Column(name = "DELETEDON")
	private Date deletedon;

	@Column(name = "DAY1")
	private String day1;

	@Column(name = "FROMTIME")
	private String fromtime;

	@Column(name = "TOTIME")
	private String totime;

	@Column(name = "ENCRYPTED_PASSWD")
	private String encrypted_passwd;

	@Column(name = "ALL_BRANCHES_ACCESS")
	private String all_branches_access;

	@Column(name = "INACTIVE_USER")
	private String inactive_user;

	@Column(name = "AUTH_STATUS")
	private String auth_status;

	@Column(name = "MAKER_CD")
	private String maker_cd;

	@Column(name = "MAKER_DT")
	private Date maker_dt;

	@Column(name = "AUTHOR_CD")
	private String author_cd;

	@Column(name = "AUTHOR_DT")
	private Date author_dt;

	@Column(name = "EMPLOYEE_NO")
	private String employee_no;

	@Column(name = "VALID_UPTO")
	private Date valid_upto;

	@Column(name = "SUPERVISOR_NAME")
	private String supervisor_name;

	@Column(name = "SUPERVISOR_EMAIL")
	private String supervisor_email;

	@Column(name = "EMAIL_SENT")
	private String email_sent;

	@Column(name = "INITIALIZE_PASSWORD")
	private String initialize_password;

	@Column(name = "ROLE_ID")
	private String role_id;

	@GeneratedValue(generator = "generator")
	@GenericGenerator(name = "generator", strategy = "increment")

	@Column(name = "USER_MST_ID")
	private Integer user_mst_id;

	@Column(name = "LAST_CHANGE_ID")
	private Integer last_change_id;

	@Column(name = "BANK_ID")
	private String bankId;

	@Column(name = "GROUP_ID")
	private String grpId;

	@Column(name = "AUTH_CAL_DT")
	private Date authCalDate;

	@Column(name = "MPASS_FLAG")
	private String mPassFlag;

	@Column(name = "AD_AUTHENTICATE_FLAG")
	private String adAuthFlag;

	@Column(name = "TOKEN_ID")
	private String tokenId;

	@Column(name = "LOGOUTDATE")
	private Date logOutDate;

	@Column(name = "EMAIL_ID")
	private String email;

	@Column(name = "USER_ROLL")
	private String userAgentRole;

	@Column(name = "PIN")
	private Integer PIN;
	
	@Column(name="OTP")
	private String otp;
	
	@Column(name = "OTP_EXPIRATION")
	private LocalDateTime otpExpiration;
	
	@Column(name = "OTP_COUNTER")
	private Long otpCounter;

	public Integer getPIN() {
		return PIN;
	}

	public void setPIN(Integer pIN) {
		PIN = pIN;
	}

	public String getBankId() {
		return bankId;
	}

	public void setBankId(String bankId) {
		this.bankId = bankId;
	}

	public String getGrpId() {
		return grpId;
	}

	public void setGrpId(String grpId) {
		this.grpId = grpId;
	}

	public Date getAuthCalDate() {
		return authCalDate;
	}

	public void setAuthCalDate(Date authCalDate) {
		this.authCalDate = authCalDate;
	}

	public String getmPassFlag() {
		return mPassFlag;
	}

	public void setmPassFlag(String mPassFlag) {
		this.mPassFlag = mPassFlag;
	}

	public String getAdAuthFlag() {
		return adAuthFlag;
	}

	public void setAdAuthFlag(String adAuthFlag) {
		this.adAuthFlag = adAuthFlag;
	}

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

	public String getDept_id() {
		return dept_id;
	}

	public void setDept_id(String dept_id) {
		this.dept_id = dept_id;
	}

	public Integer getUser_level() {
		return user_level;
	}

	public void setUser_level(Integer user_level) {
		this.user_level = user_level;
	}

	public String getOverriLAST_LOGIN_DATEde() {
		return override;
	}

	public void setOverride(String override) {
		this.override = override;
	}

	public String getAdmn() {
		return admn;
	}

	public void setAdmn(String admn) {
		this.admn = admn;
	}

	public String getTempl_creation() {
		return templ_creation;
	}

	public void setTempl_creation(String templ_creation) {
		this.templ_creation = templ_creation;
	}

	public String getMatch_criteria() {
		return match_criteria;
	}

	public void setMatch_criteria(String match_criteria) {
		this.match_criteria = match_criteria;
	}

	public Integer getOvrd_amount() {
		return ovrd_amount;
	}

	public void setOvrd_amount(Integer ovrd_amount) {
		this.ovrd_amount = ovrd_amount;
	}

	public String getUpload() {
		return upload;
	}

	public void setUpload(String upload) {
		this.upload = upload;
	}

	public String getTable_gen() {
		return table_gen;
	}

	public void setTable_gen(String table_gen) {
		this.table_gen = table_gen;
	}

	public String getTmpdept_mapp() {
		return tmpdept_mapp;
	}

	public void setTmpdept_mapp(String tmpdept_mapp) {
		this.tmpdept_mapp = tmpdept_mapp;
	}

	public String getApp_id_list() {
		return app_id_list;
	}

	public void setApp_id_list(String app_id_list) {
		this.app_id_list = app_id_list;
	}

	public String getReversal() {
		return reversal;
	}

	public void setReversal(String reversal) {
		this.reversal = reversal;
	}

	public String getForced_reco() {
		return forced_reco;
	}

	public void setForced_reco(String forced_reco) {
		this.forced_reco = forced_reco;
	}

	public Integer getForced_ovrd_amount() {
		return forced_ovrd_amount;
	}

	public void setForced_ovrd_amount(Integer forced_ovrd_amount) {
		this.forced_ovrd_amount = forced_ovrd_amount;
	}

	public String getDisable_flag() {
		return disable_flag;
	}

	public void setDisable_flag(String disable_flag) {
		this.disable_flag = disable_flag;
	}

	public Date getLast_login_date() {
		return last_login_date;
	}

	public void setLast_login_date(Date last_login_date) {
		this.last_login_date = last_login_date;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getUser_permission() {
		return user_permission;
	}

	public void setUser_permission(String user_permission) {
		this.user_permission = user_permission;
	}

	public Integer getLogin_attempts() {
		return login_attempts;
	}

	public void setLogin_attempts(Integer login_attempts) {
		this.login_attempts = login_attempts;
	}

	public Date getLastpasswdchangedt() {
		return lastpasswdchangedt;
	}

	public void setLastpasswdchangedt(Date lastpasswdchangedt) {
		this.lastpasswdchangedt = lastpasswdchangedt;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Date getDeletedon() {
		return deletedon;
	}

	public void setDeletedon(Date deletedon) {
		this.deletedon = deletedon;
	}

	public String getDay1() {
		return day1;
	}

	public void setDay1(String day1) {
		this.day1 = day1;
	}

	public String getFromtime() {
		return fromtime;
	}

	public void setFromtime(String fromtime) {
		this.fromtime = fromtime;
	}

	public String getTotime() {
		return totime;
	}

	public void setTotime(String totime) {
		this.totime = totime;
	}

	public String getEncrypted_passwd() {
		return encrypted_passwd;
	}

	public void setEncrypted_passwd(String encrypted_passwd) {
		this.encrypted_passwd = encrypted_passwd;
	}

	public String getAll_branches_access() {
		return all_branches_access;
	}

	public void setAll_branches_access(String all_branches_access) {
		this.all_branches_access = all_branches_access;
	}

	public String getInactive_user() {
		return inactive_user;
	}

	public void setInactive_user(String inactive_user) {
		this.inactive_user = inactive_user;
	}

	public String getAuth_status() {
		return auth_status;
	}

	public void setAuth_status(String auth_status) {
		this.auth_status = auth_status;
	}

	public String getMaker_cd() {
		return maker_cd;
	}

	public void setMaker_cd(String maker_cd) {
		this.maker_cd = maker_cd;
	}

	public Date getMaker_dt() {
		return maker_dt;
	}

	public void setMaker_dt(Date maker_dt) {
		this.maker_dt = maker_dt;
	}

	public String getAuthor_cd() {
		return author_cd;
	}

	public void setAuthor_cd(String author_cd) {
		this.author_cd = author_cd;
	}

	public Date getAuthor_dt() {
		return author_dt;
	}

	public void setAuthor_dt(Date author_dt) {
		this.author_dt = author_dt;
	}

	public String getEmployee_no() {
		return employee_no;
	}

	public void setEmployee_no(String employee_no) {
		this.employee_no = employee_no;
	}

	public Date getValid_upto() {
		return valid_upto;
	}

	public void setValid_upto(Date valid_upto) {
		this.valid_upto = valid_upto;
	}

	public String getSupervisor_name() {
		return supervisor_name;
	}

	public void setSupervisor_name(String supervisor_name) {
		this.supervisor_name = supervisor_name;
	}

	public String getSupervisor_email() {
		return supervisor_email;
	}

	public void setSupervisor_email(String supervisor_email) {
		this.supervisor_email = supervisor_email;
	}

	public String getEmail_sent() {
		return email_sent;
	}

	public void setEmail_sent(String email_sent) {
		this.email_sent = email_sent;
	}

	public String getInitialize_password() {
		return initialize_password;
	}

	public void setInitialize_password(String initialize_password) {
		this.initialize_password = initialize_password;
	}

	public String getRole_id() {
		return role_id;
	}

	public void setRole_id(String role_id) {
		this.role_id = role_id;
	}

	public Integer getUser_mst_id() {
		return user_mst_id;
	}

	public void setUser_mst_id(Integer user_mst_id) {
		this.user_mst_id = user_mst_id;
	}

	public Integer getLast_change_id() {
		return last_change_id;
	}

	public void setLast_change_id(Integer last_change_id) {
		this.last_change_id = last_change_id;
	}

	public String getTokenId() {
		return tokenId;
	}

	public void setTokenId(String tokenId) {
		this.tokenId = tokenId;
	}

	public Date getLogOutDate() {
		return logOutDate;
	}

	public void setLogOutDate(Date logOutDate) {
		this.logOutDate = logOutDate;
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

	public LocalDateTime getOtpExpiration() {
		return otpExpiration;
	}

	public void setOtpExpiration(LocalDateTime otpExpiration) {
		this.otpExpiration = otpExpiration;
	}

	public Long getOtpCounter() {
		return otpCounter;
	}

	public void setOtpCounter(Long otpCounter) {
		this.otpCounter = otpCounter;
	}

	public String getOverride() {
		return override;
	}

}
