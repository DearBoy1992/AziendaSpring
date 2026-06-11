package repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import model.Ruolo;

public interface RuloRepository {

	@Repository
	public interface RuoloRepository extends JpaRepository<Ruolo,Long> {
}
}