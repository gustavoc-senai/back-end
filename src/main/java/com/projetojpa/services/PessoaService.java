package com.projetojpa.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.projetojpa.entities.Pessoa;
import com.projetojpa.repositories.PessoaRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PessoaService {

	private final PessoaRepository repository;
	
	public Pessoa cadastrar(Pessoa pessoa) {
		return repository.save(pessoa);
	}
	
	public List<Pessoa> listar() {
		return repository.findAll();
	}
	
	public Pessoa buscarPorId(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Pessoa não encontrada"));
	}
	
	public Pessoa atualizar(Long id, Pessoa pessoa ) {
		
		Pessoa pessoaExistente = buscarPorId(id);
		
		pessoaExistente.setNome(pessoa.getNome());
		pessoaExistente.setCpf(pessoa.getCpf());
		pessoaExistente.setIdade(pessoa.getIdade());
		pessoaExistente.setEmail(pessoa.getEmail());
		pessoaExistente.setSenha(pessoa.getSenha());
		pessoaExistente.setTelefone(pessoa.getTelefone());
		pessoaExistente.setTurma(pessoa.getTurma());
		pessoaExistente.setStatus(pessoa.getStatus());
		
		return repository.save(pessoaExistente);
	}
	
	public void deletar(Long id) {
		Pessoa pessoa = buscarPorId(id);
		
		repository.delete(pessoa);
	}
}