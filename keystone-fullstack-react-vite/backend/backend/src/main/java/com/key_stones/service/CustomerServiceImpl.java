package com.key_stones.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.key_stones.DTO.CustomerDTO;
import com.key_stones.entity.Customer;
import com.key_stones.entity.UserAuth;
import com.key_stones.repository.CustomerRepository;

import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.key_stones.DTO.CustomerDTO;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

	@Autowired
	private CustomerRepository customerRepo;

	@Override
	public CustomerDTO createCustomer(CustomerDTO cus) {
		
					
//		if(customerRepo.findByUserEmail(cus.user_email).isPresent()) {
//		throw new RuntimeException("Customer already exist with this email");
//	}
//		if(customerRepo.findByUserPhone(cus.phone).isPresent()) {
//		throw new RuntimeException("Customer already exist with this phone number");
//	}
		
		
		if(customerRepo.existsByUserEmail(cus.user_email)) {
			throw new RuntimeException("Customer already exist with this email");
		}
		if(customerRepo.existsByUserPhone(cus.phone)) {
			throw new RuntimeException("Customer already exist with this phone number");
		}
		
		Customer customer= new Customer();
		customer.setUserEmail(cus.user_email);
		customer.setUserPhone(cus.phone);
		customer.setAddress(cus.address);
		customer.setContactPerson(cus.contact_person);
		customer.setActive(true);
		customer.setCreatedAt(LocalDateTime.now());
		
		customerRepo.save(customer);
		return mapDTO(customer);
		
	}
	
	@Override
	public CustomerDTO UpdateCustomer(Long id,CustomerDTO cust) {
		
		Customer customer = customerRepo.findById(id)
				     .orElseThrow(()-> new RuntimeException("Customer not found"));
		
		customer.setContactPerson(cust.contact_person);
		customer.setUserPhone(cust.phone);
		customer.setAddress(cust.address);
		customerRepo.save(customer);
		
		return mapDTO(customer);
		
	}
	
	private CustomerDTO mapDTO(Customer customers) {
		
		CustomerDTO dto = new CustomerDTO();
		
	//	dto.getId(customers.getId());
		dto.setUser_email(customers.getUserEmail());
		dto.setPhone(customers.getUserPhone());
		dto.setAddress(customers.getAddress());
		dto.setContact_person(customers.getContactPerson());
		dto.setActive(customers.isActive());
		
		return dto;
	}




	@Override
	public CustomerDTO getCustomer(Long id) {

		Customer customer = customerRepo.findById(id)
				.orElseThrow(()-> new RuntimeException("Customr not found"));

		return mapDTO(customer);
	}

	@Override
	public List<CustomerDTO> gettAlCustomer() {
		// TODO Auto-generated method stub
		return customerRepo.findAll().stream()
				.map(this::mapDTO).collect(Collectors.toList());
	}

	@Override
	public void deleteCustomer(Long id) {
		customerRepo.deleteById(id);		
	}

}
