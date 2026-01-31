package com.credentek.fantailp.config;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class JwtRequestFilter extends OncePerRequestFilter {

	protected Logger log = LogManager.getLogger(JwtRequestFilter.class);

	@Autowired
	private JwtUtil jwtUtil;

	@Autowired
	private UserDetailsService userDetailsService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		String header = request.getHeader("Authorization");
		if (header != null && header.startsWith("Bearer ")) {
			String token = header.substring(7);
			if (jwtUtil.validateToken(token)) {
				String tokenUsername = jwtUtil.getTokenUsername(token);
				if (tokenUsername != null && SecurityContextHolder.getContext().getAuthentication() == null) {
					UserDetails userDtls = userDetailsService.loadUserByUsername(tokenUsername);
					UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
							userDtls.getUsername(), userDtls.getPassword(), userDtls.getAuthorities());
					SecurityContextHolder.getContext().setAuthentication(authToken);
				} else {
					log.info("Username is NULL or user authentication already set");
				}
			}
		} else {
//			log.info("Request does not contain Bearer token");
		}
		filterChain.doFilter(request, response);
	}

}

