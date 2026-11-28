package tn.esprit.autoloccce17.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloccce17.Entities.Enumeration.StatutReservation;

import java.time.LocalDate;

// DTO de réservation : client et véhicule sont aplatis en identifiants
@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class ReservationDTO {
    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutReservation statut;
    private Long idClient;
    private Long idVehicule;
}
