package tn.esprit.autoloc.service;

import java.util.List;

/**
 * Contrat CRUD exposé aux contrôleurs : ne manipule que des DTO, jamais les entités.
 *
 * @param <D> DTO de sortie
 * @param <C> DTO d'entrée (POST / PUT)
 */
public interface CrudService<D, C> {

    List<D> findAll();

    D findById(Long id);

    D create(C request);

    D update(Long id, C request);

    void deleteById(Long id);
}
