package com.credentek.fantailp.entity;

import java.util.Date;

import javax.persistence.*;

@Entity
@Table (name ="FTP_PENDING_FILES_DTL")
public class Ftp_Pending_File_Dtl {
	
	@Id
	@Column(name = "ID")
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "my_entity_sequence")
	@SequenceGenerator(name = "my_entity_sequence", sequenceName = "FTP_PENDING_FILES_DTL_SEQ", allocationSize = 1)
	private Long id;
	
	@Column(name="AGENT_NAME")
	private String agentName;
	
	@Column(name="DATE_COL")
	private Date date;
	
	@Column(name="FILE_NAME")
	private String fileName;
	
	@Column(name="FILE_SIZE")
	private Long fileSize;
	
	@Column(name="AUTH_STATUS")
	private String authStatus;
	
	@Column(name="STATUS_FLAG")
	private String status;
	
	@Column(name="DIRECTORY_PATH")
	private String directoryPath;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getAgentName() {
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public Long getFileSize() {
		return fileSize;
	}

	public void setFileSize(Long fileSize) {
		this.fileSize = fileSize;
	}

	public String getAuthStatus() {
		return authStatus;
	}

	public void setAuthStatus(String authStatus) {
		this.authStatus = authStatus;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getDirectoryPath() {
		return directoryPath;
	}

	public void setDirectoryPath(String directoryPath) {
		this.directoryPath = directoryPath;
	}

}
