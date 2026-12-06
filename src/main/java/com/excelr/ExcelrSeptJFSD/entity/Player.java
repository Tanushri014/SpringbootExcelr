package com.excelr.ExcelrSeptJFSD.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity
@Table(name="student")
public class Player {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	//to generate primary key 
	@Column(name="Number")
	private int jerseyNumber;
	private String playername;
	private int matchesPlayed;
	private long runScored;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
//	public Player(int jerseyNumber, String playername, int matchesPlayed, int runScored) {
//		super();
//		this.jerseyNumber = jerseyNumber;
//		this.playername = playername;
//		this.matchesPlayed = matchesPlayed;
//		this.runScored = runScored;
//	}
	//	@AllArgsConstructor
//	public Player() {
//		
//	}@NoArgsConstructor
//	public int getJerseyNumber() {
//		return jerseyNumber;
//	}
	//@Getter @Setter
//	public void setJerseyNumber(int jerseyNumber) {
//		this.jerseyNumber = jerseyNumber;
//	}
//	public String getPlayername() {
//		return playername;
//	}
//	public void setPlayername(String playername) {
//		this.playername = playername;
//	}
//	public int getMatchesPlayed() {
//		return matchesPlayed;
//	}
//	public void setMatchesPlayed(int matchesPlayed) {
//		this.matchesPlayed = matchesPlayed;
//	}
//	public int getRunScored() {
//		return runScored;
//	}
//	public void setRunScored(int runScored) {
//		this.runScored = runScored;
//	}
//	@ToString
}
