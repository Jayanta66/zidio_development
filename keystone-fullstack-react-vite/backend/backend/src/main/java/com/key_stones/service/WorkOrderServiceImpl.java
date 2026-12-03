package com.key_stones.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.key_stones.DTO.AssignmentRequestDTO;
import com.key_stones.DTO.WorkOrderDTO;
import com.key_stones.ENUM.Priority;
import com.key_stones.ENUM.WorkStatus;
import com.key_stones.entity.WorkOrder;
import com.key_stones.repository.WorkOrderHistoryRepository;
import com.key_stones.repository.WorkOrderRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WorkOrderServiceImpl implements WorkOrderService {
	
	@Autowired
	private WorkOrderRepository WorkOrderRepo;
	
	@Autowired
	private WorkOrderHistoryRepository WorkOrderHistoryRepo;

	@Override
	@Transactional
	public WorkOrderDTO createWorkOrder(WorkOrderDTO workOrder) {
		
		if(workOrder==null) {
			throw new RuntimeException("WO request can not be empty");
		}
		
		if(workOrder.title==null || workOrder.title.trim().isEmpty()) {
			throw new RuntimeException("WO title is required");
		}
		
		if(workOrder.priority==null) {
			throw new RuntimeException("WO priority is required");
		}

		WorkOrder wo = new WorkOrder();
		wo.setWorkOrderCode(workOrder.getWorkOrderCode());
		wo.setTitle(workOrder.title);
		wo.setDescription(workOrder.description);
		wo.setPriority(workOrder.priority);
		wo.setWorkStatus(workOrder.status);
		wo.setCustomerId(workOrder.customerId);
		wo.setId(workOrder.siteId);
		wo.setSlaDueDate(calculateSLA(workOrder.priority));
		wo.setCreatedAt(LocalDateTime.now());
		wo.setUpdatedAt(LocalDateTime.now());
		
		WorkOrderRepo.save(wo);
		return mapToDTO(wo);
	}

	@Override
	@Transactional
	public WorkOrderDTO getWorkOrder(Long id) {
		WorkOrder findWO = findingWO(id);
		
		
		return mapToDTO(findWO);
	}
	
	private WorkOrder findingWO(Long id) {
		if(id==null) {
			throw new RuntimeException("WO ID can not be empty");
		}
		return WorkOrderRepo.findById(id).orElseThrow( ()-> new RuntimeException("WO not found with this id :"+id));
	}
	

	@Override
	@Transactional
	public List<WorkOrderDTO> getAllWorkOrder() {
		// TODO Auto-generated method stub
		return WorkOrderRepo.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
	}

	@Override
	public WorkOrderDTO updateWO(Long id, WorkOrderDTO woDTO) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public WorkOrderDTO assignedRequest(Long id, AssignmentRequestDTO assign) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public WorkOrderDTO changesStatus(Long id, WorkStatus status, String performedBy) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteWO(Long id) {
		// TODO Auto-generated method stub

	}
	
	private LocalDateTime calculateSLA(Priority priority) {
		LocalDateTime now = LocalDateTime.now();
		switch(priority) {
		case CRITICAL : return now.plusHours(6);
		case HIGH : return now.plusHours(12);
		case MEDIUM : return now.plusHours(24);
		case LOW : return now.plusHours(72);
		
		default: return now.plusHours(24);

		
		
		}
	}
	

	private WorkOrderDTO mapToDTO(WorkOrder work) {
		
		WorkOrderDTO dto = new WorkOrderDTO();
		dto.setWorkOrderCode(work.getWorkOrderCode());
		dto.setDescription(work.getDescription());
		dto.setPriority(work.getPriority());
		dto.setStatus(work.getWorkStatus());
		dto.setCustomerId(work.getCustomerId());
		dto.setTechnicianId(work.getTechnicianId());
		dto.setTitle(work.getTitle());
		dto.setSiteId(work.getSiteId());
		dto.setCreatedAt(work.getCreatedAt());
		dto.setUpdatedAt(work.getUpdatedAt());
		
		dto.setSlaDueDate(null);
		
		return dto;
	}
	

	
	
}
