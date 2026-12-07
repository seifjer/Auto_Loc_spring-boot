package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.dto.AgenceDTO;
import tn.esprit.autoloc.dto.AgenceRequestDTO;

import java.util.List;

/**
 * Agence : champs de même nom mappés automatiquement, collections ignorées.
 */
@Mapper(config = MapStructConfig.class)
public interface AgenceMapper extends EntityMapper<Agence, AgenceDTO, AgenceRequestDTO> {

    @Override
    AgenceDTO toDto(Agence entity);

    @Override
    List<AgenceDTO> toDtoList(List<Agence> entities);

    @Override
    @Mapping(target = "idAgence", ignore = true)
    @Mapping(target = "employes", ignore = true)
    @Mapping(target = "vehicules", ignore = true)
    Agence toEntity(AgenceRequestDTO request);

    @Override
    @Mapping(target = "idAgence", ignore = true)
    @Mapping(target = "employes", ignore = true)
    @Mapping(target = "vehicules", ignore = true)
    void updateEntity(AgenceRequestDTO request, @MappingTarget Agence entity);
}
