package tn.esprit.autoloccce17.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloccce17.DTO.VehiculeDTO;
import tn.esprit.autoloccce17.Entities.Vehicule;
import tn.esprit.autoloccce17.Mappers.VehiculeMapper;
import tn.esprit.autoloccce17.Repositories.VehiculeRepository;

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
}
