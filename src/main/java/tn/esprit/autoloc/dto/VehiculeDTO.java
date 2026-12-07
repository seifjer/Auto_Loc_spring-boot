package tn.esprit.autoloc.dto;

import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.Set;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO de sortie d'un véhicule.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VehiculeDTO {

    private Long idVehicule;
    private String immatriculation;
    private String marque;
    private String modele;
    private CategorieVehicule categorie;
    private BigDecimal tarifJournalier;
    private StatutVehicule statut;
    /** Aplati depuis vehicule.agence (null si non affecté) */
    private Long idAgence;
    private String nomAgence;
    /** Mappé par EquipementMapper (attribut uses du mapper) */
    private Set<EquipementDTO> equipements;
}
