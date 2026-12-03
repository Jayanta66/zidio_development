package com.key_stones.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.key_stones.DTO.SiteDTO;
import com.key_stones.entity.Customer;
import com.key_stones.entity.Site;

@Repository
public interface SiteRepository extends JpaRepository<Site, Long> {


	List<Site> findByCustomerId(Long customerId);



}
