package com.key_stones.controller;

import java.security.Principal;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.key_stones.DTO.AuthResponse;
import com.key_stones.DTO.ChangePasswordRequestDTO;
import com.key_stones.DTO.ForgotPasswordDTO;
import com.key_stones.DTO.LoginRequestDTO;
import com.key_stones.DTO.RegisterRequestDTO;
import com.key_stones.DTO.ResetPasswordDTO;
import com.key_stones.entity.UserAuth;
import com.key_stones.repository.UserAuthRepository;
import com.key_stones.service.UserAuthService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/user_auth")
@RequiredArgsConstructor
public class UserAuthController {
	
	@Autowired
	private UserAuthService  userService;
	
	@Autowired
    public	UserAuthRepository userAuthRepository;
	
    @GetMapping("/me")
    public ResponseEntity<Map<String, Object>> currentUser(Principal principal) {
        UserAuth user = userAuthRepository.findByUserEmail(principal.getName())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return ResponseEntity.ok(Map.of(
                "user_email", user.getUserEmail(),
                "first_name", user.getFirstName() == null ? "" : user.getFirstName(),
                "last_name", user.getLastName() == null ? "" : user.getLastName(),
                "role", user.getRole() == null ? "" : user.getRole().name()
        ));
    }
	
	@PostMapping("/register")
	public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequestDTO register){
		return ResponseEntity.ok(userService.register(register));
	}
	
	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody LoginRequestDTO login){
		String token=userService.login(login);
		//return ResponseEntity.ok("Login successfully");
		
		return ResponseEntity.ok(token);

	}
	
	
	@PostMapping("/forgot-password")
	public ResponseEntity<String> forgotPassword(@RequestBody ForgotPasswordDTO forgotPassword ){
		userService.forgotPassword(forgotPassword);
		return ResponseEntity.ok("Reset password link has sent over on your registed mail");
		
	}
	
	@PostMapping("/reset-password")
	public ResponseEntity<String> resetPassword(@RequestBody ResetPasswordDTO resetPassword){
		
		userService.resetPassword(resetPassword);
		return ResponseEntity.ok("Password reset successfull");
	}
	
	@PostMapping("/logout")
	public ResponseEntity<String> logout(HttpServletRequest request){
		return ResponseEntity.ok(userService.logout(request));
	}
	
    @PutMapping("/change-password")
    public ResponseEntity<String> changePassword(@RequestBody ChangePasswordRequestDTO request) {
        try {
            // principal.getName() extracts the logged-in username securely
            userService.changePassword(request);
            return ResponseEntity.ok("Password updated successfully!");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
	
	
}
