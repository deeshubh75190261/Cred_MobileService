package com.credentek.fantailp.commonagentdao;

import java.util.List;

import com.credentek.fantailp.entity.Ftp_File_Upload_Dtl;
import com.credentek.fantailp.entity.Ftp_Service_Request;

public interface FileTransferDao {

	public String getFileSizeLimit(String fileUploadDownloadLimit);
	
	public String fetchDownloadDetails(String newVersion, String apFlag);
	
	public List getUserPasswordList(String userId);

	public List getHomeDirPathList(String userId);

	public long getLatestRequestNo();

	public void saveFileUploadDtlObj(Ftp_File_Upload_Dtl fileUploadDtlObj);

	public String getServerIP(String userId);

	public void saveFtpServiceRequestObj(Ftp_Service_Request ftpServiceRequestObj);

}
