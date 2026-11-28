package tn.esprit.autoloccce17.Mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloccce17.DTO.ReservationDTO;
import tn.esprit.autoloccce17.Entities.Reservation;

import java.util.List;

// MapStruct : client et véhicule sont aplatis en identifiants pour éviter les boucles
@Mapper(componentModel = "spring")
public interface ReservationMapper {

    @Mapping(target = "idClient", source = "client.idClient")
    @Mapping(target = "idVehicule", source = "vehicule.idVehicule")
    ReservationDTO toDTO(Reservation reservation);

    List<ReservationDTO> toDTOs(List<Reservation> reservations);
}
