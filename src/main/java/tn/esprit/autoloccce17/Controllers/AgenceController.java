package tn.esprit.autoloccce17.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloccce17.DTO.AgenceDTO;
import tn.esprit.autoloccce17.DTO.AgenceVehiculeCountDTO;
import tn.esprit.autoloccce17.Entities.Agence;
import tn.esprit.autoloccce17.Services.IAgenceService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/Agences")
public class AgenceController {

    private IAgenceService agenceSerive;
    @PostMapping("/ajouterAgence")
    public AgenceDTO ajouterAgence(@RequestBody Agence agence)

    {
        return agenceSerive.ajouterAgence(agence);
    }

    @PutMapping("/modifierAgence")
    public AgenceDTO modifierAgence(@RequestBody Agence agence)

    {
        return agenceSerive.modifierAgence(agence);
    }

    @DeleteMapping("/supprimerAgence/{id}")
    public void supprimerAgence(@PathVariable Long id)
    {
        agenceSerive.supprimerAgence(id);
    }



    @GetMapping("/getAgence/{id}")
    public AgenceDTO AfficherAgenceByID(@PathVariable Long id)
    {
        return agenceSerive.AfficherAgenceByID(id);
    }



    @GetMapping("/allAgences")
    public List<AgenceDTO> afficherAgences()
    {
        return agenceSerive.afficherAgences();
    }

    // Scénario 4 : By + IgnoreCase
    @GetMapping("/search/byVille")
    public List<AgenceDTO> findByVilleIgnoreCase(@RequestParam String ville) {
        return agenceSerive.findByVilleIgnoreCase(ville);
    }

    // Scénario 7 : EndingWith + IgnoreCase
    @GetMapping("/search/byNomEndsWith")
    public List<AgenceDTO> findByNomEndingWithIgnoreCase(@RequestParam String suffix) {
        return agenceSerive.findByNomEndingWithIgnoreCase(suffix);
    }

    // Exigence 3 : nombre de véhicules par agence
    @GetMapping("/countVehicules")
    public List<AgenceVehiculeCountDTO> countVehiculesByAgence() {
        return agenceSerive.countVehiculesByAgence();
    }

}
