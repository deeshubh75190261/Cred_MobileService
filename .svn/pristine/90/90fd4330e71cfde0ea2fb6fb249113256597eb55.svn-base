package com.credentek.fantailp.commonagentdao;

import com.credentek.fantailp.common.SecureFileVault;
import com.credentek.fantailp.entity.Com_Alert_Template_Mst;
import com.credentek.fantailp.entity.Ftp_Wbp_File_Dtl;
import com.credentek.fantailp.entity.Ftp_Webportal_File_Upload_Dtl;

public interface SecureFileVaultDao {

	SecureFileVault getSecureVaultFileUploadPath(SecureFileVault secureFileVault);

	String getSMSUserName();

	String getSMSAPIKey();

	String getSMSSenderName();

	void connectSMSGateway(String user, String apikey, String mobNo, String senderid, String messageTEXT, String type);

	boolean getEmailTemplateText(String string, String l_module, String l_functionCode, String l_eventID,
			Com_Alert_Template_Mst com_alert_temp_mst3);

	void saveUploadFileDtl(Ftp_Webportal_File_Upload_Dtl saveUploadFileDtlObj);

	void saveWbpfiledtl(Ftp_Wbp_File_Dtl wbpfiledtlObj);

	String getSMTPUserName();

	String getSMTPPassword();

	String getSenderEamilName();

	boolean updatePassword(String encrypt, String passwordFlag, String folderName);

}
