package tn.esprit.autoloccce17.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloccce17.Entities.Enumeration.ModePaiement;

import java.math.BigDecimal;
import java.time.LocalDate;

// DTO de paiement : le contrat est remplacé par son identifiant
@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class PaiementDTO {
    private Long idPaiement;
    private BigDecimal montant;
    private LocalDate datePaiement;
    private ModePaiement modePaiement;
    private Long idContrat;
}
