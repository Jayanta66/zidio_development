package com.key_stones.entity;

import java.util.Date;

import com.key_stones.ENUM.Role;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Table(name="user_auth")
@Entity
@Builder
public class UserAuth {
	/*
	public String firstName;
	public String lastName;
	public String userEmail;
	public String phone;
	public String password;
	public Role role;
	
	
	
	CREATE TABLE `user_auth` (
  `id` bigint NOT NULL,
  `first_name` varchar(255) DEFAULT NULL,
  `last_name` varchar(255) DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL,
  `phone` varchar(255) DEFAULT NULL,
  `reset_token` varchar(255) DEFAULT NULL,
  `reset_token_expire` datetime(6) DEFAULT NULL,
  `rest_token` varchar(255) DEFAULT NULL,
  `role` enum('ADMIN','CUSTOMER','DISPATCHER','MANAGER','TECHNICIAN') DEFAULT NULL,
  `user_email` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`id`)
) 
*/
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;


	@Column(name="first_name",nullable=true)
	private String firstName;
	
	
	@Column(name="last_name",nullable=true)
	private String lastName;
	
	@Column(name="user_email",nullable=true, unique=true)
	private String userEmail;
	
	@Column(name="phone",nullable=true)
	private String phone;
	
	@Column(name="password")
	private String password;
	
	@Enumerated(EnumType.STRING)
	private Role role;
	
	
	
	
	@Column(name="reset_token")
	private String resetToken;
	
	@Column(name="reset_token_expire")
	private Date resetTokenExpire;
	
	@Column(name="rest_token")
	private String restToken;
	
    private String currentpassword;
    private String new_password;
    private String confirm_password;


	
	
}
