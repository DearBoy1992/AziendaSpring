package com.skillfactory.azienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.skillfactory.azienda.model.TitoloDipendente;

@Repository
public interface TitoloDipendenteRepository extends JpaRepository<TitoloDipendente,Long> {
	
}