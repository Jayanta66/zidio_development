package com.key_stones.entity;

import java.time.LocalDateTime;

import com.key_stones.ENUM.Priority;
import com.key_stones.ENUM.WorkStatus;

import jakarta.persistence.*;
import lombok.*;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name="work_order")
@Entity
@Builder
public class WorkOrder {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private String workOrderCode;

	
	@Column(nullable=false)
	private String title;
	
	@Column(length=500)
	private String description;
	
	@Enumerated(EnumType.STRING)
	private Priority priority;
	
	@Enumerated(EnumType.STRING)	
	private WorkStatus workStatus;
	
	private Long customerId;
	private Long siteId;
	private Long technicianId;
	
	private LocalDateTime createdAt;
	private LocalDateTime slaDueDate;
	private LocalDateTime updatedAt;

}
