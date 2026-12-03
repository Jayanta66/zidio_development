package com.key_stones.DTO;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import lombok.*;

@Data
//@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class NotificationDTO {
	
	public String event_type;
	public String subject;
	public String recepient_email;
	public String message;
	public final boolean isHtmlMail;
	private LocalDateTime sentAt=LocalDateTime.now();

}