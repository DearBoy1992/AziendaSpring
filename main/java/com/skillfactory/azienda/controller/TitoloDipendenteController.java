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
import com.skillfactory.azienda.model.TitoloDipendente;
import com.skillfactory.azienda.repository.DipendenteRepository;
import com.skillfactory.azienda.repository.TitoloDiStudioRepository;
import com.skillfactory.azienda.repository.TitoloDipendenteRepository;

@RestController
@RequestMapping("/titolo_dipendente")
public class TitoloDipendenteController {

	@Autowired
	TitoloDipendenteRepository tdr;
	@Autowired
	DipendenteRepository dr;
	@Autowired
	TitoloDiStudioRepository tsr;



	@GetMapping ("/leggi_titoli_dipendente")
	public List<TitoloDipendente> getTitoloDipendente() {
		return tdr.findAll();
	}

	@GetMapping("/leggi_Titolo_Dipendente/{id}")
	public Optional<TitoloDipendente> getRuolo(@PathVariable Long id) {
		return tdr.findById(id);

	}

	@PostMapping("/inserisci_titolo_dipendente")
	public String inserisciTitoloDipendente(@RequestBody TitoloDipendente titoloDipendente) {
		try {
			TitoloDipendente titolo = new TitoloDipendente();
			titolo.setDescrizione(titolo.getDescrizione());
			titolo.setVoto(titolo.getVoto());
			titolo.setDipendente(dr.findById(titoloDipendente.getDipendente().getId()).orElseThrow(()-> new Exception("Dipendente non trovato")));
			titolo.setIdTitoloDiStudio(tsr.findById(titoloDipendente.getIdTitoloDiStudio().getId()).orElseThrow(()-> new Exception("Dipendente non trovato")));
			tdr.save(titolo);
		}
		catch(Exception e) {
			return "titolo dipendente inserito con successo";

		}
		return "titolo di pendente inserito con successo";

	}

	@DeleteMapping("/rimuovi_titolo_dipendente/{id}")
	public String rimuoviTitoloDipendente(@RequestParam Long id) {
		tdr.deleteById(id);
		return "titolo dipendente rimosso con successo";
	} 
}




