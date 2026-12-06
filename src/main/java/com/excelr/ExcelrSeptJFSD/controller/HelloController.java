package com.excelr.ExcelrSeptJFSD.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
  
	@RequestMapping("/test")
	public String test() {
		return "Welcome to springboot";
	}
	
	@RequestMapping("/test2")
	public String test2() {
		return "this is test 2 ";
	}
}
