package com.key_stones.service;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.key_stones.DTO.EmailLogsDTO;
import com.key_stones.DTO.NotificationDTO;
import com.key_stones.entity.EmailLogs;
import com.key_stones.entity.Notification;
import com.key_stones.repository.NotificationRepository;
import com.key_stones.security.EmailService;

import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service

@RequiredArgsConstructor
@Slf4j
public class NotificationService {
	

	
	@Autowired
	private NotificationRepository notificationRepo;
	

	
//    private final NotificationRepo notificationRepo;
    private final JavaMailSender mailSender;
//    private final TemplateEngine templateEngine;
    
    
    

	
//    @Async
//	public void notification(NotificationDTO notifications) {
//		
//
//		String event_type=notifications.getEvent_type();
//		String subject = notifications.getSubject();
//		Set<String> recepientEmail=notifications.getRecepient_email();
//		String message=notifications.getMessage();
//		
//		if(recepientEmail==null) {
//			recepientEmail=new HashSet<String>();
//		}
//		
//		//		notificationRepo.findByEventType(notifications.getEventType()).ifPresent(notify->notifications.getReceipentEmail());
//	
//		
//		
//		
//	
//		Optional<Notification> notification = notificationRepo.findByEventType(notifications.getEvent_type());
//		
//		if(notification.isPresent()) {
//			Notification note = notification.get();
//		}
//		
//		
////		
////		if(recepientEmail!=null || recepientEmail.isEmpty()) {
////			return;
////		}
//		
//		
//		if(recepientEmail==null || recepientEmail.isEmpty()) {
//			return;
//		}
//		 
//		for(String email:recepientEmail) {
//			
//			emailService.notify();
//			
//			Notification notify = new Notification();
//			
//			notify.setRecepient_email(email);
//			notify.setSubject(subject);
//			notify.setMessage(message);
//			notify.setEventType(event_type);
//			notify.setSentAt(LocalDateTime.now());
//		
//			notificationRepo.save(notify);
//		}
    	

    	
//        try {
//            MimeMessage mimeMessage = mailSender.createMimeMessage();
//
//            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage,true);
//
//            
//
//            	helper.setTo( notifications.recepient_email);
//            	helper.setSubject(notifications.getSubject());
//            	helper.setText("", true);
//            	mimeMessage.setText(notifications.getMessage());
//          //  	mimeMessage.setText(notifications.getEvent_type());
//
//
//
//            mailSender.send(mimeMessage);
//            log.info("Email sent out");
//        	
//        	
//
//
//            //save to our database table
//            Notification notificationToSave = Notification.builder()
//                    .recepient_email(notifications.getRecepient_email())
//                    .subject(notifications.getSubject())
//                    .message(notifications.getMessage())
//                   .eventType(notifications.getEvent_type())
//                   .sentAt(notifications.getSentAt())
//             //       .user(user)
//                    .build();
//
//   // 		EmailLogs logs = new EmailLogs(email.recipientEmail,email.subject,email.body,email.sentStatus);
//
//            notificationRepo.save(notificationToSave);
//
//        }catch (Exception e){
//            log.info(e.getMessage());
//        }
//		
//	}
	

//###############################################



//	public void notification(NotificationDTO notifications) {

	public void notification(String event_type, String subject, String recepient_email, String message,
			boolean isHtmlMail) {
		try {
			MimeMessage mimeMessage = mailSender.createMimeMessage();

			// use the true flag to indicate you need a multipart message
			MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

	//		helper.setFrom(fromEmailAddress);
			helper.setTo(recepient_email.toString());
			helper.setSubject(subject);

			if (isHtmlMail) {
				helper.setText("<html><body>" + message + "</html></body>", true);
			} else {
				helper.setText(message);
			}

			// add the file attachment
//			for (File file : attachments) {
//				FileSystemResource fr = new FileSystemResource(file);
//				helper.addAttachment(file.getName(), fr);
//			}

			mailSender.send(mimeMessage);

			System.out.println("Email sending with multiple attachments complete.");

          //save to our database table
          Notification notificationToSave = Notification.builder()
                  .recepient_email(recepient_email)
                  .subject(subject)
                  .message(message)
                 .eventType(event_type)
                 .isHtmlMail(isHtmlMail)
                 .sentAt(LocalDateTime.now())
           //       .user(user)
                  .build();

 // 		EmailLogs logs = new EmailLogs(email.recipientEmail,email.subject,email.body,email.sentStatus);

          notificationRepo.save(notificationToSave);
		} catch (Exception e) {
			e.printStackTrace();
		}		
	} 
    
}