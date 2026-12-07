package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.dto.EmployeDTO;
import tn.esprit.autoloc.dto.EmployeRequestDTO;

import java.util.List;

/**
 * Employe : l'agence est aplatie en idAgence / nomAgence. Elle est renseignée par le service à partir de idAgence.
 */
@Mapper(config = MapStructConfig.class)
public interface EmployeMapper extends EntityMapper<Employe, EmployeDTO, EmployeRequestDTO> {

    @Override
    @Mapping(source = "agence.idAgence", target = "idAgence")
    @Mapping(source = "agence.nom", target = "nomAgence")
    EmployeDTO toDto(Employe entity);

    @Override
    List<EmployeDTO> toDtoList(List<Employe> entities);

    @Override
    @Mapping(target = "idEmploye", ignore = true)
    @Mapping(target = "agence", ignore = true)
    Employe toEntity(EmployeRequestDTO request);

    @Override
    @Mapping(target = "idEmploye", ignore = true)
    @Mapping(target = "agence", ignore = true)
    void updateEntity(EmployeRequestDTO request, @MappingTarget Employe entity);
}
