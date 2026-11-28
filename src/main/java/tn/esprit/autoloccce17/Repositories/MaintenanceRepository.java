package tn.esprit.autoloccce17.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloccce17.Entities.Maintenance;

import java.time.LocalDate;
import java.util.List;
@Repository
public interface MaintenanceRepository extends JpaRepository<Maintenance,Long> {

    // Scénario 16 : Between
    List<Maintenance> findByDateFinBetween(LocalDate debut, LocalDate fin);
}
