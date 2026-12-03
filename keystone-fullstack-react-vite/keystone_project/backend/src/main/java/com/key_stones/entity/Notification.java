package com.key_stones.entity;


import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Set;

import com.key_stones.ENUM.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
//@NoArgsConstructor
@Getter
@Setter
@ToString
@Table(name="notification")
@Entity
@Builder

public class Notification {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;

	@Column(name="event_type", nullable=false)
	private String eventType;
	
	@Column(name="message",columnDefinition = "LONGTEXT", nullable=false)	 
	private String message;

	@Column(name="recepient_email", nullable=false)
	public String recepient_email;
	
	@Column(name="sent_at")	 
	private LocalDateTime sentAt=LocalDateTime.now();
	
	@Column(name="subject", nullable=false)
	private String subject;


	public final boolean isHtmlMail;



	

	
	


}