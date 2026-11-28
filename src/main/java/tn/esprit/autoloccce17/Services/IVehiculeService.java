package tn.esprit.autoloccce17.Services;

import tn.esprit.autoloccce17.DTO.VehiculeDTO;
import tn.esprit.autoloccce17.Entities.Vehicule;

import java.util.List;

public interface IVehiculeService {

    VehiculeDTO addVehicule(Vehicule vehicule);
    void deleteVehicule(Vehicule vehicule);
    VehiculeDTO updateVehicule(Vehicule vehicule);
    List<VehiculeDTO> findAllVehicules();
}
