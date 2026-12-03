package com.key_stones.entity;

import java.time.LocalDateTime;

import com.key_stones.ENUM.AvialableStatus;

import jakarta.persistence.*;
import lombok.*;


@Data
@NoArgsConstructor
@AllArgsConstructor
//@Getter
//@Setter
@ToString
@Table(name="technician")
@Entity
@Builder
public class Technician {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="active")
	private boolean active=true;
	
	@Column(name="available")
	@Enumerated(EnumType.STRING)
	private AvialableStatus avialableStatus;
		
	@Column(name="city")
	private String city;
	
	@Column(name="created_at")
	private LocalDateTime createdAt;

	@Column(name="email")
	private String email;
		
	@Column(name="emp_code")
	private String empCode;
		
	@Column(name="name")
	private String name;

	@Column(name="phone")
	private String phone;
	
	@Column(name="specialization")
	private String specialization;


	@Column(name="state")
	private String state;
	
	@Column(name="zip_code")
	private String zipCode;
	
	public void onCreate() {
		if(createdAt==null) {
			createdAt=LocalDateTime.now();
		}
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public AvialableStatus getAvialableStatus() {
		return avialableStatus;
	}

	public void setAvialableStatus(AvialableStatus avialableStatus) {
		this.avialableStatus = avialableStatus;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getEmpCode() {
		return empCode;
	}

	public void setEmpCode(String empCode) {
		this.empCode = empCode;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getSpecialization() {
		return specialization;
	}

	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getZipCode() {
		return zipCode;
	}

	public void setZipCode(String zipCode) {
		this.zipCode = zipCode;
	}

	
	

}
