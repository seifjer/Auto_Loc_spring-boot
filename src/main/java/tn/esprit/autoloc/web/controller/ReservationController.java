package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.dto.ReservationDTO;
import tn.esprit.autoloc.dto.ReservationRequestDTO;
import tn.esprit.autoloc.dto.StatistiqueDTO;
import tn.esprit.autoloc.service.ReservationService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@Tag(name = "Reservations")
public class ReservationController extends AbstractCrudController<ReservationDTO, ReservationRequestDTO> {

    private final ReservationService reservationService;

    public ReservationController(ReservationService service) {
        super(service);
        this.reservationService = service;
    }

    // ---- Atelier Keywords : Partie V ----

    @Operation(summary = "14. Réservations dont la date de début est après une date (yyyy-MM-dd)")
    @GetMapping("/recherche/debut-apres")
    public List<ReservationDTO> debutApres(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.rechercherDebutApres(date);
    }

    @Operation(summary = "15. Réservations dont la date de fin est avant une date (yyyy-MM-dd)")
    @GetMapping("/recherche/fin-avant")
    public List<ReservationDTO> finAvant(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.rechercherFinAvant(date);
    }

    // ---- Atelier JPQL ----

    @Operation(summary = "JPQL : réservations effectuées par un client")
    @GetMapping("/client/{idClient}")
    public List<ReservationDTO> getReservationsByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }

    @Operation(summary = "JPQL : nombre de réservations de chaque client")
    @GetMapping("/statistiques/par-client")
    public List<StatistiqueDTO> countReservationsByClient() {
        return reservationService.countReservationsByClient();
    }
}
