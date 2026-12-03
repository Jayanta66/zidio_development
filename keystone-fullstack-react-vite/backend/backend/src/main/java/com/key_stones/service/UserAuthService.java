package com.key_stones.service;



import java.util.Date;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.key_stones.DTO.AuthResponse;
import com.key_stones.DTO.ChangePasswordRequestDTO;
import com.key_stones.DTO.ForgotPasswordDTO;
import com.key_stones.DTO.LoginRequestDTO;
import com.key_stones.DTO.RegisterRequestDTO;
import com.key_stones.DTO.ResetPasswordDTO;
import com.key_stones.entity.UserAuth;
//import com.key_stones.Entity.UserAuth;
//import com.key_stones.Repository.UserAuthRepository;
//import com.key_stones.Security.EmailService;
//import com.key_stones.Security.JWTTokenUtil;
//import com.key_stones.Security.TokenKillService;
import com.key_stones.repository.UserAuthRepository;
import com.key_stones.security.EmailService;
import com.key_stones.security.JWTTokenUtil;
import com.key_stones.security.TokenKillService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;

@Service
public class UserAuthService {
	
	@Autowired
	private UserAuthRepository userRepo;
	@Autowired
	private JWTTokenUtil jwtUtil;
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private EmailService emailService;
	@Autowired
	private TokenKillService tokenKillService;
	
	
	public AuthResponse register(RegisterRequestDTO register) {
		
		Optional<UserAuth>existingUser= userRepo.findByUserEmail(register.user_email);
		if(existingUser.isPresent()) {
			throw new RuntimeException("User already exist");
		}
		UserAuth user= new UserAuth();
		
		user.setFirstName(register.first_name);
		user.setLastName(register.last_name);
		user.setPassword(passwordEncoder.encode(register.password));
		user.setPhone(register.phone);
		user.setRole(register.role);
		user.setUserEmail(register.user_email);

		userRepo.save(user);
		
		String token= jwtUtil.generateToken(user);
		
		return new AuthResponse(token,"User register successfully");
		
		
	}
	
	public String login(LoginRequestDTO login) {
		
		UserAuth user= userRepo.findByUserEmail(login.user_email)
				     .orElseThrow(()-> new RuntimeException("User not found"));
		if(!passwordEncoder.matches(login.password, user.getPassword())) {
			throw new RuntimeException("Invalid credential");
		}
		
		return jwtUtil.generateToken(user);
	}

public void forgotPassword(ForgotPasswordDTO forgotPassword) {
		
		UserAuth user= userRepo.findByUserEmail(forgotPassword.user_email)
				               .orElseThrow(()-> new RuntimeException("User not found"));
		
		String reset_token= UUID.randomUUID().toString();
		
		user.setResetToken(reset_token);
		user.setResetTokenExpire(new Date(System.currentTimeMillis()+ 10*60*1000));
		
		userRepo.save(user);
		
		System.out.println("Reset password:"+reset_token);
		
		String resetPasswodLink="http://localhost:6969/auth/reset-password?token="+reset_token;

		emailService.sentResetPasswordLink(user.getUserEmail(),resetPasswodLink);
	}

public void resetPassword(ResetPasswordDTO resetPassword) {
	
	UserAuth user =userRepo.findByRestToken(resetPassword.reset_token)
			       .orElseThrow(()-> new RuntimeException("Invalid password"));
	
	if(user.getResetTokenExpire().before(new Date())) {
		throw new RuntimeException("Reset Password link Expired ");
		
	}
	
	user.setPassword(passwordEncoder.encode(resetPassword.password));
	user.setResetToken(resetPassword.reset_token);
	user.setResetTokenExpire(null);
	
	userRepo.save(user);
}
	
public String logout(HttpServletRequest request) {
	
	String header= request.getHeader("Authorization");
	String token=jwtUtil.extractToken(header);
	
	if(token != null) {
		tokenKillService.blockListToken(token);
	}
	return "Logged out successfully";
}

@Transactional
public void changePassword(ChangePasswordRequestDTO request) {
	UserAuth user = userRepo.findByUserEmail(request.user_email)
            .orElseThrow(() -> new RuntimeException("User not found"));

    // 1. Verify that the old password matches the database hash
    if (!passwordEncoder.matches(request.getCurrentpassword(), user.getPassword())) {
    	throw new IllegalArgumentException("Incorrect current password");
    }

    // 2. Check if the two new password entries match
    if (!request.getConfirm_password().equals(request.getConfirm_password())) {
        throw new IllegalArgumentException("New passwords do not match");
    }

    // 3. Encrypt the new password and save it
    user.setPassword(passwordEncoder.encode(request.getConfirm_password()));
    userRepo.save(user);
}




}

