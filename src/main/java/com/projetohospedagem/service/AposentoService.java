package com.projetohospedagem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetohospedagem.entity.Aposento;
import com.projetohospedagem.repository.AposentoRepository;

@Service
public class AposentoService {
	private final AposentoRepository aposentoRepository;

	public AposentoService(AposentoRepository aposentoRepository) {
		this.aposentoRepository = aposentoRepository;
	}
	
	public List<Aposento> buscarTodosAposentos() {
		return aposentoRepository.findAll();
	}
	
	public Aposento buscarAposento(Long id) {
		Optional<Aposento> aposento = aposentoRepository.findById(id);
		return aposento.orElse(null);
	}
	
	public Aposento salvarAposento(Aposento saveAposento) {
		return aposentoRepository.save(saveAposento);
	}
	
	public Aposento atualizarAposento(Long id, Aposento updAposento) {
		Optional<Aposento> existAposento = aposentoRepository.findById(id);
		if (existAposento.isPresent()) {
			updAposento.setId(id);
			return aposentoRepository.save(updAposento);
		}
		return null;
	}
	
	public boolean deletarAposento(Long id) {
		Optional<Aposento> existAposento = aposentoRepository.findById(id);
		if (existAposento.isPresent()) {
			aposentoRepository.deleteById(id);
			return true;
		}
		return false;
	}
}
