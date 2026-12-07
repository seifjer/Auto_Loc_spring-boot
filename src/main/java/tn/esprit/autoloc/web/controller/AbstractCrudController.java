package tn.esprit.autoloc.web.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import tn.esprit.autoloc.service.CrudService;

import java.util.List;

/**
 * Contrôleur CRUD générique : il reçoit des DTO d'entrée et renvoie des DTO de sortie.
 * Aucune entité JPA n'est exposée par l'API.
 *
 * @param <D> DTO de sortie
 * @param <C> DTO d'entrée (POST / PUT)
 */
public abstract class AbstractCrudController<D, C> {

    private final CrudService<D, C> service;

    protected AbstractCrudController(CrudService<D, C> service) {
        this.service = service;
    }

    @GetMapping
    public List<D> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public D findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<D> create(@Valid @RequestBody C request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    public D update(@PathVariable Long id, @Valid @RequestBody C request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
