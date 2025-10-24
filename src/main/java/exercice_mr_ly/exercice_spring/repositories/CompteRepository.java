package exercice_mr_ly.exercice_spring.repositories;

import exercice_mr_ly.exercice_spring.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository  extends JpaRepository<Compte,Long> {
}
