package tn.esprit.autoloccce17.Mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloccce17.DTO.EmployeDTO;
import tn.esprit.autoloccce17.Entities.Employe;

import java.util.List;

// MapStruct : l'agence liée est aplatie (identifiant + nom) grâce à des sources imbriquées
@Mapper(componentModel = "spring")
public interface EmployeMapper {

    @Mapping(target = "idAgence", source = "agence.idAgence")
    @Mapping(target = "nomAgence", source = "agence.nom")
    EmployeDTO toDTO(Employe employe);

    List<EmployeDTO> toDTOs(List<Employe> employes);
}
