package cz.cvut.fit.tjv.vlcekm15.survey.dao.jpa;

import cz.cvut.fit.tjv.vlcekm15.survey.dao.AdminRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminJpaRepository extends AdminRepository, JpaRepository<Admin, Long> {
}
