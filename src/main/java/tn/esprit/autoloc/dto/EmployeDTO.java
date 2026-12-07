package tn.esprit.autoloc.dto;

import tn.esprit.autoloc.domain.RoleEmploye;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO de sortie d'un employé.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeDTO {

    private Long idEmploye;
    private String nom;
    private String prenom;
    private RoleEmploye role;
    /** Aplati depuis employe.agence (null si l'employé n'est pas affecté) */
    private Long idAgence;
    private String nomAgence;
}
