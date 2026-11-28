package tn.esprit.autoloccce17.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// DTO de comptage : client (id + nom + prénom) et nombre de réservations
@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class ClientReservationCountDTO {
    private Long idClient;
    private String nom;
    private String prenom;
    private Long nbReservations;
}
