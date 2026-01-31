package com.credentek.fantailp.entity;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "FTP_GLOBAL_PARAM_MST")
public class Ftp_Global_Param_Mst {

	@Id
	@Column(name = "ID")
	private long ID;

	@Column(name = "PARAMETER_NAME")
	private String PARAMETER_NAME;

	@Column(name = "PARAMETER_VALUE")
	private String PARAMETER_VALUE;

	@Column(name = "ACTIVE_FLAG")
	private String ACTIVE_FLAG;

	@Column(name = "MAKER_CD")
	private String MAKER_CD;

	@Column(name = "MAKER_DT")
	private Date MAKER_DT;

	@Column(name = "MAKER_CAL_DT")
	private Date MAKER_CAL_DT;

	@Column(name = "AUTHOR_CD")
	private String AUTHOR_CD;

	@Column(name = "AUTHOR_DT")
	private Date AUTHOR_DT;

	@Column(name = "AUTHOR_CAL_DT")
	private Date AUTHOR_CAL_DT;

	@Column(name = "AUTH_STATUS")
	private String AUTH_STATUS;

	@Column(name = "LAST_CHANGE_ID")
	private long LAST_CHANGE_ID;

	@Column(name = "BANK_ID")
	private String BANK_ID;

	public long getID() {
		return ID;
	}

	public void setID(long iD) {
		ID = iD;
	}

	public String getPARAMETER_NAME() {
		return PARAMETER_NAME;
	}

	public void setPARAMETER_NAME(String pARAMETER_NAME) {
		PARAMETER_NAME = pARAMETER_NAME;
	}

	public String getPARAMETER_VALUE() {
		return PARAMETER_VALUE;
	}

	public void setPARAMETER_VALUE(String pARAMETER_VALUE) {
		PARAMETER_VALUE = pARAMETER_VALUE;
	}

	public String getACTIVE_FLAG() {
		return ACTIVE_FLAG;
	}

	public void setACTIVE_FLAG(String aCTIVE_FLAG) {
		ACTIVE_FLAG = aCTIVE_FLAG;
	}

	public String getMAKER_CD() {
		return MAKER_CD;
	}

	public void setMAKER_CD(String mAKER_CD) {
		MAKER_CD = mAKER_CD;
	}

	public Date getMAKER_DT() {
		return MAKER_DT;
	}

	public void setMAKER_DT(Date mAKER_DT) {
		MAKER_DT = mAKER_DT;
	}

	public Date getMAKER_CAL_DT() {
		return MAKER_CAL_DT;
	}

	public void setMAKER_CAL_DT(Date mAKER_CAL_DT) {
		MAKER_CAL_DT = mAKER_CAL_DT;
	}

	public String getAUTHOR_CD() {
		return AUTHOR_CD;
	}

	public void setAUTHOR_CD(String aUTHOR_CD) {
		AUTHOR_CD = aUTHOR_CD;
	}

	public Date getAUTHOR_DT() {
		return AUTHOR_DT;
	}

	public void setAUTHOR_DT(Date aUTHOR_DT) {
		AUTHOR_DT = aUTHOR_DT;
	}

	public Date getAUTHOR_CAL_DT() {
		return AUTHOR_CAL_DT;
	}

	public void setAUTHOR_CAL_DT(Date aUTHOR_CAL_DT) {
		AUTHOR_CAL_DT = aUTHOR_CAL_DT;
	}

	public String getAUTH_STATUS() {
		return AUTH_STATUS;
	}

	public void setAUTH_STATUS(String aUTH_STATUS) {
		AUTH_STATUS = aUTH_STATUS;
	}

	public long getLAST_CHANGE_ID() {
		return LAST_CHANGE_ID;
	}

	public void setLAST_CHANGE_ID(long lAST_CHANGE_ID) {
		LAST_CHANGE_ID = lAST_CHANGE_ID;
	}

	public String getBANK_ID() {
		return BANK_ID;
	}

	public void setBANK_ID(String bANK_ID) {
		BANK_ID = bANK_ID;
	}

}