package tn.esprit.autoloccce17.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloccce17.Entities.Enumeration.CategorieVehicule;
import tn.esprit.autoloccce17.Entities.Enumeration.StatutVehicule;

import java.math.BigDecimal;

// DTO véhicule : maintenances et réservations absentes, agence aplatie en id + nom
@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class VehiculeDTO {
    private Long idVehicule;
    private String immatriculation;
    private String marque;
    private String modele;
    private CategorieVehicule categorie;
    private BigDecimal tarifJournalier;
    private StatutVehicule statut;
    private Long idAgence;
    private String nomAgence;
}
