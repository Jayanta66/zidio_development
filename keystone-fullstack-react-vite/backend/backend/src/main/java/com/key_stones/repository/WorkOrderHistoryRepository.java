package com.key_stones.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.key_stones.entity.WorkOrderHistory;

public interface WorkOrderHistoryRepository extends JpaRepository<WorkOrderHistory, Long> {

}
