package com.key_stones.entity;

import java.time.LocalDateTime;

import com.key_stones.ENUM.WorkStatus;

import jakarta.persistence.*;
import lombok.*;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name="work_history")
@Entity
@Builder
public class WorkOrderHistory {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private Long workOrderId;
	private WorkStatus fromStatus;
	private WorkStatus toStatus;
	private String changedBy;
	private LocalDateTime changedAt;
	@Column(length=10000)
	private String note;

}
