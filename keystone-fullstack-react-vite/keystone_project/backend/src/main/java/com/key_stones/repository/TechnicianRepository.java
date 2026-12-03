package com.key_stones.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.key_stones.ENUM.AvialableStatus;
import com.key_stones.entity.Technician;


@Repository
public interface TechnicianRepository extends JpaRepository<Technician, Long> {

	Optional<Technician> findByEmpCode(String empCode);
	Optional<Technician> findByEmail(String email);
	List<Technician>findByActiveTrue();
	List<Technician>findByAvialableStatus(AvialableStatus available);
	
	boolean existsByEmpCode(String empCode);
	boolean existsByEmail(String email);
	
	
}
