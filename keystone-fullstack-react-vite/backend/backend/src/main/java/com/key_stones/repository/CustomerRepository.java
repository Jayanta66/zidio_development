package com.key_stones.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.key_stones.entity.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

	
	Optional<Customer>findByUserEmail(String user_email);
	Optional<Customer>findByUserPhone(String phone);
	

	boolean existsByUserEmail(String user_email);
	boolean existsByUserPhone(String phone);

}
