package com.excelr.ExcelrSeptJFSD.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RestController;

import com.excelr.ExcelrSeptJFSD.exception.PlayerNotFoundException;
import com.excelr.ExcelrSeptJFSD.service.PlayerService;
@RestController
public class PlayerController {
	@Autowired
	PlayerService playerService;
	
	@PostMapping("/saveplayer")
	public String savePlayer() {
		try {
			playerService.savePlayer();
			return "created";
			
		}
		catch(PlayerNotFoundException e) {
			e.printStackTrace();
		}
		return "";
		
	}

}
