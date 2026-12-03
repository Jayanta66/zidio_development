package com.key_stones.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.key_stones.entity.EmailLogs;

@Repository
public interface EmailLogRepository extends JpaRepository<EmailLogs, Long> {

}
