package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.dto.AgenceDTO;
import tn.esprit.autoloc.dto.AgenceRequestDTO;
import tn.esprit.autoloc.service.AgenceService;

@RestController
@RequestMapping("/api/agences")
@Tag(name = "Agences")
public class AgenceController extends AbstractCrudController<AgenceDTO, AgenceRequestDTO> {
    public AgenceController(AgenceService service) {
        super(service);
    }
}
