package com.key_stones.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.key_stones.DTO.AssignmentRequestDTO;
import com.key_stones.DTO.WorkOrderDTO;
import com.key_stones.ENUM.Priority;
import com.key_stones.ENUM.WorkStatus;
import com.key_stones.entity.WorkOrder;
import com.key_stones.entity.WorkOrderHistory;
import com.key_stones.repository.WorkOrderHistoryRepository;
import com.key_stones.repository.WorkOrderRepository;
import com.key_stones.repository.TechnicianRepository;
import com.key_stones.security.WorkOrderWorkFlow;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class WorkOrderServiceImpl implements WorkOrderService {

    private final WorkOrderRepository workOrderRepo;
    private final WorkOrderHistoryRepository historyRepo;
    private final TechnicianRepository technicianRepo;
    private final WorkOrderWorkFlow workflow;

    @Override
    public WorkOrderDTO createWorkOrder(WorkOrderDTO request) {
        if (request == null || request.getTitle() == null || request.getTitle().isBlank()) {
            throw new IllegalArgumentException("Work order title is required");
        }
        if (request.getPriority() == null) {
            throw new IllegalArgumentException("Work order priority is required");
        }
        LocalDateTime now = LocalDateTime.now();
        WorkOrder work = new WorkOrder();
        work.setWorkOrderCode(request.getWorkOrderCode() == null || request.getWorkOrderCode().isBlank()
                ? "WO-" + System.currentTimeMillis() : request.getWorkOrderCode());
        work.setTitle(request.getTitle().trim());
        work.setDescription(request.getDescription());
        work.setPriority(request.getPriority());
        work.setWorkStatus(request.getStatus() == null ? WorkStatus.NEW : request.getStatus());
        work.setCustomerId(request.getCustomerId());
        work.setSiteId(request.getSiteId());
        work.setTechnicianId(request.getTechnicianId());
        work.setCreatedAt(now);
        work.setUpdatedAt(now);
        work.setSlaDueDate(request.getSlaDueDate() == null ? calculateSLA(request.getPriority()) : request.getSlaDueDate());
        return toDto(workOrderRepo.save(work));
    }

    @Override
    @Transactional(readOnly = true)
    public WorkOrderDTO getWorkOrder(Long id) {
        return toDto(find(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<WorkOrderDTO> getAllWorkOrder() {
        return workOrderRepo.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public WorkOrderDTO updateWO(Long id, WorkOrderDTO request) {
        WorkOrder work = find(id);
        if (request.getTitle() != null && !request.getTitle().isBlank()) work.setTitle(request.getTitle().trim());
        if (request.getDescription() != null) work.setDescription(request.getDescription());
        if (request.getPriority() != null) {
            work.setPriority(request.getPriority());
            if (request.getSlaDueDate() == null) work.setSlaDueDate(calculateSLA(request.getPriority()));
        }
        if (request.getCustomerId() != null) work.setCustomerId(request.getCustomerId());
        if (request.getSiteId() != null) work.setSiteId(request.getSiteId());
        if (request.getTechnicianId() != null) work.setTechnicianId(request.getTechnicianId());
        if (request.getSlaDueDate() != null) work.setSlaDueDate(request.getSlaDueDate());
        work.setUpdatedAt(LocalDateTime.now());
        return toDto(workOrderRepo.save(work));
    }

    @Override
    public WorkOrderDTO assignedRequest(Long id, AssignmentRequestDTO request) {
        if (request == null || request.getTechnicianId() == null) {
            throw new IllegalArgumentException("technicianId is required");
        }
        technicianRepo.findById(request.getTechnicianId())
                .orElseThrow(() -> new IllegalArgumentException("Technician not found: " + request.getTechnicianId()));
        WorkOrder work = find(id);
        if (work.getWorkStatus() != WorkStatus.NEW && work.getWorkStatus() != WorkStatus.ASSIGNED) {
            throw new IllegalStateException("Only NEW or ASSIGNED work orders can be assigned");
        }
        WorkStatus old = work.getWorkStatus();
        work.setTechnicianId(request.getTechnicianId());
        work.setWorkStatus(WorkStatus.ASSIGNED);
        work.setUpdatedAt(LocalDateTime.now());
        WorkOrder saved = workOrderRepo.save(work);
        addHistory(saved.getId(), old, WorkStatus.ASSIGNED, "Technician assigned");
        return toDto(saved);
    }

    @Override
    public WorkOrderDTO changesStatus(Long id, WorkStatus status, String performedBy) {
        if (status == null) throw new IllegalArgumentException("status is required");
        WorkOrder work = find(id);
        WorkStatus old = work.getWorkStatus() == null ? WorkStatus.NEW : work.getWorkStatus();
        if (!workflow.isAllowed(old, status)) {
            throw new IllegalStateException("Status transition not allowed: " + old + " -> " + status);
        }
        work.setWorkStatus(status);
        work.setUpdatedAt(LocalDateTime.now());
        WorkOrder saved = workOrderRepo.save(work);
        addHistory(saved.getId(), old, status, performedBy == null ? "system" : performedBy);
        return toDto(saved);
    }

    @Override
    public void deleteWO(Long id) {
        WorkOrder work = find(id);
        workOrderRepo.delete(work);
    }

    private WorkOrder find(Long id) {
        return workOrderRepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Work order not found: " + id));
    }

    private void addHistory(Long id, WorkStatus from, WorkStatus to, String note) {
        WorkOrderHistory history = new WorkOrderHistory();
        history.setWorkOrderId(id);
        history.setFromStatus(from);
        history.setToStatus(to);
        history.setChangedBy(note);
        history.setChangedAt(LocalDateTime.now());
        history.setNote(note);
        historyRepo.save(history);
    }

    private LocalDateTime calculateSLA(Priority priority) {
        LocalDateTime now = LocalDateTime.now();
        return switch (priority) {
            case CRITICAL -> now.plusHours(6);
            case HIGH -> now.plusHours(12);
            case MEDIUM -> now.plusHours(24);
            case LOW -> now.plusHours(72);
        };
    }

    private WorkOrderDTO toDto(WorkOrder work) {
        WorkOrderDTO dto = new WorkOrderDTO();
        dto.setId(work.getId());
        dto.setWorkOrderCode(work.getWorkOrderCode());
        dto.setTitle(work.getTitle());
        dto.setDescription(work.getDescription());
        dto.setPriority(work.getPriority());
        dto.setStatus(work.getWorkStatus());
        dto.setCustomerId(work.getCustomerId());
        dto.setSiteId(work.getSiteId());
        dto.setTechnicianId(work.getTechnicianId());
        dto.setCreatedAt(work.getCreatedAt());
        dto.setSlaDueDate(work.getSlaDueDate());
        dto.setUpdatedAt(work.getUpdatedAt());
        return dto;
    }
}
