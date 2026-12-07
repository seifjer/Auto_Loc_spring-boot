package tn.esprit.autoloc.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO d'entrée (POST / PUT) : pas d'identifiant, il est généré par la base.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AgenceRequestDTO {

    @NotBlank @Size(max = 100)
    private String nom;

    @NotBlank @Size(max = 50)
    private String ville;

    @NotBlank @Size(max = 200)
    private String adresse;

    @Size(max = 20)
    private String telephone;
}
