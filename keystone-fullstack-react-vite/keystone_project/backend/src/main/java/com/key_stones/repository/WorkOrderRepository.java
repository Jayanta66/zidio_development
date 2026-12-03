package com.key_stones.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.key_stones.entity.WorkOrder;

public interface WorkOrderRepository extends JpaRepository<WorkOrder, Long> {

}
