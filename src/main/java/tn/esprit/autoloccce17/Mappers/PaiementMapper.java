package tn.esprit.autoloccce17.Mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloccce17.DTO.PaiementDTO;
import tn.esprit.autoloccce17.Entities.Paiement;

import java.util.List;

// MapStruct : le contrat n'est exposé que par son identifiant
@Mapper(componentModel = "spring")
public interface PaiementMapper {

    @Mapping(target = "idContrat", source = "contrat.idContrat")
    PaiementDTO toDTO(Paiement paiement);

    List<PaiementDTO> toDTOs(List<Paiement> paiements);
}
