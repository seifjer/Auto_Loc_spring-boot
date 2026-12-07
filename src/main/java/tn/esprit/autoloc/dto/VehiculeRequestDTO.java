package tn.esprit.autoloc.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO d'entrée d'un véhicule. Les équipements se gèrent via /equipements/{id}/affecter.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VehiculeRequestDTO {

    @NotBlank @Size(max = 20)
    private String immatriculation;

    @NotBlank @Size(max = 50)
    private String marque;

    @NotBlank @Size(max = 50)
    private String modele;

    @NotNull
    private CategorieVehicule categorie;

    @NotNull @DecimalMin("0.0")
    private BigDecimal tarifJournalier;

    @NotNull
    private StatutVehicule statut;

    /** Facultatif : on peut aussi utiliser /affecter-agence/{idAgence}. */
    private Long idAgence;
}
