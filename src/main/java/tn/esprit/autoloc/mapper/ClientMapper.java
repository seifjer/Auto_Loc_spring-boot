package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.dto.ClientDTO;
import tn.esprit.autoloc.dto.ClientRequestDTO;

import java.util.List;

/**
 * Client : reformatage de la date (dateFormat) ; numPermis absent du DTO de sortie donc jamais exposé.
 */
@Mapper(config = MapStructConfig.class)
public interface ClientMapper extends EntityMapper<Client, ClientDTO, ClientRequestDTO> {

    @Override
    @Mapping(source = "dateInscription", target = "dateInscription", dateFormat = "dd/MM/yyyy")
    ClientDTO toDto(Client entity);

    @Override
    List<ClientDTO> toDtoList(List<Client> entities);

    @Override
    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Client toEntity(ClientRequestDTO request);

    @Override
    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    void updateEntity(ClientRequestDTO request, @MappingTarget Client entity);
}
