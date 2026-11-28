package tn.esprit.autoloccce17.Services;

import tn.esprit.autoloccce17.DTO.AgenceDTO;
import tn.esprit.autoloccce17.DTO.AgenceVehiculeCountDTO;
import tn.esprit.autoloccce17.Entities.Agence;

import java.util.List;

public interface IAgenceService {

    AgenceDTO ajouterAgence(Agence agence);

    void supprimerAgence(Long id);

    List<AgenceDTO> afficherAgences();

    AgenceDTO modifierAgence(Agence agence);

    AgenceDTO AfficherAgenceByID(Long id);

    AgenceDTO addAgence(Agence agence);
    void deleteAgenceById(Long id);
    List<AgenceDTO> FindAll();
    AgenceDTO UpdateAgence(Agence agence);

    List<AgenceDTO> findByVilleIgnoreCase(String ville);
    List<AgenceDTO> findByNomEndingWithIgnoreCase(String suffix);

    List<AgenceVehiculeCountDTO> countVehiculesByAgence();


}
