package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.Maintenance;

import java.time.LocalDate;
import java.util.List;

public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {

    // ---- Atelier Keywords : Partie V (dates) ----

    /** 16. Maintenances dont la date de fin est comprise entre deux dates (bornes incluses). */
    List<Maintenance> findByDateFinBetween(LocalDate debut, LocalDate fin);
}
