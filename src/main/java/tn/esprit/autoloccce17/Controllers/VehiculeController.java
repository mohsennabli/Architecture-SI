package tn.esprit.autoloccce17.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloccce17.DTO.VehiculeDTO;
import tn.esprit.autoloccce17.Entities.Enumeration.CategorieVehicule;
import tn.esprit.autoloccce17.Entities.Enumeration.StatutVehicule;
import tn.esprit.autoloccce17.Entities.Vehicule;
import tn.esprit.autoloccce17.Services.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/Vehicules")
public class VehiculeController {

    private IVehiculeService vehiculeService;

    @PostMapping("/addVehicule")
    public VehiculeDTO addVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.addVehicule(vehicule);
    }

    @PutMapping("/updateVehicule")
    public VehiculeDTO updateVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.updateVehicule(vehicule);
    }

    @DeleteMapping("/deleteVehicule")
    public void deleteVehicule(@RequestBody Vehicule vehicule) {
        vehiculeService.deleteVehicule(vehicule);
    }

    @GetMapping("/allVehicules")
    public List<VehiculeDTO> findAllVehicules() {
        return vehiculeService.findAllVehicules();
    }

    // Scénario 1 : By + IgnoreCase
    @GetMapping("/search/byMarque")
    public List<VehiculeDTO> findByMarqueIgnoreCase(@RequestParam String marque) {
        return vehiculeService.findByMarqueIgnoreCase(marque);
    }

    // Scénario 2 : By
    @GetMapping("/search/byCategorie")
    public List<VehiculeDTO> findByCategorie(@RequestParam CategorieVehicule categorie) {
        return vehiculeService.findByCategorie(categorie);
    }

    // Scénario 3 : statut fixé à DISPONIBLE
    @GetMapping("/search/disponibles")
    public List<VehiculeDTO> findByStatut() {
        return vehiculeService.findByStatut(StatutVehicule.DISPONIBLE);
    }

    // Scénario 5 : Containing + IgnoreCase
    @GetMapping("/search/byMarqueContains")
    public List<VehiculeDTO> findByMarqueContainingIgnoreCase(@RequestParam String fragment) {
        return vehiculeService.findByMarqueContainingIgnoreCase(fragment);
    }

    // Scénario 6 : StartingWith + IgnoreCase
    @GetMapping("/search/byModeleStartsWith")
    public List<VehiculeDTO> findByModeleStartingWithIgnoreCase(@RequestParam String prefix) {
        return vehiculeService.findByModeleStartingWithIgnoreCase(prefix);
    }

    // Scénario 8 : seuil fixé à 100 DT
    @GetMapping("/search/tarifGreaterThan100")
    public List<VehiculeDTO> findByTarifJournalierGreaterThan() {
        return vehiculeService.findByTarifJournalierGreaterThan(BigDecimal.valueOf(100));
    }

    // Scénario 9 : seuil fixé à 50 DT
    @GetMapping("/search/tarifLessThan50")
    public List<VehiculeDTO> findByTarifJournalierLessThan() {
        return vehiculeService.findByTarifJournalierLessThan(BigDecimal.valueOf(50));
    }

    // Scénario 10 : seuil fixé à 80 DT
    @GetMapping("/search/tarifGreaterThanEqual80")
    public List<VehiculeDTO> findByTarifJournalierGreaterThanEqual() {
        return vehiculeService.findByTarifJournalierGreaterThanEqual(BigDecimal.valueOf(80));
    }

    // Scénario 11 : marque Param + statut fixé à DISPONIBLE
    @GetMapping("/search/byMarqueAndDisponible")
    public List<VehiculeDTO> findByMarqueIgnoreCaseAndStatut(@RequestParam String marque) {
        return vehiculeService.findByMarqueIgnoreCaseAndStatut(marque, StatutVehicule.DISPONIBLE);
    }

    // Scénario 12 : SUV OU BERLINE (valeurs fixées)
    @GetMapping("/search/suvOrBerline")
    public List<VehiculeDTO> findByCategorieOrCategorie() {
        return vehiculeService.findByCategorieOrCategorie(CategorieVehicule.SUV, CategorieVehicule.BERLINE);
    }

    // Scénario 13 : marque Param + seuil fixé à 100 DT
    @GetMapping("/search/byMarqueAndTarifLessThan100")
    public List<VehiculeDTO> findByMarqueIgnoreCaseAndTarifJournalierLessThan(@RequestParam String marque) {
        return vehiculeService.findByMarqueIgnoreCaseAndTarifJournalierLessThan(marque, BigDecimal.valueOf(100));
    }

    // Scénario 17 : statut fixé à DISPONIBLE, tri croissant
    @GetMapping("/search/disponiblesByTarifAsc")
    public List<VehiculeDTO> findByStatutOrderByTarifJournalierAsc() {
        return vehiculeService.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }

    // Scénario 18 : tri décroissant sur tous les véhicules
    @GetMapping("/search/allByTarifDesc")
    public List<VehiculeDTO> findAllByOrderByTarifJournalierDesc() {
        return vehiculeService.findAllByOrderByTarifJournalierDesc();
    }

    // Exigence 1 : véhicules appartenant à une agence donnée
    @GetMapping("/byAgence/{idAgence}")
    public List<VehiculeDTO> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }
}
