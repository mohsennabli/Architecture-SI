package tn.esprit.autoloccce17.Mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import tn.esprit.autoloccce17.DTO.AgenceDTO;
import tn.esprit.autoloccce17.Entities.Agence;
import tn.esprit.autoloccce17.Entities.Employe;
import tn.esprit.autoloccce17.Entities.Vehicule;

import java.util.List;

// MapStruct : convertit l'entité Agence en DTO sans exposer ses relations bidirectionnelles
@Mapper(componentModel = "spring")
public interface AgenceMapper {

    @Mapping(target = "employeIds", source = "employes", qualifiedByName = "employeToId")
    @Mapping(target = "vehiculeIds", source = "vehicules", qualifiedByName = "vehiculeToId")
    AgenceDTO toDTO(Agence agence);

    List<AgenceDTO> toDTOs(List<Agence> agences);

    // Aplatissement des relations en identifiants
    @Named("employeToId")
    default Long employeToId(Employe employe) {
        return employe == null ? null : employe.getIdEmploye();
    }

    @Named("vehiculeToId")
    default Long vehiculeToId(Vehicule vehicule) {
        return vehicule == null ? null : vehicule.getIdVehicule();
    }
}
