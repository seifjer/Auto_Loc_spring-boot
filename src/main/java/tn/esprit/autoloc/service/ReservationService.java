package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ReservationDTO;
import tn.esprit.autoloc.dto.StatistiqueDTO;
import tn.esprit.autoloc.dto.ReservationRequestDTO;
import tn.esprit.autoloc.mapper.ReservationMapper;
import tn.esprit.autoloc.repository.ReservationRepository;
import tn.esprit.autoloc.repository.ClientRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class ReservationService extends AbstractCrudService<Reservation, ReservationDTO, ReservationRequestDTO> {

    private final ReservationRepository reservationRepository;
    private final VehiculeRepository vehiculeRepository;
    private final ClientRepository clientRepository;

    public ReservationService(ReservationRepository repository, ReservationMapper mapper,
                              VehiculeRepository vehiculeRepository, ClientRepository clientRepository) {
        super(repository, mapper, "Reservation");
        this.reservationRepository = repository;
        this.vehiculeRepository = vehiculeRepository;
        this.clientRepository = clientRepository;
    }

    @Override
    protected void completerEntite(ReservationRequestDTO request, Reservation reservation) {
        reservation.setVehicule(charger(vehiculeRepository, request.getIdVehicule(), "Vehicule"));
        reservation.setClient(charger(clientRepository, request.getIdClient(), "Client"));
    }

    // ---- Atelier Keywords : Partie V ----

    /** 14. Réservations commençant après une date. */
    @Transactional(readOnly = true)
    public List<ReservationDTO> rechercherDebutApres(LocalDate date) {
        return mapper.toDtoList(reservationRepository.findByDateDebutAfter(date));
    }

    /** 15. Réservations se terminant avant une date. */
    @Transactional(readOnly = true)
    public List<ReservationDTO> rechercherFinAvant(LocalDate date) {
        return mapper.toDtoList(reservationRepository.findByDateFinBefore(date));
    }

    // ---- Atelier JPQL ----

    /** Réservations d'un client (404 si le client n'existe pas). */
    @Transactional(readOnly = true)
    public List<ReservationDTO> getReservationsByClient(Long idClient) {
        charger(clientRepository, idClient, "Client");
        return mapper.toDtoList(reservationRepository.getReservationsByClient(idClient));
    }

    /** Nombre de réservations par client : conversion des Object[] en StatistiqueDTO. */
    @Transactional(readOnly = true)
    public List<StatistiqueDTO> countReservationsByClient() {
        return reservationRepository.countReservationsByClient().stream()
                .map(ligne -> new StatistiqueDTO(
                        (Long) ligne[0],
                        ligne[2] + " " + ligne[1],
                        ((Number) ligne[3]).longValue()))
                .toList();
    }
}
