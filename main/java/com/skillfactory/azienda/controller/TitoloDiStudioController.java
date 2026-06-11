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

import com.skillfactory.azienda.model.TitoloDiStudio;
import com.skillfactory.azienda.repository.TitoloDiStudioRepository;
@RestController
@RequestMapping("/titolo_studio")
public class TitoloDiStudioController {

	@Autowired
	TitoloDiStudioRepository tsr;
	
	@GetMapping("/leggititolodistudio")
	public List<TitoloDiStudio>  getTitoliStudio() {
		return tsr.findAll();
	}

	@GetMapping("/leggititolodistudio/{id}")
	public Optional<TitoloDiStudio> getTitoloStudio(@PathVariable Long id) {
		return tsr.findById(id);
	}

	@PostMapping("/inseriscititolodistudio")
	public String inserisciTitoloStudio(@RequestBody TitoloDiStudio titolodistudio) {
		tsr.save(titolodistudio);
		return "Titolo di studio inserito con successo";
	}

	@DeleteMapping("/rimuovititolodistudio/{id}")
	public String rimuoviTitoloStudio(@RequestParam Long id) {
		tsr.deleteById(id);
		return "Titolo di studio rimosso con successo";
	}
}