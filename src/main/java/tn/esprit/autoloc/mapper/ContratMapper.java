package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.dto.ContratDTO;
import tn.esprit.autoloc.dto.ContratRequestDTO;

import java.util.List;

/**
 * Contrat : aplatissement de relations imbriquées (reservation.vehicule.immatriculation) et expression Java.
 */
@Mapper(config = MapStructConfig.class)
public interface ContratMapper extends EntityMapper<Contrat, ContratDTO, ContratRequestDTO> {

    @Override
    @Mapping(source = "reservation.idReservation", target = "idReservation")
    @Mapping(target = "nomClient", expression = "java(entity.getReservation() == null || entity.getReservation().getClient() == null ? null : entity.getReservation().getClient().getPrenom() + \" \" + entity.getReservation().getClient().getNom())")
    @Mapping(source = "reservation.vehicule.immatriculation", target = "immatriculationVehicule")
    ContratDTO toDto(Contrat entity);

    @Override
    List<ContratDTO> toDtoList(List<Contrat> entities);

    @Override
    @Mapping(target = "idContrat", ignore = true)
    @Mapping(target = "reservation", ignore = true)
    @Mapping(target = "paiements", ignore = true)
    Contrat toEntity(ContratRequestDTO request);

    @Override
    @Mapping(target = "idContrat", ignore = true)
    @Mapping(target = "reservation", ignore = true)
    @Mapping(target = "paiements", ignore = true)
    void updateEntity(ContratRequestDTO request, @MappingTarget Contrat entity);
}
