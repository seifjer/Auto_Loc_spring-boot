package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Agence;

import java.util.List;

public interface AgenceRepository extends JpaRepository<Agence, Long> {

    // Atelier Keywords

    /** 4. Agences situées dans une ville donnée (insensible à la casse). */
    List<Agence> findByVilleIgnoreCase(String ville);

    /** 7. Agences dont le nom se termine par une chaîne. */
    List<Agence> findByNomEndingWithIgnoreCase(String suffixe);
}
