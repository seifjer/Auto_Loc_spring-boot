package tn.esprit.autoloc.mapper;

import org.mapstruct.MappingTarget;

import java.util.List;

/**
 * Contrat commun à tous les mappers.
 *
 * @param <E> entité JPA
 * @param <D> DTO de sortie (réponse)
 * @param <C> DTO d'entrée (POST / PUT)
 */
public interface EntityMapper<E, D, C> {

    D toDto(E entity);

    List<D> toDtoList(List<E> entities);

    E toEntity(C request);

    void updateEntity(C request, @MappingTarget E entity);
}
