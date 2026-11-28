package tn.esprit.autoloccce17.Services;

import tn.esprit.autoloccce17.DTO.VehiculeDTO;
import tn.esprit.autoloccce17.Entities.Enumeration.CategorieVehicule;
import tn.esprit.autoloccce17.Entities.Enumeration.StatutVehicule;
import tn.esprit.autoloccce17.Entities.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {

    VehiculeDTO addVehicule(Vehicule vehicule);
    void deleteVehicule(Vehicule vehicule);
    VehiculeDTO updateVehicule(Vehicule vehicule);
    List<VehiculeDTO> findAllVehicules();

    List<VehiculeDTO> findByMarqueIgnoreCase(String marque);
    List<VehiculeDTO> findByCategorie(CategorieVehicule categorie);
    List<VehiculeDTO> findByStatut(StatutVehicule statut);
    List<VehiculeDTO> findByMarqueContainingIgnoreCase(String fragment);
    List<VehiculeDTO> findByModeleStartingWithIgnoreCase(String prefix);
    List<VehiculeDTO> findByTarifJournalierGreaterThan(BigDecimal seuil);
    List<VehiculeDTO> findByTarifJournalierLessThan(BigDecimal seuil);
    List<VehiculeDTO> findByTarifJournalierGreaterThanEqual(BigDecimal seuil);
    List<VehiculeDTO> findByMarqueIgnoreCaseAndStatut(String marque, StatutVehicule statut);
    List<VehiculeDTO> findByCategorieOrCategorie(CategorieVehicule categorie1, CategorieVehicule categorie2);
    List<VehiculeDTO> findByMarqueIgnoreCaseAndTarifJournalierLessThan(String marque, BigDecimal seuil);
    List<VehiculeDTO> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);
    List<VehiculeDTO> findAllByOrderByTarifJournalierDesc();

    List<VehiculeDTO> getVehiculesByAgence(Long idAgence);
}
