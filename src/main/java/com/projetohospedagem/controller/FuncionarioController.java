package com.projetohospedagem.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetohospedagem.entity.Funcionario;
import com.projetohospedagem.service.FuncionarioService;

@RestController
@RequestMapping("/funcionario")
public class FuncionarioController {
	private final FuncionarioService funcionarioService;

	public FuncionarioController(FuncionarioService funcionarioService) {
		this.funcionarioService = funcionarioService;
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Funcionario>> buscarTodosFuncionarios() {
		List<Funcionario> funcionario = funcionarioService.buscarTodosFuncionarios();
		return ResponseEntity.ok(funcionario);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Funcionario> buscarFuncionario(@PathVariable Long id) {
		Funcionario funcionario = funcionarioService.buscarFuncionarioId(id);
		if (funcionario != null) {
			return ResponseEntity.ok(funcionario);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PostMapping("/")
	public ResponseEntity<Funcionario> salvarFuncionario(@RequestBody Funcionario funcionario) {
		Funcionario saveFunc = funcionarioService.salvarFuncionario(funcionario);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveFunc);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Funcionario> atualizarFuncionario(@PathVariable Long id, @RequestBody Funcionario funcionario) {
		Funcionario updFunc = funcionarioService.atualizarFuncionario(id, funcionario);
		if (updFunc != null) {
			return ResponseEntity.ok(updFunc);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Funcionario> deletarFuncionario(@PathVariable Long id) {
		boolean delFunc = funcionarioService.deletarFuncionario(id);
		if (delFunc) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
