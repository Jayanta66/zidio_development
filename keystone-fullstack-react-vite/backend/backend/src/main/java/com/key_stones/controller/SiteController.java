package com.key_stones.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.key_stones.DTO.SiteDTO;
import com.key_stones.entity.Site;
import com.key_stones.service.SiteService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/sites")
public class SiteController {
	
	@Autowired
	private SiteService siteService;
	
	@PostMapping("/create")
	public ResponseEntity<SiteDTO> createSite(@RequestBody SiteDTO site){
		
//		return ResponseEntity.ok(customerService.createCustomer(cus));

		
		return ResponseEntity.ok(siteService.createSite(site));
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<SiteDTO> updateSite(@PathVariable Long id, @RequestBody SiteDTO dtos){
		
		return ResponseEntity.ok(siteService.updateSite(id, dtos));
	}

	
	@GetMapping("/getSite/{id}")
	public ResponseEntity<SiteDTO> getSite(@PathVariable Long id){
		
		return ResponseEntity.ok(siteService.getSite(id));
	}
	
	@GetMapping("/all/{customer_id}")
	public ResponseEntity<List<SiteDTO>> getAllSite(@PathVariable Long customer_id){
		return ResponseEntity.ok(siteService.getAllSite(customer_id));
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteSite(@RequestParam Long id){
		siteService.deleteSite(id);
		return ResponseEntity.ok("Site deleted successfully");
	}
}
