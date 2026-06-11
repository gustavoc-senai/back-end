package com.projetojpa.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Hobbie {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) 
	private Long id;
	
	private String nomeHobbie;
	
	private String categoria;
	
	private String plataforma;
	
	private String tempoSemanal;
	
	private String nivelHabilidade;
	
	private String status;
}