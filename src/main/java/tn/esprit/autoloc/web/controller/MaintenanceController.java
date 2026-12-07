package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.dto.MaintenanceDTO;
import tn.esprit.autoloc.dto.MaintenanceRequestDTO;
import tn.esprit.autoloc.service.MaintenanceService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/maintenances")
@Tag(name = "Maintenances")
public class MaintenanceController extends AbstractCrudController<MaintenanceDTO, MaintenanceRequestDTO> {

    private final MaintenanceService maintenanceService;

    public MaintenanceController(MaintenanceService service) {
        super(service);
        this.maintenanceService = service;
    }

    // ---- Atelier Keywords : Partie V ----

    @Operation(summary = "16. Maintenances dont la date de fin est entre deux dates (yyyy-MM-dd)")
    @GetMapping("/recherche/fin-entre")
    public List<MaintenanceDTO> finEntre(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return maintenanceService.rechercherFinEntre(debut, fin);
    }
}
