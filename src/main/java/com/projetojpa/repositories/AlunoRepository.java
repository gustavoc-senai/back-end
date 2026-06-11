package com.projetojpa.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetojpa.entities.Aluno;

public interface AlunoRepository extends JpaRepository <Aluno, Long>{

}