package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.dto.AgenceDTO;
import tn.esprit.autoloc.dto.AgenceRequestDTO;
import tn.esprit.autoloc.service.AgenceService;

import java.util.List;

@RestController
@RequestMapping("/api/agences")
@Tag(name = "Agences")
public class AgenceController extends AbstractCrudController<AgenceDTO, AgenceRequestDTO> {

    private final AgenceService agenceService;

    public AgenceController(AgenceService service) {
        super(service);
        this.agenceService = service;
    }

    // ---- Atelier Keywords ----

    @Operation(summary = "4. Agences situées dans une ville donnée")
    @GetMapping("/recherche/ville")
    public List<AgenceDTO> parVille(@RequestParam String ville) {
        return agenceService.rechercherParVille(ville);
    }

    @Operation(summary = "7. Agences dont le nom se termine par une chaîne")
    @GetMapping("/recherche/nom-termine")
    public List<AgenceDTO> nomTermine(@RequestParam String suffixe) {
        return agenceService.rechercherNomTerminantPar(suffixe);
    }
}
