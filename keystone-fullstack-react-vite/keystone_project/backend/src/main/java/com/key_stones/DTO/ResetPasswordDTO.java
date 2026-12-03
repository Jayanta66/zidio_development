package com.key_stones.DTO;

import com.key_stones.ENUM.Role;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
//@Getter
//@Setter
@Builder
public class ResetPasswordDTO {
	
	public String reset_token;
	public String password;
	public String getReset_token() {
		return reset_token;
	}
	public void setReset_token(String reset_token) {
		this.reset_token = reset_token;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	

}