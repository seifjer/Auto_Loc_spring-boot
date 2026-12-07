package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.dto.MaintenanceDTO;
import tn.esprit.autoloc.dto.MaintenanceRequestDTO;
import tn.esprit.autoloc.mapper.MaintenanceMapper;
import tn.esprit.autoloc.repository.MaintenanceRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;

@Service
public class MaintenanceService extends AbstractCrudService<Maintenance, MaintenanceDTO, MaintenanceRequestDTO> {

    private final VehiculeRepository vehiculeRepository;

    public MaintenanceService(MaintenanceRepository repository, MaintenanceMapper mapper, VehiculeRepository vehiculeRepository) {
        super(repository, mapper, "Maintenance");
        this.vehiculeRepository = vehiculeRepository;
    }

    @Override
    protected void completerEntite(MaintenanceRequestDTO request, Maintenance maintenance) {
        maintenance.setVehicule(charger(vehiculeRepository, request.getIdVehicule(), "Vehicule"));
    }
}
