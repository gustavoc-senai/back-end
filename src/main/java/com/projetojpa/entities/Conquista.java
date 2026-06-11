package com.projetojpa.entities;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Conquista {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) 
	private Long id;
	
	private String titulo;
	
	private String descricao;
	
	private LocalDate dataConquista;
	
	private String categoria;
	
	private Integer pontuacao;
	
	private String nivel;
}