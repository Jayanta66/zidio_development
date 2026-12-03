package com.key_stones.security;

//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.http.SessionCreationPolicy;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
//
//@Configuration
//public class SecurityConfig<jwtUtil> {
//	
//	private JWTTokenUtil jwtUtil;
//	
//	private final CustomUserDetailsService customUserDetailsService;
//	
//	public SecurityConfig(JWTTokenUtil jwtUtil, CustomUserDetailsService customUserDetailsService) {
//		this.customUserDetailsService= customUserDetailsService;
//		this.jwtUtil=jwtUtil;
//	}
//	
//	@Bean
//	public AuthenticationManager authenticationManager(AuthenticationConfiguration config)throws Exception {
//		return config.getAuthenticationManager();
//		
//	}
//	
//	@Bean
//	public PasswordEncoder passwordEncoder() {
//		return new BCryptPasswordEncoder();
//	}
//	
//	@Bean
//	public JwtAuthenticationFilter jwtAuthenticationFilter(JWTTokenUtil jwtUtil,CustomUserDetailsService customUserDetailsService) {
//		return  jwtAuthenticationFilter(jwtUtil,customUserDetailsService);
//	}
//	
//	
////	@Bean
////	public JwtAuthenticationFilter jwtAuthenticationFilter() {
////		return new JwtAuthenticationFilter(jwtUtil,customUserDetailsService);
////	}
//	
//	
//	@Bean
//	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//		
//		http.csrf(csrf-> csrf.disable())
//		    .sessionManagement(sm-> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//		    .authorizeHttpRequests(auth-> auth.requestMatchers("/api/user_auth/**")
//		    		                          .permitAll()
//		    		                          .anyRequest());
////		http.addFilterBefore(jwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);
//
//		http.addFilterBefore(jwtAuthenticationFilter(jwtUtil,customUserDetailsService), UsernamePasswordAuthenticationFilter.class);
//		
//		return http.build();
//		
//		
//	}
//}


import java.util.List;

//package com.key_stones.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {
	
//	private JWTTokenUtil jwtUtil;
//	private final CustomUserDetailsService customUserDetailsService;
	
//	public SecurityConfig(JWTTokenUtil jwtUtil, CustomUserDetailsService customUserDetailsService) {
//		this.customUserDetailsService= customUserDetailsService;
//		this.jwtUtil=jwtUtil;
//	}
	
    private static final String[] SWAGGER_WHITELIST = {
            "/v3/api-docs/**",
            "/swagger-ui/**",
            "/swagger-ui.html",


    };
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config)throws Exception {
		return config.getAuthenticationManager();
		
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
//	@Bean
//	public JwtAuthenticationFilter jwtAuthenticationFilter() {
//		return new JwtAuthenticationFilter(jwtUtil,customUserDetailsService);
//	}
	
//	@Bean
//	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//		
//		http.csrf(csrf-> csrf.disable())
//		    .sessionManagement(sm-> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//		    .authorizeHttpRequests(auth-> auth.requestMatchers("/api/user_auth/**")
//		    									
//		    		                          .permitAll()
//		    		                          .anyRequest());
//											
//		
////		http.addFilterBefore(jwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);
//		
//		return http.build();
//		
//		
//	}
	

	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.csrf(c -> c.disable()).cors(c -> c.configurationSource(req -> {
			CorsConfiguration x = new CorsConfiguration();
			x.setAllowedOrigins(List.of("http://localhost:5173"));
			x.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
			x.setAllowedHeaders(List.of("*"));
			x.setAllowCredentials(true);
			return x;
		})).authorizeHttpRequests(a -> a.requestMatchers(SWAGGER_WHITELIST).permitAll()
				.requestMatchers("/api/user_auth/**",
						"/api/customers/**",
					//	"/customers/delete/{id}",
								"/api/notificatoins/**",
								"/api/technician/**",
								"/sites/**"
										          



				).permitAll().anyRequest().authenticated())
				.formLogin(f -> f.disable()).httpBasic(h -> {
				});
		return http.build();
	}
	
	
	
}



