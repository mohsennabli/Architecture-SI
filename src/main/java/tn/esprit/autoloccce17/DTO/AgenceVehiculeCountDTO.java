package tn.esprit.autoloccce17.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// DTO de comptage : agence (id + nom) et nombre de véhicules
@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class AgenceVehiculeCountDTO {
    private Long idAgence;
    private String nomAgence;
    private Long nbVehicules;
}
