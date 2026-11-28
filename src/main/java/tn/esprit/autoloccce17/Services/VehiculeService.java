package tn.esprit.autoloccce17.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloccce17.DTO.VehiculeDTO;
import tn.esprit.autoloccce17.Entities.Enumeration.CategorieVehicule;
import tn.esprit.autoloccce17.Entities.Enumeration.StatutVehicule;
import tn.esprit.autoloccce17.Entities.Vehicule;
import tn.esprit.autoloccce17.Mappers.VehiculeMapper;
import tn.esprit.autoloccce17.Repositories.VehiculeRepository;

import java.math.BigDecimal;
import java.util.List;
@Service
@AllArgsConstructor
public class VehiculeService implements IVehiculeService {
    private VehiculeRepository vehiculeRepository;
    private VehiculeMapper vehiculeMapper;

    @Override
    public VehiculeDTO addVehicule(Vehicule vehicule) {
        return null;
    }

    @Override
    public void deleteVehicule(Vehicule vehicule) {

    }

    @Override
    public VehiculeDTO updateVehicule(Vehicule vehicule) {
        return null;
    }

    @Override
    public List<VehiculeDTO> findAllVehicules() {
        return vehiculeMapper.toDTOs(List.of());
    }

    @Override
    public List<VehiculeDTO> findByMarqueIgnoreCase(String marque) {
        return vehiculeMapper.toDTOs(vehiculeRepository.findByMarqueIgnoreCase(marque));
    }

    @Override
    public List<VehiculeDTO> findByCategorie(CategorieVehicule categorie) {
        return vehiculeMapper.toDTOs(vehiculeRepository.findByCategorie(categorie));
    }

    @Override
    public List<VehiculeDTO> findByStatut(StatutVehicule statut) {
        return vehiculeMapper.toDTOs(vehiculeRepository.findByStatut(statut));
    }

    @Override
    public List<VehiculeDTO> findByMarqueContainingIgnoreCase(String fragment) {
        return vehiculeMapper.toDTOs(vehiculeRepository.findByMarqueContainingIgnoreCase(fragment));
    }

    @Override
    public List<VehiculeDTO> findByModeleStartingWithIgnoreCase(String prefix) {
        return vehiculeMapper.toDTOs(vehiculeRepository.findByModeleStartingWithIgnoreCase(prefix));
    }

    @Override
    public List<VehiculeDTO> findByTarifJournalierGreaterThan(BigDecimal seuil) {
        return vehiculeMapper.toDTOs(vehiculeRepository.findByTarifJournalierGreaterThan(seuil));
    }

    @Override
    public List<VehiculeDTO> findByTarifJournalierLessThan(BigDecimal seuil) {
        return vehiculeMapper.toDTOs(vehiculeRepository.findByTarifJournalierLessThan(seuil));
    }

    @Override
    public List<VehiculeDTO> findByTarifJournalierGreaterThanEqual(BigDecimal seuil) {
        return vehiculeMapper.toDTOs(vehiculeRepository.findByTarifJournalierGreaterThanEqual(seuil));
    }

    @Override
    public List<VehiculeDTO> findByMarqueIgnoreCaseAndStatut(String marque, StatutVehicule statut) {
        return vehiculeMapper.toDTOs(vehiculeRepository.findByMarqueIgnoreCaseAndStatut(marque, statut));
    }

    @Override
    public List<VehiculeDTO> findByCategorieOrCategorie(CategorieVehicule categorie1, CategorieVehicule categorie2) {
        return vehiculeMapper.toDTOs(vehiculeRepository.findByCategorieOrCategorie(categorie1, categorie2));
    }

    @Override
    public List<VehiculeDTO> findByMarqueIgnoreCaseAndTarifJournalierLessThan(String marque, BigDecimal seuil) {
        return vehiculeMapper.toDTOs(vehiculeRepository.findByMarqueIgnoreCaseAndTarifJournalierLessThan(marque, seuil));
    }

    @Override
    public List<VehiculeDTO> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut) {
        return vehiculeMapper.toDTOs(vehiculeRepository.findByStatutOrderByTarifJournalierAsc(statut));
    }

    @Override
    public List<VehiculeDTO> findAllByOrderByTarifJournalierDesc() {
        return vehiculeMapper.toDTOs(vehiculeRepository.findAllByOrderByTarifJournalierDesc());
    }

    @Override
    public List<VehiculeDTO> getVehiculesByAgence(Long idAgence) {
        return vehiculeMapper.toDTOs(vehiculeRepository.getVehiculesByAgence(idAgence));
    }
}
