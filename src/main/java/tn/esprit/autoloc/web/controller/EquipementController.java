package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.dto.EquipementDTO;
import tn.esprit.autoloc.dto.EquipementRequestDTO;
import tn.esprit.autoloc.service.EquipementService;

@RestController
@RequestMapping("/api/equipements")
@Tag(name = "Equipements")
public class EquipementController extends AbstractCrudController<EquipementDTO, EquipementRequestDTO> {
    public EquipementController(EquipementService service) {
        super(service);
    }
}
