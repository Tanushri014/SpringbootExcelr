package com.excelr.ExcelrSeptJFSD.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.excelr.ExcelrSeptJFSD.entity.Customer;
import com.excelr.ExcelrSeptJFSD.entity.Player;
@Repository
public interface CustomerRepository extends JpaRepository<Customer,Integer> {

}
