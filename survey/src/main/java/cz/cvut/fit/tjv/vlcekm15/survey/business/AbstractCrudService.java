package cz.cvut.fit.tjv.vlcekm15.survey.business;

import cz.cvut.fit.tjv.vlcekm15.survey.dao.CrudRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.DomainEntity;

import java.util.Collection;
import java.util.Optional;
import java.util.concurrent.ExecutionException;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.server.ResponseStatusException;


public abstract class AbstractCrudService<E extends DomainEntity<K>, K>{

    protected final CrudRepository<E, K> repository;

    protected AbstractCrudService(CrudRepository<E, K> repository){
        this.repository = repository;
    }

    public E create(E entity) throws EntityStateException{

        if (entity.getId() != null){
            if (repository.existsById(entity.getId())){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "This item already exists");
            }
        }
        return repository.save(entity);
    }

    public Optional<E> readById(K id){
        return repository.findById(id);
    }

    public Collection<E> readAll(){
        Collection<E> foundItems = repository.findAll();
        return foundItems;
    }

    public E update (E entity) throws EntityStateException{
        if (repository.existsById(entity.getId()))
            return repository.save(entity);
        else
            throw new EntityStateException(entity);
    }

    public void deleteById(K id) {
        repository.deleteById(id);
    }


}
