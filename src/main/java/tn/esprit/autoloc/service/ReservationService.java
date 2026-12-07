package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ReservationDTO;
import tn.esprit.autoloc.dto.ReservationRequestDTO;
import tn.esprit.autoloc.mapper.ReservationMapper;
import tn.esprit.autoloc.repository.ReservationRepository;
import tn.esprit.autoloc.repository.ClientRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

@Service
public class ReservationService extends AbstractCrudService<Reservation, ReservationDTO, ReservationRequestDTO> {

    private final VehiculeRepository vehiculeRepository;
    private final ClientRepository clientRepository;

    public ReservationService(ReservationRepository repository, ReservationMapper mapper,
                              VehiculeRepository vehiculeRepository, ClientRepository clientRepository) {
        super(repository, mapper, "Reservation");
        this.vehiculeRepository = vehiculeRepository;
        this.clientRepository = clientRepository;
    }

    @Override
    protected void completerEntite(ReservationRequestDTO request, Reservation reservation) {
        reservation.setVehicule(charger(vehiculeRepository, request.getIdVehicule(), "Vehicule"));
        reservation.setClient(charger(clientRepository, request.getIdClient(), "Client"));
    }
}
