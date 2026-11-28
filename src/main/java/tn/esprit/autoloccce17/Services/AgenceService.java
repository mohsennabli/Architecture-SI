package tn.esprit.autoloccce17.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloccce17.DTO.AgenceDTO;
import tn.esprit.autoloccce17.DTO.AgenceVehiculeCountDTO;
import tn.esprit.autoloccce17.Entities.Agence;
import tn.esprit.autoloccce17.Mappers.AgenceMapper;
import tn.esprit.autoloccce17.Repositories.AgenceRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class AgenceService implements IAgenceService {
    private AgenceRepository agenceRepository;
    private AgenceMapper agenceMapper;

    @Override
    public AgenceDTO ajouterAgence(Agence agence) {
        return agenceMapper.toDTO(agenceRepository.save(agence));
    }

    @Override
    public void supprimerAgence(Long id) {
        agenceRepository.deleteById(id);
    }

    @Override
    public List<AgenceDTO> afficherAgences() {
        return agenceMapper.toDTOs(agenceRepository.findAll());
    }

    @Override
    public AgenceDTO modifierAgence(Agence agence) {
        return agenceMapper.toDTO(agenceRepository.save(agence));
    }

    @Override
    public AgenceDTO AfficherAgenceByID(Long id) {
        return agenceMapper.toDTO(agenceRepository.findById(id).orElse(null));
    }

    @Override
    public AgenceDTO addAgence(Agence agence) {
        return null;
    }

    @Override
    public void deleteAgenceById(Long id) {

    }

    @Override
    public List<AgenceDTO> FindAll() {
        return List.of();
    }

    @Override
    public AgenceDTO UpdateAgence(Agence agence) {
        return null;
    }

    @Override
    public List<AgenceDTO> findByVilleIgnoreCase(String ville) {
        return agenceMapper.toDTOs(agenceRepository.findByVilleIgnoreCase(ville));
    }

    @Override
    public List<AgenceDTO> findByNomEndingWithIgnoreCase(String suffix) {
        return agenceMapper.toDTOs(agenceRepository.findByNomEndingWithIgnoreCase(suffix));
    }

    @Override
    public List<AgenceVehiculeCountDTO> countVehiculesByAgence() {
        // Conversion des Object[] renvoyés par la requête JPQL en DTO lisibles
        List<AgenceVehiculeCountDTO> resultats = new ArrayList<>();
        for (Object[] ligne : agenceRepository.countVehiculesByAgence()) {
            resultats.add(new AgenceVehiculeCountDTO(
                    (Long) ligne[0],
                    (String) ligne[1],
                    ((Number) ligne[2]).longValue()));
        }
        return resultats;
    }
}
