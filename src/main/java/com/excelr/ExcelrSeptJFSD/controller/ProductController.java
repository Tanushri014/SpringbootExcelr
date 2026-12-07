package com.excelr.ExcelrSeptJFSD.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.excelr.ExcelrSeptJFSD.dto.ProductDto;
import com.excelr.ExcelrSeptJFSD.entity.Product;
import com.excelr.ExcelrSeptJFSD.service.ProductService;

import jakarta.validation.Valid;
@RestController

public class ProductController {
	
	@Autowired
	ProductService productService;
	@PostMapping("/addProduct")
	public ResponseEntity<Product> createProduct( @Valid @RequestBody ProductDto productDto) {
		Product savedProduct=productService.addProductDb(productDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
		
		
	}
	
	//delete mapping 
	@DeleteMapping("/deleteProduct/{pid}")
	public String deleteProduct( @Valid @PathVariable("pid") int id) {
		return   productService.deleteProduct(id);
	
	}
		//update existing product
		@PutMapping("/updateProduct/{pid}")
		public String updateProduct(@PathVariable("pid") int id ,@Valid @RequestBody ProductDto dto) {
			return   productService.updateProduct(id,dto);
		
	}
		
		//Get mapping 
		@GetMapping("/getAllProduct")
		public List<Product> getAllProduct() {
			return   productService.getProductList();
		
		}

}
