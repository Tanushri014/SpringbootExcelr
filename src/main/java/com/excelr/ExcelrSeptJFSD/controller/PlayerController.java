package com.excelr.ExcelrSeptJFSD.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.excelr.ExcelrSeptJFSD.entity.Player;
import com.excelr.ExcelrSeptJFSD.service.PlayerService;
@RestController
public class PlayerController {
	@Autowired
	PlayerService playerService;
	
	@RequestMapping("/saveplayer")
	public String savePlayer() {
		playerService.savePlayer();
		return "created";
	}

}
