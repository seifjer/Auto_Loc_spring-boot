package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.dto.PaiementDTO;
import tn.esprit.autoloc.dto.PaiementRequestDTO;

import java.util.List;

/**
 * Paiement : le contrat est aplati en idContrat.
 */
@Mapper(config = MapStructConfig.class)
public interface PaiementMapper extends EntityMapper<Paiement, PaiementDTO, PaiementRequestDTO> {

    @Override
    @Mapping(source = "contrat.idContrat", target = "idContrat")
    PaiementDTO toDto(Paiement entity);

    @Override
    List<PaiementDTO> toDtoList(List<Paiement> entities);

    @Override
    @Mapping(target = "idPaiement", ignore = true)
    @Mapping(target = "contrat", ignore = true)
    Paiement toEntity(PaiementRequestDTO request);

    @Override
    @Mapping(target = "idPaiement", ignore = true)
    @Mapping(target = "contrat", ignore = true)
    void updateEntity(PaiementRequestDTO request, @MappingTarget Paiement entity);
}
