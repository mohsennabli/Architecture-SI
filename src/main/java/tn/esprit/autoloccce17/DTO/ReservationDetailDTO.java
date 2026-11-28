package tn.esprit.autoloccce17.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloccce17.Entities.Enumeration.StatutReservation;

import java.time.LocalDate;

// DTO construit directement par une requête JPQL (jointure Réservation / Client / Véhicule)
@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class ReservationDetailDTO {
    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String nomClient;
    private String prenomClient;
    private String immatriculationVehicule;
    private StatutReservation statut;
}
