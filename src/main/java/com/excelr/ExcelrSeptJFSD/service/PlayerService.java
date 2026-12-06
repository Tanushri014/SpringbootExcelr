package com.excelr.ExcelrSeptJFSD.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.excelr.ExcelrSeptJFSD.entity.Player;
import com.excelr.ExcelrSeptJFSD.exception.PlayerNotFoundException;
import com.excelr.ExcelrSeptJFSD.repository.PlayerRepository;

@Service
public class PlayerService {
	@Autowired
	PlayerRepository playerRepository;
	
	public void savePlayer() throws PlayerNotFoundException {
		
		Player p1=new Player();
		p1.setMatchesPlayed(300);
		p1.setPlayername("Aaru");
		p1.setRunScored(80);
		if(playerRepository.existsById(p1.getJerseyNumber())) {
			throw new PlayerNotFoundException("Player by this id already exists");
		}
		playerRepository.save(p1);
	}
}
