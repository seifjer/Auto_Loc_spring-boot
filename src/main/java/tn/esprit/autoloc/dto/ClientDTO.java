package tn.esprit.autoloc.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO de sortie : le numéro de permis (donnée sensible) n'est pas exposé.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientDTO {

    private Long idClient;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    /** Reformatée en dd/MM/yyyy par MapStruct (dateFormat). */
    private String dateInscription;
}
