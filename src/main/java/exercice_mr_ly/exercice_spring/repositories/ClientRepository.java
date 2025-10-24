package exercice_mr_ly.exercice_spring.repositories;

import exercice_mr_ly.exercice_spring.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository  extends JpaRepository<Client,Long> {
}
