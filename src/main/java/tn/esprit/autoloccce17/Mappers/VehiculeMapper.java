package tn.esprit.autoloccce17.Mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloccce17.DTO.VehiculeDTO;
import tn.esprit.autoloccce17.Entities.Vehicule;

import java.util.List;

// MapStruct : agence aplatie, maintenances et réservations absentes du DTO
@Mapper(componentModel = "spring")
public interface VehiculeMapper {

    @Mapping(target = "idAgence", source = "agence.idAgence")
    @Mapping(target = "nomAgence", source = "agence.nom")
    VehiculeDTO toDTO(Vehicule vehicule);

    List<VehiculeDTO> toDTOs(List<Vehicule> vehicules);
}
