package com.key_stones.DTO;


import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class CustomerDTO {
	//public Long id;	
	public boolean active;
	public String address;
	public String contact_person;
	public String phone;
	public String user_email;
	
	
	
}

