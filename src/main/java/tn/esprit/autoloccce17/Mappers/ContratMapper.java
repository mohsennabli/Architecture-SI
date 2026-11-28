package tn.esprit.autoloccce17.Mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import tn.esprit.autoloccce17.DTO.ContratDTO;
import tn.esprit.autoloccce17.Entities.Contrat;
import tn.esprit.autoloccce17.Entities.Paiement;

import java.util.List;

// MapStruct : les paiements sont remplacés par leurs identifiants
@Mapper(componentModel = "spring")
public interface ContratMapper {

    @Mapping(target = "paiementIds", source = "paiements", qualifiedByName = "paiementToId")
    ContratDTO toDTO(Contrat contrat);

    List<ContratDTO> toDTOs(List<Contrat> contrats);

    @Named("paiementToId")
    default Long paiementToId(Paiement paiement) {
        return paiement == null ? null : paiement.getIdPaiement();
    }
}
