package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    @Query("select v from Vehicule v " +
            "left join fetch v.agence " +
            "left join fetch v.equipements " +
            "where v.idVehicule = :id")
    Optional<Vehicule> findDetailsById(@Param("id") Long id);

    // =====================================================================
    // Atelier Keywords : méthodes dérivées Spring Data JPA (aucune requête écrite)
    // =====================================================================

    // ---- Partie I : recherches simples ----
    /** 1. Véhicules d'une marque précise. */
    List<Vehicule> findByMarque(String marque);

    /** 2. Véhicules d'une catégorie donnée. */
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    /** 3. Véhicules ayant un statut donné (DISPONIBLE). */
    List<Vehicule> findByStatut(StatutVehicule statut);

    // ---- Partie II : recherches partielles ----
    /** 5. Marque contenant une chaîne (insensible à la casse). */
    List<Vehicule> findByMarqueContainingIgnoreCase(String chaine);

    /** 6. Modèle commençant par une chaîne (insensible à la casse). */
    List<Vehicule> findByModeleStartingWithIgnoreCase(String prefixe);

    // ---- Partie III : comparaisons numériques ----
    /** 8. Tarif strictement supérieur à un seuil (100 DT). */
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal seuil);

    /** 9. Tarif strictement inférieur à un seuil (50 DT). */
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal seuil);

    /** 10. Tarif supérieur ou égal à un seuil (80 DT). */
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal seuil);

    // ---- Partie IV : combinaison de critères ----
    /** 11. Marque donnée ET statut donné (DISPONIBLE). */
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    /** 12. Catégorie SUV OU BERLINE. */
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule categorie1, CategorieVehicule categorie2);

    /** 13. Marque donnée ET tarif inférieur à un seuil (100 DT). */
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal seuil);

    // ---- Partie VI : tri ----
    /** 17. Véhicules d'un statut (DISPONIBLE) triés par tarif croissant. */
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    /** 18. Tous les véhicules triés par tarif décroissant. */
    List<Vehicule> findAllByOrderByTarifJournalierDesc();

    // =====================================================================
    // Atelier JPQL
    // =====================================================================

    /** Véhicules appartenant à une agence donnée. */
    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);

    /**
     * Nombre de véhicules de chaque agence.
     * LEFT JOIN : une agence sans véhicule apparaît avec 0.
     * Chaque ligne = [idAgence (Long), nom (String), nombre (Long)].
     */
    @Query("SELECT a.idAgence, a.nom, COUNT(v) FROM Agence a LEFT JOIN a.vehicules v " +
            "GROUP BY a.idAgence, a.nom ORDER BY COUNT(v) DESC")
    List<Object[]> countVehiculesByAgence();
}
