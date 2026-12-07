package com.excelr.ExcelrSeptJFSD.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotEmpty;

//for validation add validation dependency
@Entity
@Data//----getter setter tostring---requiredargsconstructor 
@AllArgsConstructor
@NoArgsConstructor
public class Product {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int productId;
	@NotEmpty
	private String productName;
	@Size(max=30,message="Description cannot exceed 30 characters")
	@NotEmpty
	private String productDescription;
	@NotEmpty
	private String productCategory;
	@NotEmpty
	private String productUrl;
	@DecimalMin(value = "0")
	private double productPrice;
	
}
