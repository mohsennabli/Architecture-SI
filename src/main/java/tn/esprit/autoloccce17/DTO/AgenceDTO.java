package tn.esprit.autoloccce17.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

// DTO d'agence : les collections d'entités sont remplacées par de simples identifiants
@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class AgenceDTO {
    private Long idAgence;
    private String nom;
    private String ville;
    private String adresse;
    private String telephone;
    // Relations aplaties pour éviter les boucles de sérialisation
    private List<Long> employeIds;
    private List<Long> vehiculeIds;
}
