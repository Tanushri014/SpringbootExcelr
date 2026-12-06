package com.excelr.ExcelrSeptJFSD.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(ListDoesNotExists.class)
	public ResponseEntity<String> handleEmptyList(ListDoesNotExists e){
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
	}
	@ExceptionHandler(CustomerNotFoundException.class)
	public ResponseEntity<String> handleCustomerNotFound(
	        CustomerNotFoundException e) {

	    return ResponseEntity
	            .status(HttpStatus.NOT_FOUND)
	            .body(e.getMessage());
	}

}
