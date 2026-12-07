package tn.esprit.autoloc.mapper;

import org.mapstruct.MapperConfig;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

/**
 * Configuration commune à tous les mappers :
 * - componentModel = "spring" : chaque mapper devient un bean injectable ;
 * - unmappedTargetPolicy = WARN : un champ cible oublié est signalé à la compilation ;
 * - nullValuePropertyMappingStrategy = IGNORE : lors d'un updateEntity, un champ null
 *   dans le DTO ne remplace pas la valeur existante de l'entité.
 */
@MapperConfig(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.WARN,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface MapStructConfig {
}
