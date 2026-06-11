package com.skillfactory.azienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.skillfactory.azienda.model.Dipendente;

@Repository
public interface DipendenteRepository extends JpaRepository<Dipendente,Long> {

	
}
