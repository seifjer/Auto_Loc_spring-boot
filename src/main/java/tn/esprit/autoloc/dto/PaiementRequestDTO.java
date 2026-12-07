package tn.esprit.autoloc.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import tn.esprit.autoloc.domain.ModePaiement;

import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO d'entrée d'un paiement.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaiementRequestDTO {

    @NotNull @DecimalMin("0.0")
    private BigDecimal montant;

    @NotNull
    private LocalDate datePaiement;

    @NotNull
    private ModePaiement modePaiement;

    @NotNull
    private Long idContrat;
}
