package com.key_stones.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.key_stones.DTO.CustomerDTO;
import com.key_stones.service.CustomerService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {
	
	@Autowired
	private CustomerService customerService;
	
	@PostMapping("/create")
	public ResponseEntity<CustomerDTO>createCustomer(@RequestBody CustomerDTO cus){
	
		//	return ResponseEntity.ok("new Customer created successfully");

		return ResponseEntity.ok(customerService.createCustomer(cus));
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<CustomerDTO>updateCustomer(@PathVariable Long id,@RequestBody CustomerDTO Cust){
		return ResponseEntity.ok(customerService.UpdateCustomer(id, Cust));
	}
	
	@GetMapping("/getCus/{id}")
	public ResponseEntity<CustomerDTO>getCustomer(@RequestParam Long id){
		return ResponseEntity.ok(customerService.getCustomer(id));
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<List<CustomerDTO>>getAllCustomer(){
		return ResponseEntity.ok(customerService.gettAlCustomer());
	}
//	@DeleteMapping("/delete/{id}")
//	public ResponseEntity<String>deleteCustomer(@PathVariable Long id){
//		customerService.deleteCustomer(id);
//		return ResponseEntity.ok("Customer deleted successfully");
//	}
	

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> delete(@PathVariable Long id){
		customerService.deleteCustomer(id);
		return ResponseEntity.ok("Technician delete successfully");}

}
