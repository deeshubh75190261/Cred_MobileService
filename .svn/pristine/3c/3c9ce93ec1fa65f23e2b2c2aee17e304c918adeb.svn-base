package com.credentek.fantailp.config;

import java.util.Date;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Component
public class JwtUtil {
	
	protected Logger log = LogManager.getLogger(JwtUtil.class);
	
	@Autowired
	private Environment env;

	public String generateToken(Authentication authDtls) {
		String secret = env.getProperty("jwt.token.secret");
		String expirationTime = env.getProperty("jwt.token.expiration");
		int expTime = Integer.parseInt(expirationTime);
		return Jwts.builder().setSubject(authDtls.getName()).setIssuedAt(new Date()).setExpiration(new Date((new Date()).getTime()+expTime)).signWith(SignatureAlgorithm.HS256, secret).compact();
	}
	
	public String getTokenUsername(String token) {
		String secret = env.getProperty("jwt.token.secret");
		return Jwts.parser().setSigningKey(secret).parseClaimsJws(token).getBody().getSubject();
	}
	
	public boolean validateToken(String token) {
		String secret = env.getProperty("jwt.token.secret");
		try {
			Jwts.parser().setSigningKey(secret).parseClaimsJws(token);
			return true;
		}catch(Exception ex) {
			log.error("Invalid Token, "+token);
		}
		return false;
	}
	
}

