package com.key_stones.repository;

import java.util.Optional;
import java.util.Set;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.key_stones.DTO.NotificationDTO;
import com.key_stones.entity.Notification;
import com.key_stones.entity.UserAuth;


@Repository
public interface NotificationRepository extends JpaRepository<Notification,Long> {

	Optional<Notification> findByEventType(String event_type);

//	Optional<Notification> findByEventType(String event_type);


	
	
	
}