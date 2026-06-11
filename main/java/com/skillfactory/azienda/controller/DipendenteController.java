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

import com.skillfactory.azienda.model.Dipendente;
import com.skillfactory.azienda.model.Ruolo;
import com.skillfactory.azienda.repository.DipendenteRepository;
import com.skillfactory.azienda.repository.RuoloRepository;

@RestController
@RequestMapping("/dipendente")
public class DipendenteController {


	@Autowired
	DipendenteRepository dr ;
	@Autowired
	RuoloRepository rr;

	@GetMapping ("/leggi_dipendente")
	public List<Dipendente> getDipendente() {
		return dr.findAll();
	}

	@GetMapping("/leggi_dipendente/{id}")
	public Optional<Dipendente> getDipendente(@PathVariable Long id) {
		return dr.findById(id);

	}

	@PostMapping("/inserisci_dipendente")
	public String inserisciDipendente(@RequestBody Dipendente dipendente) {
		Ruolo ruolo;
		try {
			ruolo=rr.findById(dipendente.getRuolo().getId()).orElseThrow(()->new Exception("ruolo non trovato"));
			dipendente.setRuolo(ruolo);
			dr.save(dipendente);
		}catch (Exception e) {
			return"errore durante inserimento dipendente";
		}
		return "Dipendente inserito con successo";

	}

	@DeleteMapping("/rimuovi_dipendente/{id}")
	public String rimuoviRuolo(@RequestParam Long id) {
		dr.deleteById(id);
		return "Dipendente ruolo rimosso con successo";
	}
	@PostMapping ("/modificadipendente/{id}")
	public String modificadipendente (@RequestBody Dipendente dipendente,@PathVariable Long id) {
		Ruolo ruolo;
		try {
			Dipendente dipendentedb = dr.findById(id).orElseThrow(()->new Exception("dipendente non trovato"));
			if (dipendente.getNome()!= null && !dipendente.getNome().equals(dipendentedb.getNome())) {
				dipendentedb.setNome(dipendente.getNome());
			}
			if (dipendente.getCognome()!= null && !dipendente.getCognome().equals(dipendentedb.getCognome())) {
				dipendentedb.setCognome(dipendente.getCognome());
			}
			if (dipendente.getLuogoNascita()!= null && !dipendente.getLuogoNascita().equals(dipendentedb.getLuogoNascita())) {
				dipendentedb.setLuogoNascita(dipendente.getLuogoNascita());
			}
			if (dipendente.getDataNascita()!= null && !dipendente.getDataNascita().equals(dipendentedb.getDataNascita())) {
				dipendentedb.setDataNascita(dipendente.getDataNascita());
			}
			if (dipendente.getSesso()!= null && !dipendente.getSesso().equals(dipendentedb.getSesso())) {
				dipendentedb.setSesso(dipendente.getSesso());
			}
			if (dipendente.getCodiceFiscale()!= null && !dipendente.getCodiceFiscale().equals(dipendentedb.getCodiceFiscale())) {
				dipendentedb.setCodiceFiscale(dipendente.getCodiceFiscale());
			}
			if (dipendente.getStipendio()!= null && !dipendente.getStipendio().equals(dipendentedb.getStipendio())) {
				dipendentedb.setStipendio(dipendente.getStipendio());
			}

			ruolo=rr.findById(dipendente.getRuolo().getId()).orElseThrow(()->new Exception("dipendente non trovato"));
			dipendentedb.setRuolo(ruolo);
			dr.save(dipendentedb);
			return "dipendente Modificato avvenuta con successo";
		}
		catch (Exception e) {
			return "Errore durante la modifica";
		}
	} 
}


