package tn.esprit.autoloccce17.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloccce17.DTO.EquipementDTO;
import tn.esprit.autoloccce17.Entities.Equipement;
import tn.esprit.autoloccce17.Mappers.EquipementMapper;

import java.util.List;
@Service
@AllArgsConstructor
public class EquipementService implements IEquipementService {
    private EquipementMapper equipementMapper;

    @Override
    public EquipementDTO addEquipement(Equipement equipement) {
        return null;
    }

    @Override
    public void deleteEquipement(Equipement equipement) {

    }

    @Override
    public List<EquipementDTO> findAllEquipements() {
        return equipementMapper.toDTOs(List.of());
    }

    @Override
    public EquipementDTO updateEquipement(Equipement equipement) {
        return null;
    }
}
