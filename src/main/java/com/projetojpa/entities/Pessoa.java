package com.projetojpa.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Data
@Entity
public class Pessoa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String cpf;
    
    private Integer idade;
    
    @Column(unique = true)
    private String email;
    
    private String senha;
    
    private String telefone;
    
    private String turma;
    
    private String status;

    @OneToOne(fetch = FetchType.LAZY)
    private Usuario usuario;

    @OneToOne(fetch = FetchType.LAZY)
    private Aluno aluno;
}