package com.key_stones.DTO;

import com.key_stones.ENUM.Role;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class RegisterRequestDTO {
	
	/*
	 * 	public UserAuth(String firstName, String lastName, String userEmail, String password, String phone, Role role) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.userEmail = userEmail;
		this.password = password;
		this.phone = phone;
		this.role = role;
	}

	 *  
	 *  */
//	@Column(name="first_name")
	public String first_name;
	public String last_name;
	public String password;
	public String phone;
	public Role role;
	public String user_email;

	

}