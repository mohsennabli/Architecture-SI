package tn.esprit.autoloccce17.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloccce17.Entities.Agence;

import java.util.List;
@Repository
public interface AgenceRepository extends JpaRepository <Agence, Long> {

    // Scénario 4 : By + IgnoreCase
    List<Agence> findByVilleIgnoreCase(String ville);

    // Scénario 7 : EndingWith + IgnoreCase
    List<Agence> findByNomEndingWithIgnoreCase(String suffix);
}
