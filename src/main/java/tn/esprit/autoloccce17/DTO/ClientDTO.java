package tn.esprit.autoloccce17.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

// DTO client : numPermis (donnée sensible) et réservations (relation) sont volontairement absents
@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class ClientDTO {
    private Long idClient;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private LocalDate dateInscription;
}
