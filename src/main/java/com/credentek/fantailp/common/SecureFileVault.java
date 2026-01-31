package com.credentek.fantailp.common;
import java.io.File;
import java.sql.Blob;

public class SecureFileVault {
	
	private String toEmail;
	private String yourEmail;
	private String mobileNo;
	private String filePassword;
	private String emailMsg;
	private String uploadedFileName;
	private File uploadFiles;
	private String secureVaultIp;
	private long secureVaultId;
	private String secureVaultPath;
	private String folderName;
	private String filesList;
	private String passwordFlag;
	private String fileSize;
	private String allFilesize;
	private String passTOCheck;
	private String ajaxXmlData1;
	private String onefile;
	//Added by Vedashri on 13 Nov 19
	private String totalfileSize1;  
	private String validDate;  
	private String senderEmailId;
	private String requested_browser;
	private String requested_url;
	private String fileDownloadCount;
	private String downloadLinkStatus;
	private String fileDeleteFlag;
	private String fileName;
	private long nFdownload;
	private long maxDownloads;
	private long minDownloads;
	private Blob logo;	
	private String base64Image;
	private long nFexpiryDays;
	private String myEmail;
	private String returnReceipt;
	
	private String pgpEncryption;
	private String virusScan;
	
	
	
	public String getPgpEncryption() {
		return pgpEncryption;
	}

	public void setPgpEncryption(String pgpEncryption) {
		this.pgpEncryption = pgpEncryption;
	}

	public String getVirusScan() {
		return virusScan;
	}

	public void setVirusScan(String virusScan) {
		this.virusScan = virusScan;
	}

	public String getReturnReceipt() {
		return returnReceipt;
	}

	public void setReturnReceipt(String returnReceipt) {
		this.returnReceipt = returnReceipt;
	}

	public String getMyEmail() {
		return myEmail;
	}

	public void setMyEmail(String myEmail) {
		this.myEmail = myEmail;
	}

	public String getBase64Image() {
		return base64Image;
	}

	public void setBase64Image(String base64Image) {
		this.base64Image = base64Image;
	}
	
	public long getnFexpiryDays() {
		return nFexpiryDays;
	}

	public void setnFexpiryDays(long nFexpiryDays) {
		this.nFexpiryDays = nFexpiryDays;
	}

	public Blob getLogo() {
		return logo;
	}

	public void setLogo(Blob logo) {
		this.logo = logo;
	}

	public long getMaxDownloads() {
		return maxDownloads;
	}

	public void setMaxDownloads(long maxDownloads) {
		this.maxDownloads = maxDownloads;
	}
	
	public long getMinDownloads() {
		return minDownloads;
	}

	public void setMinDownloads(long minDownloads) {
		this.minDownloads = minDownloads;
	}

	public long getnFdownload() {
		return nFdownload;
	}

	public void setnFdownload(long nFdownload) {
		this.nFdownload = nFdownload;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getDownloadLinkStatus() {
		return downloadLinkStatus;
	}

	public void setDownloadLinkStatus(String downloadLinkStatus) {
		this.downloadLinkStatus = downloadLinkStatus;
	}

	public String getFileDeleteFlag() {
		return fileDeleteFlag;
	}

	public void setFileDeleteFlag(String fileDeleteFlag) {
		this.fileDeleteFlag = fileDeleteFlag;
	}

	public String getFileDownloadCount() {
		return fileDownloadCount;
	}

	public void setFileDownloadCount(String fileDownloadCount) {
		this.fileDownloadCount = fileDownloadCount;
	}

	public String getRequested_browser() {
		return requested_browser;
	}

	public void setRequested_browser(String requested_browser) {
		this.requested_browser = requested_browser;
	}

	public String getRequested_url() {
		return requested_url;
	}

	public void setRequested_url(String requested_url) {
		this.requested_url = requested_url;
	}
	

	

	public String getSenderEmailId() {
		return senderEmailId;
	}

	public void setSenderEmailId(String senderEmailId) {
		this.senderEmailId = senderEmailId;
	}

	public String getValidDate() {
		return validDate;
	}

	public void setValidDate(String validDate) {
		this.validDate = validDate;
	}

	public String getTotalfileSize1() {
		return totalfileSize1;
	}

	public void setTotalfileSize1(String totalfileSize1) {
		this.totalfileSize1 = totalfileSize1;
	}	

	public String getOnefile() {
		return onefile;
	}

	public void setOnefile(String onefile) {
		this.onefile = onefile;
	}
	
	public String getAjaxXmlData1() {
		return ajaxXmlData1;
	}
	public void setAjaxXmlData1(String ajaxXmlData1) {
		this.ajaxXmlData1 = ajaxXmlData1;
	}
	public String getPassTOCheck() {
		return passTOCheck;
	}
	public void setPassTOCheck(String passTOCheck) {
		this.passTOCheck = passTOCheck;
	}
	public String getAllFilesize() {
		return allFilesize;
	}
	public void setAllFilesize(String allFilesize) {
		this.allFilesize = allFilesize;
	}
	public String getFileSize() {
		return fileSize;
	}
	public void setFileSize(String fileSize) {
		this.fileSize = fileSize;
	}
	public String getToEmail() {
		return toEmail;
	}
	public void setToEmail(String toEmail) {
		this.toEmail = toEmail;
	}
	public String getYourEmail() {
		return yourEmail;
	}
	public void setYourEmail(String yourEmail) {
		this.yourEmail = yourEmail;
	}
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	public String getFilePassword() {
		return filePassword;
	}
	public void setFilePassword(String filePassword) {
		this.filePassword = filePassword;
	}
	public String getEmailMsg() {
		return emailMsg;
	}
	public void setEmailMsg(String emailMsg) {
		this.emailMsg = emailMsg;
	}
	public String getUploadedFileName() {
		return uploadedFileName;
	}
	public void setUploadedFileName(String uploadedFileName) {
		this.uploadedFileName = uploadedFileName;
	}
	public File getUploadFiles() {
		return uploadFiles;
	}
	public void setUploadFiles(File uploadFiles) {
		this.uploadFiles = uploadFiles;
	}
	public String getSecureVaultIp() {
		return secureVaultIp;
	}
	public void setSecureVaultIp(String secureVaultIp) {
		this.secureVaultIp = secureVaultIp;
	}
	public long getSecureVaultId() {
		return secureVaultId;
	}
	public void setSecureVaultId(long secureVaultId) {
		this.secureVaultId = secureVaultId;
	}
	public String getSecureVaultPath() {
		return secureVaultPath;
	}
	public void setSecureVaultPath(String secureVaultPath) {
		this.secureVaultPath = secureVaultPath;
	}
	public String getFolderName() {
		return folderName;
	}
	public void setFolderName(String folderName) {
		this.folderName = folderName;
	}
	
	public String getFilesList() {
		return filesList;
	}
	public void setFilesList(String filesList) {
		this.filesList = filesList;
	}
	public String getPasswordFlag() {
		return passwordFlag;
	}
	public void setPasswordFlag(String passwordFlag) {
		this.passwordFlag = passwordFlag;
	}

}
