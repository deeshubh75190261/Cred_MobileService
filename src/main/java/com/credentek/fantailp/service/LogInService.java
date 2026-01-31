package com.credentek.fantailp.service;

import com.credentek.fantailp.model.FtpUserMstModel;

public interface LogInService {

	public FtpUserMstModel logIn(FtpUserMstModel user);

	public String appLogout(FtpUserMstModel user);

	public boolean getValidateUser(String userId, String password, String userEmail);
	
	public boolean sendOtp(String userId, String userEmail);

	public String validateOtp(FtpUserMstModel user);

	public boolean setPassword(FtpUserMstModel user);

}
