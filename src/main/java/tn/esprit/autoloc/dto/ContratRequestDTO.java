package tn.esprit.autoloc.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO d'entrée : la réservation est désignée par son identifiant.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ContratRequestDTO {

    @NotNull
    private LocalDate dateSignature;

    @NotNull @DecimalMin("0.0")
    private BigDecimal montantTotal;

    private boolean valide;

    @NotNull
    private Long idReservation;
}
