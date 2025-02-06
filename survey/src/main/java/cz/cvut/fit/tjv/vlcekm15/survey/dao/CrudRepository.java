package cz.cvut.fit.tjv.vlcekm15.survey.dao;

import cz.cvut.fit.tjv.vlcekm15.survey.domain.Admin;

import java.util.Collection;
import java.util.Optional;

public interface CrudRepository<T, ID> {
    T save(T entity);
    Optional<T> findById(ID id);
    boolean existsById(ID id);
    Collection<T> findAll();
    void deleteById(ID id);
}
