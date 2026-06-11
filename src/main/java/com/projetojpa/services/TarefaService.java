package com.projetojpa.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.projetojpa.entities.Tarefa;
import com.projetojpa.repositories.TarefaRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TarefaService {

	private final TarefaRepository repository;
	
	public Tarefa cadastrar (Tarefa tarefa) {
		return repository.save(tarefa);
	}
	
	public List<Tarefa> listar() {
		return repository.findAll();
	}
	
	public Tarefa buscarPorId(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));
	}
	
	public Tarefa atualizar(Long id, Tarefa tarefa) {
		
		Tarefa tarefaExistente = buscarPorId(id);
		
		tarefaExistente.setTitulo(tarefa.getTitulo());
		tarefaExistente.setDescricao(tarefa.getDescricao());
		tarefaExistente.setMateria(tarefa.getMateria());
		tarefaExistente.setDataEntrega(tarefa.getDataEntrega());
		tarefaExistente.setPrioridade(tarefa.getPrioridade());
		tarefaExistente.setStatus(tarefa.getStatus());
		
		return repository.save(tarefaExistente);
	}
	
	public void deletar(Long id) {
		Tarefa tarefa = buscarPorId(id);
		
		repository.delete(tarefa);
	}
}