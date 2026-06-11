package com.projetojpa.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetojpa.entities.Usuario;

public interface UsuarioRepository extends JpaRepository <Usuario, Long>{
	Usuario findByEmail(String email);

}