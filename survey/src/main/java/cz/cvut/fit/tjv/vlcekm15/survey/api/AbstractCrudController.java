package cz.cvut.fit.tjv.vlcekm15.survey.api;

import cz.cvut.fit.tjv.vlcekm15.survey.business.AbstractCrudService;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.DomainEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;

public abstract class AbstractCrudController<E extends DomainEntity<ID>, D, ID>{
    protected AbstractCrudService<E, ID> service;
    protected Function<E, D> toDtoConverter;
    protected Function<D, E> fromDtoConverter;

    protected Function<Collection<E>, Collection<D>> toDtoConverterCollection;
    protected Function<Collection<D>, Collection<E>> fromDtoConverterCollection;

    public AbstractCrudController(AbstractCrudService<E, ID> service) {
        this.service = service;
    }

    @PostMapping
    public D create(@RequestBody D e) {
        return toDtoConverter.apply(service.create(fromDtoConverter.apply(e)));
    }

    @GetMapping
    public Collection<D> readAll() {
        Collection<D> returningItems = toDtoConverterCollection.apply(service.readAll());
        return returningItems;
    }

    @GetMapping("/{id}")
    public D readById(@PathVariable ID id) {
        Optional<E> entity = service.readById(id);
        return toDtoConverter.apply(entity.get());
    }

    @PutMapping("/{id}")
    public void update(@RequestBody D e, @PathVariable ID id) {
        service.update(fromDtoConverter.apply(e));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable ID id) {
        service.deleteById(id);
    }

}
