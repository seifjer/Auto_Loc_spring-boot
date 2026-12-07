package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.dto.ReservationDTO;
import tn.esprit.autoloc.dto.ReservationRequestDTO;
import tn.esprit.autoloc.service.ReservationService;

@RestController
@RequestMapping("/api/reservations")
@Tag(name = "Reservations")
public class ReservationController extends AbstractCrudController<ReservationDTO, ReservationRequestDTO> {
    public ReservationController(ReservationService service) {
        super(service);
    }
}
