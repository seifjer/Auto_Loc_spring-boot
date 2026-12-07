package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.VehiculeDTO;
import tn.esprit.autoloc.dto.VehiculeRequestDTO;

import java.util.List;

/**
 * Vehicule : agence aplatie, équipements convertis par EquipementMapper (uses).
 */
@Mapper(config = MapStructConfig.class, uses = EquipementMapper.class)
public interface VehiculeMapper extends EntityMapper<Vehicule, VehiculeDTO, VehiculeRequestDTO> {

    @Override
    @Mapping(source = "agence.idAgence", target = "idAgence")
    @Mapping(source = "agence.nom", target = "nomAgence")
    VehiculeDTO toDto(Vehicule entity);

    @Override
    List<VehiculeDTO> toDtoList(List<Vehicule> entities);

    @Override
    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "maintenances", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    Vehicule toEntity(VehiculeRequestDTO request);

    @Override
    @Mapping(target = "idVehicule", ignore = true)
    @Mapping(target = "agence", ignore = true)
    @Mapping(target = "maintenances", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "equipements", ignore = true)
    void updateEntity(VehiculeRequestDTO request, @MappingTarget Vehicule entity);
}
