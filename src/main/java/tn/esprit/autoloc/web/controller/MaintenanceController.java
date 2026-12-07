package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.dto.MaintenanceDTO;
import tn.esprit.autoloc.dto.MaintenanceRequestDTO;
import tn.esprit.autoloc.service.MaintenanceService;

@RestController
@RequestMapping("/api/maintenances")
@Tag(name = "Maintenances")
public class MaintenanceController extends AbstractCrudController<MaintenanceDTO, MaintenanceRequestDTO> {
    public MaintenanceController(MaintenanceService service) {
        super(service);
    }
}
