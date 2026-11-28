package tn.esprit.autoloccce17.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.autoloccce17.Entities.Enumeration.CategorieVehicule;
import tn.esprit.autoloccce17.Entities.Enumeration.StatutVehicule;
import tn.esprit.autoloccce17.Entities.Vehicule;

import java.math.BigDecimal;
import java.util.List;
@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule,Long> {

    // Scénario 1 : By + IgnoreCase
    List<Vehicule> findByMarqueIgnoreCase(String marque);

    // Scénario 2 : By
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    // Scénario 3 : By
    List<Vehicule> findByStatut(StatutVehicule statut);

    // Scénario 5 : Containing + IgnoreCase
    List<Vehicule> findByMarqueContainingIgnoreCase(String fragment);

    // Scénario 6 : StartingWith + IgnoreCase
    List<Vehicule> findByModeleStartingWithIgnoreCase(String prefix);

    // Scénario 8 : GreaterThan
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal seuil);

    // Scénario 9 : LessThan
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal seuil);

    // Scénario 10 : GreaterThanEqual
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal seuil);

    // Scénario 11 : And + IgnoreCase
    List<Vehicule> findByMarqueIgnoreCaseAndStatut(String marque, StatutVehicule statut);

    // Scénario 12 : Or (alternative possible : In avec findByCategorieIn)
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule categorie1, CategorieVehicule categorie2);

    // Scénario 13 : And + LessThan + IgnoreCase
    List<Vehicule> findByMarqueIgnoreCaseAndTarifJournalierLessThan(String marque, BigDecimal seuil);

    // Scénario 17 : OrderBy + Asc
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    // Scénario 18 : OrderBy + Desc
    List<Vehicule> findAllByOrderByTarifJournalierDesc();

    // Exigence 1 : véhicules appartenant à une agence donnée (JPQL, paramètre nommé)
    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);

}
