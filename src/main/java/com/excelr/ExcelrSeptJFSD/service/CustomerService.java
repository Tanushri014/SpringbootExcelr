package com.excelr.ExcelrSeptJFSD.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.excelr.ExcelrSeptJFSD.entity.Customer;
import com.excelr.ExcelrSeptJFSD.entity.Player;
import com.excelr.ExcelrSeptJFSD.exception.CustomerNotFoundException;
import com.excelr.ExcelrSeptJFSD.exception.PlayerNotFoundException;
import com.excelr.ExcelrSeptJFSD.repository.CustomerRepository;
import com.excelr.ExcelrSeptJFSD.repository.PlayerRepository;

@Service
public class CustomerService {
	@Autowired
	CustomerRepository customerRepository;
	
	public void saveCustomer() throws CustomerNotFoundException {
		
		Customer c1=new Customer();
		c1.setCustomerCity("Pune");
		c1.setCustomerCompanyName("Tata");
		c1.setCustomerEmail("anvi@gmail.com");
		c1.setCustomerMobile(866839695);
		c1.setCustomerName("anvi");
		
		
		if(customerRepository.existsById(c1.getCustomerNo())) {
			throw new CustomerNotFoundException("Customer by this id already exists");
		}
		customerRepository.save(c1);
	}
}
