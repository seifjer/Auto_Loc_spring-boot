package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // ---- Atelier Keywords : Partie V (dates) ----

    /** 14. Réservations dont la date de début est postérieure à une date. */
    List<Reservation> findByDateDebutAfter(LocalDate date);

    /** 15. Réservations dont la date de fin est antérieure à une date. */
    List<Reservation> findByDateFinBefore(LocalDate date);

    // ---- Atelier JPQL ----

    /** Réservations effectuées par un client. */
    @Query("SELECT r FROM Reservation r WHERE r.client.idClient = :idClient")
    List<Reservation> getReservationsByClient(@Param("idClient") Long idClient);

    /**
     * Nombre de réservations de chaque client.
     * LEFT JOIN : un client sans réservation apparaît avec 0.
     * Chaque ligne = [idClient (Long), nom (String), prenom (String), nombre (Long)].
     */
    @Query("SELECT c.idClient, c.nom, c.prenom, COUNT(r) FROM Client c LEFT JOIN c.reservations r " +
            "GROUP BY c.idClient, c.nom, c.prenom ORDER BY COUNT(r) DESC")
    List<Object[]> countReservationsByClient();
}
