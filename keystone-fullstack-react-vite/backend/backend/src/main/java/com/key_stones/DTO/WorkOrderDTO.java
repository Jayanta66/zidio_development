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
	
	public Long id;
	public String workOrderCode;
	public String title;
	public String description;
	public Priority priority;
//	public WorkStatus workStatus;
	public WorkStatus status;
	public Long customerId;
	public Long siteId;
	public Long technicianId;
	public LocalDateTime createdAt;
	public LocalDateTime slaDueDate;
	public LocalDateTime updatedAt;


}
