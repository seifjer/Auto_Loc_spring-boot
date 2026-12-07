package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.dto.MaintenanceDTO;
import tn.esprit.autoloc.dto.MaintenanceRequestDTO;

import java.util.List;

/**
 * Maintenance : le véhicule est aplati ; il est résolu par le service à partir de idVehicule.
 */
@Mapper(config = MapStructConfig.class)
public interface MaintenanceMapper extends EntityMapper<Maintenance, MaintenanceDTO, MaintenanceRequestDTO> {

    @Override
    @Mapping(source = "vehicule.idVehicule", target = "idVehicule")
    @Mapping(source = "vehicule.immatriculation", target = "immatriculationVehicule")
    MaintenanceDTO toDto(Maintenance entity);

    @Override
    List<MaintenanceDTO> toDtoList(List<Maintenance> entities);

    @Override
    @Mapping(target = "idMaintenance", ignore = true)
    @Mapping(target = "vehicule", ignore = true)
    Maintenance toEntity(MaintenanceRequestDTO request);

    @Override
    @Mapping(target = "idMaintenance", ignore = true)
    @Mapping(target = "vehicule", ignore = true)
    void updateEntity(MaintenanceRequestDTO request, @MappingTarget Maintenance entity);
}
