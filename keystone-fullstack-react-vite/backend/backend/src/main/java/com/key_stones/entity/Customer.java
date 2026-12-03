package com.key_stones.entity;


import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.*;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Table(name="customers")
@Entity
@Builder


public class Customer {

	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="user_email")
	private String userEmail;
	
	@Column(name="phone")
	private String userPhone;
	
	@Column(name="address")
	private String address;
	
	@Column(name="contact_person")
	private String contactPerson;
	
	private boolean active;
	private LocalDateTime createdAt= LocalDateTime.now();
	
	@OneToMany(mappedBy="customer",cascade=CascadeType.ALL)
	private List<Site>sites=new ArrayList<>();

//	private boolean existbyuseremail;
//	private boolean existbyuserphone;

}
