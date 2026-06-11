package com.projetojpa.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.projetojpa.entities.Conquista;
import com.projetojpa.repositories.ConquistaRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ConquistaService {

	private final ConquistaRepository repository;
	
	public Conquista cadastrar(Conquista conquista) {
		return repository.save(conquista);
	}
	
	public List<Conquista> listar() {
		return repository.findAll();
	}
	
	public Conquista buscarPorId(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Conquista não encontrada"));
	}
	
	public Conquista atualizar(Long id, Conquista conquista) {
		
		Conquista conquistaExistente = buscarPorId(id);
		
		conquistaExistente.setTitulo(conquista.getTitulo());
		conquistaExistente.setDescricao(conquista.getDescricao());
		conquistaExistente.setDataConquista(conquista.getDataConquista());
		conquistaExistente.setCategoria(conquista.getCategoria());
		conquistaExistente.setPontuacao(conquista.getPontuacao());
		conquistaExistente.setNivel(conquista.getNivel());
		
		return repository.save(conquistaExistente);
	}
	
	public void deletar(Long id) {
		Conquista conquista = buscarPorId(id);
		
		repository.delete(conquista);
	}
}