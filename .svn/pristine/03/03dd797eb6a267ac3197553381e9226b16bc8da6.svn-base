package com.credentek.fantailp.entity;

import java.util.Date;

import javax.persistence.*;

import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name="FTP_AGENT_UPGRADE_AUDIT_LOG")
public class Ftp_Agent_Upgrade_Log {

	private static final long serialVersionUID = 1L;

	@GeneratedValue(generator = "generator")
	@GenericGenerator(name = "generator", strategy = "increment")
	@Id
    @Column(name = "ID", unique = true, nullable = false)
    private Integer id;
	
	@Column(name = "machine_name")
	private String machine_name;

	@Column(name = "inserted_date")
	@Temporal(TemporalType.TIMESTAMP)
	private Date inserted_date;

	@Column(name = "download_mode")
	private String download_mode;
	
	@Column(name = "status")
	private String status;
	
	@Column(name = "remarks")
	private String remarks;

	@Column(name = "download_url")
	private String download_url;
	
	@Column(name = "MODULE")
	private String module;
	
	public String getMachine_name() {
		return machine_name;
	}

	public void setMachine_name(String machine_name) {
		this.machine_name = machine_name;
	}

	public Date getInserted_date() {
		return inserted_date;
	}

	public void setInserted_date(Date inserted_date) {
		this.inserted_date = inserted_date;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getDownload_url() {
		return download_url;
	}

	public void setDownload_url(String download_url) {
		this.download_url = download_url;
	}

	public String getModule() {
		return module;
	}

	public void setModule(String module) {
		this.module = module;
	}

	public String getDownload_mode() {
		return download_mode;
	}

	public void setDownload_mode(String download_mode) {
		this.download_mode = download_mode;
	}
	
}
