package tn.esprit.autoloccce17.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// DTO d'équipement : aucune relation à aplatir
@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class EquipementDTO {
    private Long idEquipement;
    private String libelle;
}
