package com.key_stones.controller;


import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.key_stones.DTO.NotificationDTO;
import com.key_stones.service.NotificationService;

@RestController
@RequestMapping("/api/notificatoins")
public class NotificationController {
	
	@Autowired
	private NotificationService  notificationService;
	
//	public String event_type;
//	public String subject;
//	public String recepient_email;
//	public String message;
//	public final boolean isHtmlMail;
//	private LocalDateTime sentAt=LocalDateTime.now();

//	
//	@PostMapping("/send")
//	public ResponseEntity<String> sendNotification(@RequestBody NotificationDTO notification){
//	
//		notificationService.notification(notification);
//		
//		return ResponseEntity.ok("Notification sent successfully");}
	
	
	
	@PostMapping("/send")
	public ResponseEntity<String> sendNotification(@RequestParam String event_type,@RequestParam String recepient_email,@RequestParam String subject,@RequestParam String message,@RequestParam  final boolean isHtmlMail){
	
		notificationService.notification(event_type,subject,recepient_email,message,isHtmlMail);
		
		return ResponseEntity.ok("Notification sent successfully");}

}