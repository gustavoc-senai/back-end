package com.projetojpa.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.projetojpa.entities.Evento;
import com.projetojpa.repositories.EventoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EventoService {

	private final EventoRepository repository;
	
	public Evento cadastrar(Evento Evento) {
		return repository.save(Evento);
	}
	
	public List<Evento> listar() {
		return repository.findAll();
	}
	
	public Evento buscarPorId(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Evento não encontrado"));
	}
	
	public Evento atualizar(Long id, Evento Evento) {
		
		Evento EventoExistente = buscarPorId(id);
		
		EventoExistente.setNomeEvento(Evento.getNomeEvento());
		EventoExistente.setDescricao(Evento.getDescricao());
		EventoExistente.setLocal(Evento.getLocal());
		EventoExistente.setData(Evento.getData());
		EventoExistente.setHorario(Evento.getHorario());
		EventoExistente.setTipo(Evento.getTipo());
		
		return repository.save(EventoExistente);
	}
	
	public void deletar(Long id) {
		Evento Evento = buscarPorId(id);
		
		repository.delete(Evento);
	}
}