package tn.esprit.autoloccce17.Mappers;

import org.mapstruct.Mapper;
import tn.esprit.autoloccce17.DTO.EquipementDTO;
import tn.esprit.autoloccce17.Entities.Equipement;

import java.util.List;

// MapStruct : simple copie des champs de l'équipement vers le DTO
@Mapper(componentModel = "spring")
public interface EquipementMapper {

    EquipementDTO toDTO(Equipement equipement);

    List<EquipementDTO> toDTOs(List<Equipement> equipements);
}
