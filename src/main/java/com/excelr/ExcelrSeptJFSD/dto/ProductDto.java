package com.excelr.ExcelrSeptJFSD.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ProductDto {

    @NotBlank(message = "Product name is required")
    private String productName;

    @NotBlank(message = "Product description is required")
    @Size(max = 30, message = "Description cannot exceed 30 characters")
    private String productDescription;

    @NotBlank(message = "Product URL is required")
    private String productUrl;

    @NotBlank(message = "Product category is required")
    private String productCategory;

    @DecimalMin(value = "0.01", message = "Price must be greater than zero")
    private double productPrice;
}