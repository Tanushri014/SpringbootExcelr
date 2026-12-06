package com.excelr.ExcelrSeptJFSD.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RestController;

import com.excelr.ExcelrSeptJFSD.exception.CustomerNotFoundException;
import com.excelr.ExcelrSeptJFSD.exception.PlayerNotFoundException;
import com.excelr.ExcelrSeptJFSD.service.CustomerService;
import com.excelr.ExcelrSeptJFSD.service.PlayerService;
@RestController
public class CustomerController {
	@Autowired
	CustomerService customerService;
	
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
