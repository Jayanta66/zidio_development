package com.key_stones.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.key_stones.DTO.AssignmentRequestDTO;
import com.key_stones.DTO.WorkOrderDTO;
import com.key_stones.ENUM.WorkStatus;
import com.key_stones.service.WorkOrderService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/work-orders")
@RequiredArgsConstructor
public class WorkOrderController {

    private final WorkOrderService workOrderService;

    @PreAuthorize("hasAnyRole('CUSTOMER','ADMIN','MANAGER','DISPATCHER')")
    @PostMapping
    public ResponseEntity<WorkOrderDTO> create(@RequestBody WorkOrderDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(workOrderService.createWorkOrder(request));
    }

    @PreAuthorize("hasAnyRole('CUSTOMER','ADMIN','MANAGER','DISPATCHER','TECHNICIAN')")
    @GetMapping
    public ResponseEntity<List<WorkOrderDTO>> getAll() {
        return ResponseEntity.ok(workOrderService.getAllWorkOrder());
    }

    @PreAuthorize("hasAnyRole('CUSTOMER','ADMIN','MANAGER','DISPATCHER','TECHNICIAN')")
    @GetMapping("/{id}")
    public ResponseEntity<WorkOrderDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(workOrderService.getWorkOrder(id));
    }

    @PreAuthorize("hasAnyRole('CUSTOMER','ADMIN','MANAGER','DISPATCHER')")
    @PutMapping("/{id}")
    public ResponseEntity<WorkOrderDTO> update(@PathVariable Long id, @RequestBody WorkOrderDTO request) {
        return ResponseEntity.ok(workOrderService.updateWO(id, request));
    }

    @PreAuthorize("hasAnyRole('ADMIN','MANAGER','DISPATCHER')")
    @PostMapping("/{id}/assign")
    public ResponseEntity<WorkOrderDTO> assign(@PathVariable Long id, @RequestBody AssignmentRequestDTO request) {
        return ResponseEntity.ok(workOrderService.assignedRequest(id, request));
    }

    @PreAuthorize("hasAnyRole('CUSTOMER','ADMIN','MANAGER','DISPATCHER','TECHNICIAN')")
    @PatchMapping("/{id}/status")
    public ResponseEntity<WorkOrderDTO> changeStatus(
            @PathVariable Long id,
            @RequestParam WorkStatus status,
            @RequestParam(required = false, defaultValue = "system") String performedBy) {
        return ResponseEntity.ok(workOrderService.changesStatus(id, status, performedBy));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        workOrderService.deleteWO(id);
        return ResponseEntity.noContent().build();
    }
}
