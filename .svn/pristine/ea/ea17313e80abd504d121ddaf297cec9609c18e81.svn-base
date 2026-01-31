package com.credentek.fantailp.dao;

import java.util.List;

import com.credentek.fantailp.entity.Ftp_User_Mst;
import com.credentek.fantailp.model.FtpUserMstModel;

public interface LogInDao {

	public List<Ftp_User_Mst> getUserInfo(String userId);

	public String validateUserLogged(String userId, String clearLastLogIn);

	public String appLogout(FtpUserMstModel user);

	public Ftp_User_Mst fetchUserByuserIdAndEmail(String userId, String userEmail);

	public void updateUserOTpDtls(Ftp_User_Mst exiUser);

	public boolean updateExiUser(String userId, String user_pass);

}