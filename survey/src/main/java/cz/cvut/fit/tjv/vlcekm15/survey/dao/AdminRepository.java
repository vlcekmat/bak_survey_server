package cz.cvut.fit.tjv.vlcekm15.survey.dao;

import cz.cvut.fit.tjv.vlcekm15.survey.domain.Admin;

import java.util.Collection;
import java.util.List;

public interface AdminRepository extends CrudRepository<Admin, Long>{
    Collection<Admin> findByUsername(String username);
    Collection<Admin> findByOauth(String oauth);
}
