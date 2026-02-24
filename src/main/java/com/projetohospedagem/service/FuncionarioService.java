package com.projetohospedagem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetohospedagem.entity.Funcionario;
import com.projetohospedagem.repository.FuncionarioRepository;

@Service
public class FuncionarioService {
	private final FuncionarioRepository funcionarioRepository;

	public FuncionarioService(FuncionarioRepository funcionarioRepository) {
		this.funcionarioRepository = funcionarioRepository;
	}
	
	public List<Funcionario> buscarTodosFuncionarios() {
		return funcionarioRepository.findAll();
	}
	
	public Funcionario buscarFuncionarioId(Long id) {
		Optional<Funcionario> func = funcionarioRepository.findById(id);
		return func.orElse(null);
	}
	
	public Funcionario salvarFuncionario(Funcionario saveFunc) {
		return funcionarioRepository.save(saveFunc);
	}
	
	public Funcionario atualizarFuncionario(Long id, Funcionario updFunc) {
		Optional<Funcionario> existFunc = funcionarioRepository.findById(id);
		if (existFunc.isPresent()) {
			updFunc.setId(id);
			return funcionarioRepository.save(updFunc);
		}
		return null;
	}
	
	public boolean deletarFuncionario(Long id) {
		Optional<Funcionario> existFunc = funcionarioRepository.findById(id);
		if (existFunc.isPresent()) {
			funcionarioRepository.deleteById(id);
			return true;
		}
		return false;
	}
}
