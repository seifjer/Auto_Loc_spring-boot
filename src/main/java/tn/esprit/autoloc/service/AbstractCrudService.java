package tn.esprit.autoloc.service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.mapper.EntityMapper;
import tn.esprit.autoloc.web.exception.ResourceNotFoundException;

import java.util.List;

/**
 * Implémentation générique du CRUD avec MapStruct.
 * Le mapping entité -> DTO est fait ici, dans une transaction : les relations LAZY
 * (agence, vehicule, client...) sont donc chargées sans LazyInitializationException
 * (spring.jpa.open-in-view=false).
 *
 * @param <E> entité JPA
 * @param <D> DTO de sortie
 * @param <C> DTO d'entrée
 */
public abstract class AbstractCrudService<E, D, C> implements CrudService<D, C> {

    protected final JpaRepository<E, Long> repository;
    protected final EntityMapper<E, D, C> mapper;
    private final String entityName;

    protected AbstractCrudService(JpaRepository<E, Long> repository,
                                  EntityMapper<E, D, C> mapper,
                                  String entityName) {
        this.repository = repository;
        this.mapper = mapper;
        this.entityName = entityName;
    }

    @Override
    @Transactional(readOnly = true)
    public List<D> findAll() {
        return mapper.toDtoList(repository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public D findById(Long id) {
        return mapper.toDto(findEntityById(id));
    }

    @Override
    @Transactional
    public D create(C request) {
        E entity = mapper.toEntity(request);
        completerEntite(request, entity);
        avantEnregistrement(entity);
        return mapper.toDto(repository.save(entity));
    }

    @Override
    @Transactional
    public D update(Long id, C request) {
        E entity = findEntityById(id);
        mapper.updateEntity(request, entity);
        completerEntite(request, entity);
        avantEnregistrement(entity);
        return mapper.toDto(repository.save(entity));
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        findEntityById(id);
        repository.deleteById(id);
    }

    /** Charge l'entité ou lève une 404. Utilisable par les autres services. */
    public E findEntityById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        entityName + " introuvable avec l'identifiant " + id));
    }

    /**
     * Point d'extension : renseigner les relations à partir des identifiants du DTO
     * (ex : idAgence -> Agence). Par défaut, rien à faire.
     */
    protected void completerEntite(C request, E entity) {
    }

    /** Point d'extension : règles métier avant l'enregistrement. Par défaut, rien à faire. */
    protected void avantEnregistrement(E entity) {
    }

    /** Utilitaire pour résoudre une relation à partir de son identifiant. */
    protected <X> X charger(JpaRepository<X, Long> repo, Long id, String nom) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        nom + " introuvable avec l'identifiant " + id));
    }
}
