package com.projetojpa.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetojpa.entities.Pessoa;

public interface PessoaRepository extends JpaRepository <Pessoa, Long>{

}