package com.projetojpa.services;

import org.springframework.stereotype.Service;

import com.projetojpa.entities.Usuario;
import com.projetojpa.repositories.UsuarioRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioService {

	private final UsuarioRepository repository;
	
	private Usuario usuarioLogado;
	
	public String cadastrar(Usuario usuario) {
		
		Usuario usuarioExistente =
				repository.findByEmail(usuario.getEmail());
		if(usuarioExistente != null) {
			return "Email já cadastrado";
		}
		repository.save(usuario);
		
		return "Usuário cadastrado";
	}
	
	public String login(Usuario usuario) {
		
		Usuario usuarioBanco =
				repository.findByEmail(usuario.getEmail());
		
		if(usuarioBanco == null) {
			return "Usuár não encontrado";
		}
		
		if(!usuarioBanco.getSenha()
				.equals(usuario.getSenha())) {
			
			return "Senha incorreta";
		}
		
		usuarioLogado = usuarioBanco;
		
		return "Login realizado";
	}
	
	public Usuario logado() {
		return usuarioLogado;
	}
}