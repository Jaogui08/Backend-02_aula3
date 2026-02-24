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

import com.projetohospedagem.entity.Aposento;
import com.projetohospedagem.service.AposentoService;

@RestController
@RequestMapping("/aposento")
public class AposentoController {
	private final AposentoService aposentoService;

	public AposentoController(AposentoService aposentoService) {
		this.aposentoService = aposentoService;
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Aposento>> buscarTodosAposentos() {
		List<Aposento> aposento = aposentoService.buscarTodosAposentos();
		return ResponseEntity.ok(aposento);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Aposento> buscarAposento(@PathVariable Long id) {
		Aposento aposento = aposentoService.buscarAposento(id);
		if (aposento != null) {
			return ResponseEntity.ok(aposento);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PostMapping("/")
	public ResponseEntity<Aposento> salvarAposento(@RequestBody Aposento aposento) {
		Aposento saveAposento = aposentoService.salvarAposento(aposento);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveAposento);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Aposento> atualizarAposento(@PathVariable Long id, @RequestBody Aposento aposento) {
		Aposento updAposento = aposentoService.atualizarAposento(id, aposento);
		if (updAposento != null) {
			return ResponseEntity.ok(updAposento);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Aposento> deletarAposento(@PathVariable Long id) {
		boolean delAposento = aposentoService.deletarAposento(id);
		if (delAposento) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
