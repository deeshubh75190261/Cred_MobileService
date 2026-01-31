package com.credentek.fantailp.config;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.credentek.fantailp.dao.AuthenticationDaoImpl;
import com.credentek.fantailp.entity.Ftp_User_Mst;

public class AuthenticatedUserDtls implements UserDetails {
	public static final long serialVersionUID = 10L;

	private String userName;
	private String password;
	private boolean enabled;
	private List<GrantedAuthority> authorities;

	public AuthenticatedUserDtls(Ftp_User_Mst ftpUserMstObj) {
		this.userName = ftpUserMstObj.getUser_name();
		this.password = ftpUserMstObj.getEncrypted_passwd();
		this.enabled = true;
		this.authorities = getAuthorities(ftpUserMstObj.getRole_id());
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return authorities;
	}

	@Override
	public String getPassword() {
		return password;
	}

	@Override
	public String getUsername() {
		return userName;
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@Override
	public boolean isEnabled() {
		return enabled;
	}

	@Override
	public String toString() {
		return "SecuredUser [userName=" + userName + ", password=" + password + ", enabled=" + enabled
				+ ", authorities=" + authorities + "]";
	}

	public List<GrantedAuthority> getAuthorities(String roleId) {
		AuthenticationDaoImpl authDtls = new AuthenticationDaoImpl();
		String roleDesc = authDtls.getUserRoleDescription(roleId);
		List<GrantedAuthority> authoritiesList = new ArrayList<GrantedAuthority>();
		authoritiesList.add(new SimpleGrantedAuthority(roleDesc));
		return authoritiesList;
	}

}
