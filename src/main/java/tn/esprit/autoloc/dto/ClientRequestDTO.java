package tn.esprit.autoloc.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO d'entrée (POST / PUT) d'un client.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientRequestDTO {

    @NotBlank @Size(max = 50)
    private String nom;

    @NotBlank @Size(max = 50)
    private String prenom;

    @NotBlank @Email @Size(max = 100)
    private String email;

    @Size(max = 20)
    private String telephone;

    @NotBlank @Size(max = 30)
    private String numPermis;

    /** Facultative : la date du jour est utilisée si elle est absente. */
    private LocalDate dateInscription;
}
