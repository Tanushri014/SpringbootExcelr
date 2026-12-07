package com.excelr.ExcelrSeptJFSD.exception;
//whenever our api gives us a error we get very lengthy information and we dont want that we want to get only useful information out from it .
//so we create our custom class which extracts only the essential part from the erro mes and give us short required information

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiErrorResponce {
	
	private LocalDateTime timestamp;
    private int status;
    private String error;
    private String message;
    private String path;

}
