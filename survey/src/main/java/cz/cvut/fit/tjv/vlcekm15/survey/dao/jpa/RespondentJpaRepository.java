package cz.cvut.fit.tjv.vlcekm15.survey.dao.jpa;

import cz.cvut.fit.tjv.vlcekm15.survey.dao.RespondentRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Respondent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RespondentJpaRepository extends RespondentRepository, JpaRepository<Respondent, String> {
}
