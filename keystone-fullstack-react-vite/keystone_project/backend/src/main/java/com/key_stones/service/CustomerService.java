package com.key_stones.service;

import java.util.List;

import com.key_stones.DTO.CustomerDTO;
public interface CustomerService {

	public CustomerDTO createCustomer(CustomerDTO cus);
	
	public CustomerDTO UpdateCustomer(Long id,CustomerDTO cust);
	
	public CustomerDTO getCustomer(Long id);
	
	public List<CustomerDTO> gettAlCustomer();
	
	public void deleteCustomer(Long id);
	
	
}
