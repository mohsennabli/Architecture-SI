package tn.esprit.autoloccce17.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

// DTO de contrat : les paiements sont aplatis en identifiants
@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class ContratDTO {
    private Long idContrat;
    private LocalDate dateSignature;
    private BigDecimal montantTotal;
    private Boolean valide;
    private List<Long> paiementIds;
}
