package com.excelr.ExcelrSeptJFSD.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.excelr.ExcelrSeptJFSD.entity.Customer;
import com.excelr.ExcelrSeptJFSD.exception.CustomerNotFoundException;
import com.excelr.ExcelrSeptJFSD.exception.ListDoesNotExists;
import com.excelr.ExcelrSeptJFSD.exception.PlayerNotFoundException;
import com.excelr.ExcelrSeptJFSD.service.CustomerService;
import com.excelr.ExcelrSeptJFSD.service.PlayerService;
@RestController

public class CustomerController {
	@Autowired
	CustomerService customerService;
	//getAllCustomers
	
	@GetMapping("/allcustomers")
	public ResponseEntity<List<Customer> > getAllCustomers(){
			List<Customer> customerList=customerService.allCustomers();
			return ResponseEntity.ok(customerList);
		
		
	}
	//getCustomerWithId
	@GetMapping("/customer/{id}")
	public ResponseEntity<Customer> getCustomerById(@PathVariable int id){
		
			Customer customer=customerService.singleCustomer(id);
			return ResponseEntity.ok(customer);
		
		
	}
	//addCustomer
	
	@PostMapping("/add")
	public ResponseEntity<String> addCustomer(@RequestBody Customer customer){
		
			customerService.createCustomer(customer);
			return ResponseEntity.status(HttpStatus.CREATED).body("customer created");
	}
	
	
	
	
	//deleteWithId
	//getCustomerWithId
		@DeleteMapping("/delete/{id}")
		public String deleteCustomerById(@PathVariable int id){
			
				customerService.deleteCustomer(id);
				return "Customer with id :"+id+"is deleted succefully";
			
		}
	//updateCustomerWithId
	//keywordSearch
		@GetMapping("/search")
		public ResponseEntity<Customer> SearchByKeyword(@RequestParam String name){
			Customer customer=customerService.searchByKeyword(name);
			return ResponseEntity.ok(customer);
			
		}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	@GetMapping("/savecustomer")
	public String saveCustomer() {
		try {
			customerService.saveCustomer();
			return "created";
			
		}
		catch(CustomerNotFoundException e) {
			e.printStackTrace();
		}
		return "";
		
	}

}
