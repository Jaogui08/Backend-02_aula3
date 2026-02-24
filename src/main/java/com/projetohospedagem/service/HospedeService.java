package com.projetohospedagem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetohospedagem.entity.Hospede;
import com.projetohospedagem.repository.HospedeRepository;

@Service
public class HospedeService {
	private final HospedeRepository hospedeRepository;

	public HospedeService(HospedeRepository hospedeRepository) {
		this.hospedeRepository = hospedeRepository;
	}
	
	public List<Hospede> buscarTodosHospedes() {
		return hospedeRepository.findAll();
	}
	
	public Hospede buscarHospede(Long id) {
		Optional<Hospede> hospede = hospedeRepository.findById(id);
		return hospede.orElse(null);
	}
	
	public Hospede salvarHospede(Hospede saveHospede) {
		return hospedeRepository.save(saveHospede);
	}
	
	public Hospede atualizarHospede(Long id, Hospede updHosp) {
		Optional<Hospede> existHosp = hospedeRepository.findById(id);
		if (existHosp.isPresent()) {
			updHosp.setId(id);
			return hospedeRepository.save(updHosp);
		}
		return null;
	}
	
	public boolean deletarHospede(Long id) {
		Optional<Hospede> existHosp = hospedeRepository.findById(id);
		if (existHosp.isPresent()) {
			hospedeRepository.deleteById(id);
			return true;
		}
		return false;
	}
}
