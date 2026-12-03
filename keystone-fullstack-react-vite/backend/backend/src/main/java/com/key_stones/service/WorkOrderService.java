package com.key_stones.service;

import java.util.List;

import com.key_stones.DTO.AssignmentRequestDTO;
import com.key_stones.DTO.WorkOrderDTO;
import com.key_stones.ENUM.WorkStatus;

public interface WorkOrderService {
	
	public WorkOrderDTO createWorkOrder(WorkOrderDTO workOrder);
	public WorkOrderDTO getWorkOrder(Long id);
	public List<WorkOrderDTO> getAllWorkOrder();
	public WorkOrderDTO updateWO(Long id, WorkOrderDTO woDTO);
	public WorkOrderDTO assignedRequest(Long id, AssignmentRequestDTO assign);
	public WorkOrderDTO changesStatus(Long id,WorkStatus status, String performedBy);
	public void deleteWO(Long id);
	

}
