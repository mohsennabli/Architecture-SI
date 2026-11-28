package tn.esprit.autoloccce17.Mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloccce17.DTO.MaintenanceDTO;
import tn.esprit.autoloccce17.Entities.Maintenance;

import java.util.List;

// MapStruct : le véhicule n'est exposé que par son identifiant
@Mapper(componentModel = "spring")
public interface MaintenanceMapper {

    @Mapping(target = "idVehicule", source = "vehicule.idVehicule")
    MaintenanceDTO toDTO(Maintenance maintenance);

    List<MaintenanceDTO> toDTOs(List<Maintenance> maintenances);
}
