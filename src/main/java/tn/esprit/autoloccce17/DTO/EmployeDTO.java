package tn.esprit.autoloccce17.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloccce17.Entities.Enumeration.Role;

// DTO employé : l'agence est aplatie en identifiant et en nom
@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class EmployeDTO {
    private Long idEmploye;
    private String nom;
    private String prenom;
    private Role role;
    private Long idAgence;
    private String nomAgence;
}
