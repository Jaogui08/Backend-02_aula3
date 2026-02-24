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

import com.projetohospedagem.entity.Hospede;
import com.projetohospedagem.service.HospedeService;

@RestController
@RequestMapping("/hospede")
public class HospedeController {
	private final HospedeService hospedeService;

	public HospedeController(HospedeService hospedeService) {
		this.hospedeService = hospedeService;
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Hospede>> buscarTodosHospedes() {
		List<Hospede> hospede = hospedeService.buscarTodosHospedes();
		return ResponseEntity.ok(hospede);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Hospede> buscarHospede(@PathVariable Long id) {
		Hospede hospede = hospedeService.buscarHospede(id);
		if (hospede != null) {
			return ResponseEntity.ok(hospede);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PostMapping("/")
	public ResponseEntity<Hospede> salvarHospede(@RequestBody Hospede hospede) {
		Hospede saveHosp = hospedeService.salvarHospede(hospede);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveHosp);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Hospede> atualizarHospede(@PathVariable Long id, @RequestBody Hospede hospede) {
		Hospede updHosp = hospedeService.atualizarHospede(id, hospede);
		if (updHosp != null) {
			return ResponseEntity.ok(updHosp);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Hospede> deletarHospede(@PathVariable Long id) {
		boolean delHosp = hospedeService.deletarHospede(id);
		if (delHosp) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
