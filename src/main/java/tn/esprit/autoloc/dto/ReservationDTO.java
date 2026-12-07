package tn.esprit.autoloc.dto;

import tn.esprit.autoloc.domain.StatutReservation;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO de sortie d'une réservation : véhicule et client aplatis.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDTO {

    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutReservation statut;
    /** Aplati depuis reservation.vehicule */
    private Long idVehicule;
    private String immatriculationVehicule;
    /** Aplati depuis reservation.client */
    private Long idClient;
    private String nomClient;
}
