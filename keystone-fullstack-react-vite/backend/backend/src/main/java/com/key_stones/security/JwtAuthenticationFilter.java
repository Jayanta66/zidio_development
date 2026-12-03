package com.key_stones.security;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;


import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Service
public abstract class JwtAuthenticationFilter extends OncePerRequestFilter {

	
	
	private JWTTokenUtil jwtUtil;
	
	private final CustomUserDetailsService customUserDetailsService;
	
	public JwtAuthenticationFilter(JWTTokenUtil jwtUtil, CustomUserDetailsService customUserDetailsService) {
		this.customUserDetailsService= customUserDetailsService;
		this.jwtUtil=jwtUtil;
	}
	
	public void doFilter(HttpServletRequest request,
			            HttpServletResponse response,
			            FilterChain filterChain) throws Exception {
		
		String header =request.getHeader("Authorization");
		String token=null;
		
		
		if(StringUtils.hasText(header) && header.startsWith("Bearer ")) {
			
			token= header.substring(7);
		}
		
		
		
		if(token !=null && jwtUtil.validateToken(token)) {
			
			String userEmail=jwtUtil.getUserEmail(token);
			UserDetails userDetail= customUserDetailsService.loadUserByUsername(userEmail);
			
			UsernamePasswordAuthenticationToken auth= new UsernamePasswordAuthenticationToken(userDetail,null,userDetail.getAuthorities());
			
			
			auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
			SecurityContextHolder.getContext().setAuthentication(auth);
			
		}
		filterChain.doFilter(request, response);
		
	}

	
	
}