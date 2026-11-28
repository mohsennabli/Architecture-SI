package tn.esprit.autoloccce17.Mappers;

import org.mapstruct.Mapper;
import tn.esprit.autoloccce17.DTO.ClientDTO;
import tn.esprit.autoloccce17.Entities.Client;

import java.util.List;

// MapStruct : le numéro de permis et les réservations ne sont pas copiés dans le DTO
@Mapper(componentModel = "spring")
public interface ClientMapper {

    ClientDTO toDTO(Client client);

    List<ClientDTO> toDTOs(List<Client> clients);
}
