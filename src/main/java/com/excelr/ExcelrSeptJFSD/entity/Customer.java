package com.excelr.ExcelrSeptJFSD.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="Customers")
public class Customer {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int customerNo;
	private String customerName;
	private String customerCity;
	private String customerEmail;
	private String customerCompanyName;
	private int customerMobile;
	

}
