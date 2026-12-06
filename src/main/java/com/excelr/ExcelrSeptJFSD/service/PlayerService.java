package com.excelr.ExcelrSeptJFSD.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.excelr.ExcelrSeptJFSD.entity.Player;
import com.excelr.ExcelrSeptJFSD.repository.PlayerRepository;

@Service
public class PlayerService {
	@Autowired
	PlayerRepository playerRepository;
	
	public void savePlayer() {
		Player p1=new Player(18,"neha",1800,900);
		playerRepository.save(p1);
	}
}
