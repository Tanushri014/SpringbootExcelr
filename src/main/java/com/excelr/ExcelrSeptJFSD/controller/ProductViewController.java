package com.excelr.ExcelrSeptJFSD.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.excelr.ExcelrSeptJFSD.dto.ProductDto;
import com.excelr.ExcelrSeptJFSD.entity.Product;
import com.excelr.ExcelrSeptJFSD.service.ProductService;

import jakarta.validation.Valid;
@Controller//We use @Controller because we want to return HTML pages, not JSON responses.

public class ProductViewController {
	
	 @Autowired
	    ProductService productService;
		//Get mapping 
		@GetMapping("/products")
		//Model is used to transfer data from the controller to the Thymeleaf HTML page.
		public String showProducts(Model model) {
			model.addAttribute("products",productService.getProductList());
		
		return "products";//return the products.html
//		Spring Boot searches for:
//
//			src/main/resources/templates/Products.html
		
		}
		 @GetMapping("/addProductView")
		    public String showAddProductForm(Model model) {

		        model.addAttribute("product", new ProductDto());

		        return "addProduct";
		    }
		 
		 @GetMapping("/updateProductView/{id}")
		    public String showUpdateForm(@PathVariable int id,Model model ) {

		        //we need to fetch previously existing record 
			 ProductDto p=productService.getProductById(id);
			 model.addAttribute("product", p);
			 model.addAttribute("id", id);
		        return "updateProduct";
		    }
		 
		@PostMapping("/saveProduct")
		public String saveProduct(@Valid @ModelAttribute("product") ProductDto productDto) {

		productService.addProductDb(productDto);

		return "redirect:/products";

		}
		
		@PostMapping("/updateProduct/{id}")
		public String updateProduct(@PathVariable int id,@ModelAttribute ProductDto productDto) {

		productService.updateProduct(id,productDto);

		return "redirect:/products";

		}
		
		
		@PostMapping("/deleteProductView/{id}")
		public String deleteProduct(@PathVariable int id) {

		    productService.deleteProduct(id);

		    return "redirect:/products";
		}
}
