package com.skillfactory.azienda.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.skillfactory.azienda.model.TitoloDiStudio;
@Repository
public interface TitoloDiStudioRepository extends JpaRepository<TitoloDiStudio,Long> {

}
