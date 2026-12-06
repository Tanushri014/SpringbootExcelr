package com.excelr.ExcelrSeptJFSD.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.excelr.ExcelrSeptJFSD.entity.Customer;
import com.excelr.ExcelrSeptJFSD.entity.Player;
import com.excelr.ExcelrSeptJFSD.exception.CustomerNotFoundException;
import com.excelr.ExcelrSeptJFSD.exception.ListDoesNotExists;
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

	public List<Customer> allCustomers() {
		List <Customer> allCustomers=customerRepository.findAll();
		if(allCustomers.isEmpty()) {
			throw new ListDoesNotExists ("No customers are present yet");
		}
		return allCustomers;
		
	}
	
	
	
	public Customer singleCustomer(int id){
		
return customerRepository.findById(id).
		orElseThrow(()->new CustomerNotFoundException("Customer not found with id:" + id));
		
		//responceEntity
		//what to return here without getting null pointerexception like can we ues optional or questionmarks
		//we can use optional and orElseThrow 
			//if exist return the object 
			//if not  then throw the exception
		
	}
	
	public void  deleteCustomer(int id){
		
		customerRepository.deleteById(id);
		
	
	
	//responceEntity
	//what to return here without getting null pointerexception like can we ues optional or questionmarks
	
	
}

	public void createCustomer(Customer customer) {
		customerRepository.save(customer);
		
	}
		
		public Customer searchByKeyword(String name) {
			 return customerRepository.findByCustomerName(name)
			            .orElseThrow(() ->
			                new CustomerNotFoundException(
			                    "No matching customer found with name: " + name
			                )
			            );
		}
		
}
