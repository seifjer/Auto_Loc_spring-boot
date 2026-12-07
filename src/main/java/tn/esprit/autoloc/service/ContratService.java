package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.dto.ContratDTO;
import tn.esprit.autoloc.dto.ContratRequestDTO;
import tn.esprit.autoloc.mapper.ContratMapper;
import tn.esprit.autoloc.repository.ContratRepository;
import tn.esprit.autoloc.repository.ReservationRepository;

@Service
public class ContratService extends AbstractCrudService<Contrat, ContratDTO, ContratRequestDTO> {

    private final ReservationRepository reservationRepository;

    public ContratService(ContratRepository repository, ContratMapper mapper, ReservationRepository reservationRepository) {
        super(repository, mapper, "Contrat");
        this.reservationRepository = reservationRepository;
    }

    @Override
    protected void completerEntite(ContratRequestDTO request, Contrat contrat) {
        contrat.setReservation(charger(reservationRepository, request.getIdReservation(), "Reservation"));
    }
}
