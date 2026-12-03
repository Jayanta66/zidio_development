package com.key_stones.DTO;

import java.time.LocalDateTime;

import com.key_stones.ENUM.Priority;
import com.key_stones.ENUM.WorkStatus;
import com.key_stones.entity.WorkOrder;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class WorkOrderDTO {
	
	private Long id;
	private String workOrderCode;
	private String title;
	private String description;
	private Priority priority;
//	public WorkStatus workStatus;
	private WorkStatus status;
	private Long customerId;
	private Long siteId;
	private Long technicianId;
	private LocalDateTime createdAt;
	private LocalDateTime slaDueDate;
	private LocalDateTime updatedAt;


}
