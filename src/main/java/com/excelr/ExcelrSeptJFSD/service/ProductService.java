package com.excelr.ExcelrSeptJFSD.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.excelr.ExcelrSeptJFSD.repository.ProductRepository;
import com.excelr.ExcelrSeptJFSD.dto.ProductDto;
import com.excelr.ExcelrSeptJFSD.entity.Product;
import com.excelr.ExcelrSeptJFSD.exception.ProductNotFoundException;

@Service
public class ProductService {
	@Autowired
	ProductRepository productRepository;
	
	//add product to db 
	public Product addProductDb(ProductDto productDto) {
		
		//manual dto to object conversion later can be replaced by mapper 
		Product p=new Product();
		p.setProductCategory(productDto.getProductCategory());
		p.setProductDescription(productDto.getProductDescription());
		p.setProductName(productDto.getProductName());
		p.setProductPrice(productDto.getProductPrice());
		p.setProductUrl(productDto.getProductUrl());
		return productRepository.save(p);
		
		
	}
	
	public String deleteProduct(int id) {
		//check whether method exists or not 
		if(!productRepository.existsById(id)) {
			throw new ProductNotFoundException("Product with this id does not exists");
		}
		productRepository.deleteById(id);
		return "deleted";
	}
	
	public String updateProduct(int id,ProductDto productDto) {
		//first fetch tht person from database 
		//then with the help  of dto update it 
		
		Product p=productRepository.findById(id).orElseThrow(()->new  ProductNotFoundException("Product not found")); 
		
		p.setProductCategory(productDto.getProductCategory());
		p.setProductDescription(productDto.getProductDescription());
		p.setProductName(productDto.getProductName());
		p.setProductPrice(productDto.getProductPrice());
		p.setProductUrl(productDto.getProductUrl());
		 productRepository.save(p);
		
		return "updated";
	}
	
	
	
	public List<Product> getProductList(){
		//we can add check to check list is empty 
		return 	productRepository.findAll();
	
		
	}

	public ProductDto getProductById(int id) {

	    Product p = productRepository.findById(id)
	            .orElseThrow(() -> new ProductNotFoundException("Product not found"));

	    ProductDto dto = new ProductDto();

	    dto.setProductCategory(p.getProductCategory());
	    dto.setProductDescription(p.getProductDescription());
	    dto.setProductName(p.getProductName());
	    dto.setProductPrice(p.getProductPrice());
	    dto.setProductUrl(p.getProductUrl());

	    return dto;
	}


}
