package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ReservationDTO;
import tn.esprit.autoloc.dto.ReservationRequestDTO;

import java.util.List;

/**
 * Reservation : cas multi-entités, le véhicule et le client sont aplatis dans un seul DTO.
 */
@Mapper(config = MapStructConfig.class)
public interface ReservationMapper extends EntityMapper<Reservation, ReservationDTO, ReservationRequestDTO> {

    @Override
    @Mapping(source = "vehicule.idVehicule", target = "idVehicule")
    @Mapping(source = "vehicule.immatriculation", target = "immatriculationVehicule")
    @Mapping(source = "client.idClient", target = "idClient")
    @Mapping(target = "nomClient", expression = "java(entity.getClient() == null ? null : entity.getClient().getPrenom() + \" \" + entity.getClient().getNom())")
    ReservationDTO toDto(Reservation entity);

    @Override
    List<ReservationDTO> toDtoList(List<Reservation> entities);

    @Override
    @Mapping(target = "idReservation", ignore = true)
    @Mapping(target = "vehicule", ignore = true)
    @Mapping(target = "client", ignore = true)
    @Mapping(target = "contrat", ignore = true)
    Reservation toEntity(ReservationRequestDTO request);

    @Override
    @Mapping(target = "idReservation", ignore = true)
    @Mapping(target = "vehicule", ignore = true)
    @Mapping(target = "client", ignore = true)
    @Mapping(target = "contrat", ignore = true)
    void updateEntity(ReservationRequestDTO request, @MappingTarget Reservation entity);
}
