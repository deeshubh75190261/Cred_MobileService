package com.credentek.fantailp.service;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.credentek.fantailp.config.AuthenticatedUserDtls;
import com.credentek.fantailp.dao.AuthenticationDaoImpl;
import com.credentek.fantailp.entity.Ftp_User_Mst;

@Service
public class AuthenticationService implements UserDetailsService {

	protected Logger log = LogManager.getLogger(AuthenticationService.class);

	@Autowired
	private AuthenticationDaoImpl authenticationDaoImpl;

	@Override
	public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
		log.info("Inside AuthenticationService's loadUserByUsername: UserName=" + userName);
		List<Ftp_User_Mst> exiUserList = authenticationDaoImpl.getUserByUserName(userName);
		Ftp_User_Mst ftpUserMstObj = null;
		if (exiUserList.size() == 0) {
			throw new UsernameNotFoundException(userName + ", Not Found");
		}
		if (exiUserList.size() > 0) {
			ftpUserMstObj = exiUserList.get(0);
		}
		return new AuthenticatedUserDtls(ftpUserMstObj);
	}

}

