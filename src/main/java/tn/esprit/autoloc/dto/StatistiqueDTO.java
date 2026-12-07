package tn.esprit.autoloc.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Résultat d'une requête JPQL d'agrégation (COUNT ... GROUP BY).
 * Remplace le List<Object[]> brut par un objet lisible côté front.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StatistiqueDTO {
    /** Identifiant de l'agence ou du client. */
    private Long id;
    /** Nom de l'agence ou nom complet du client. */
    private String libelle;
    /** Nombre de véhicules ou de réservations. */
    private Long nombre;
}
