package tn.esprit.autoloc.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO de sortie : la réservation est remplacée par quelques champs utiles.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ContratDTO {

    private Long idContrat;
    private LocalDate dateSignature;
    private BigDecimal montantTotal;
    private boolean valide;
    /** Aplati depuis contrat.reservation.idReservation */
    private Long idReservation;
    /** Aplati depuis contrat.reservation.client */
    private String nomClient;
    /** Aplati depuis contrat.reservation.vehicule.immatriculation */
    private String immatriculationVehicule;
}
