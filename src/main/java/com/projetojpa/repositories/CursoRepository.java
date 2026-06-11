package com.projetojpa.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetojpa.entities.Curso;

public interface CursoRepository extends JpaRepository <Curso, Long>{

}