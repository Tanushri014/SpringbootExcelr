package com.excelr.ExcelrSeptJFSD.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.excelr.ExcelrSeptJFSD.entity.Player;
import com.excelr.ExcelrSeptJFSD.repository.PlayerRepository;

@Service
public class PlayerService {
	@Autowired
	PlayerRepository playerRepository;
	
	public void savePlayer() throws Exception {
		
		Player p1=new Player(10,"neha",1800,900);
		if(playerRepository.existsById(p1.getJerseyNumber())) {
			throw new RuntimeException("Player by this id already exists");
		}
		playerRepository.save(p1);
	}
}
