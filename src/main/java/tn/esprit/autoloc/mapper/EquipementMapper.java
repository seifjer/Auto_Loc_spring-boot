package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.dto.EquipementDTO;
import tn.esprit.autoloc.dto.EquipementRequestDTO;

import java.util.List;

/**
 * Equipement : mapping simple. Réutilisé par VehiculeMapper (uses).
 */
@Mapper(config = MapStructConfig.class)
public interface EquipementMapper extends EntityMapper<Equipement, EquipementDTO, EquipementRequestDTO> {

    @Override
    EquipementDTO toDto(Equipement entity);

    @Override
    List<EquipementDTO> toDtoList(List<Equipement> entities);

    @Override
    @Mapping(target = "idEquipement", ignore = true)
    @Mapping(target = "vehicules", ignore = true)
    Equipement toEntity(EquipementRequestDTO request);

    @Override
    @Mapping(target = "idEquipement", ignore = true)
    @Mapping(target = "vehicules", ignore = true)
    void updateEntity(EquipementRequestDTO request, @MappingTarget Equipement entity);
}
