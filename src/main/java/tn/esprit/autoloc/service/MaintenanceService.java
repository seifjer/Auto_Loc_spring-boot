package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.dto.MaintenanceDTO;
import tn.esprit.autoloc.dto.MaintenanceRequestDTO;
import tn.esprit.autoloc.mapper.MaintenanceMapper;
import tn.esprit.autoloc.repository.MaintenanceRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class MaintenanceService extends AbstractCrudService<Maintenance, MaintenanceDTO, MaintenanceRequestDTO> {

    private final MaintenanceRepository maintenanceRepository;
    private final VehiculeRepository vehiculeRepository;

    public MaintenanceService(MaintenanceRepository repository, MaintenanceMapper mapper, VehiculeRepository vehiculeRepository) {
        super(repository, mapper, "Maintenance");
        this.maintenanceRepository = repository;
        this.vehiculeRepository = vehiculeRepository;
    }

    @Override
    protected void completerEntite(MaintenanceRequestDTO request, Maintenance maintenance) {
        maintenance.setVehicule(charger(vehiculeRepository, request.getIdVehicule(), "Vehicule"));
    }

    // ---- Atelier Keywords : Partie V ----

    /** 16. Maintenances dont la date de fin est comprise entre deux dates. */
    @Transactional(readOnly = true)
    public List<MaintenanceDTO> rechercherFinEntre(LocalDate debut, LocalDate fin) {
        if (debut.isAfter(fin)) {
            throw new IllegalArgumentException("La date de début doit être antérieure ou égale à la date de fin");
        }
        return mapper.toDtoList(maintenanceRepository.findByDateFinBetween(debut, fin));
    }
}
