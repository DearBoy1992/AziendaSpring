package com.skillfactory.azienda.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.skillfactory.azienda.model.Ruolo;
import com.skillfactory.azienda.repository.RuoloRepository;

@RestController
@RequestMapping("/ruolo")
public class RuoloController {
	
	@Autowired
	RuoloRepository rr ;
	
	@GetMapping ("/leggi_ruoli")
	public List<Ruolo> getRuoli() {
		return rr.findAll();
	}
	
	@GetMapping("/leggi_ruolo/{id}")
	public Optional<Ruolo> getRuolo(@PathVariable Long id) {
		return rr.findById(id);

	}
	
	@PostMapping("/inserisci_ruolo")
	public String inserisciRuolo(@RequestBody Ruolo ruolo) {
		rr.save(ruolo);
		return "inserito con successo";

	}
	
	@DeleteMapping("/rimuovi_ruolo/{id}")
	public String rimuoviRuolo(@RequestParam Long id) {
		rr.deleteById(id);
		return "ruolo rimosso con successo";
	} 
}


