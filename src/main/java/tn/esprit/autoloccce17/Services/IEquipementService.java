package tn.esprit.autoloccce17.Services;

import tn.esprit.autoloccce17.DTO.EquipementDTO;
import tn.esprit.autoloccce17.Entities.Equipement;

import java.util.List;

public interface IEquipementService {

    EquipementDTO addEquipement(Equipement equipement);
    void deleteEquipement(Equipement equipement);
    List<EquipementDTO> findAllEquipements();
    EquipementDTO updateEquipement(Equipement equipement);

}
