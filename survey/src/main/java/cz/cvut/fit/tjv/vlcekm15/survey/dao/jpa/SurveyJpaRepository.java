package cz.cvut.fit.tjv.vlcekm15.survey.dao.jpa;

import cz.cvut.fit.tjv.vlcekm15.survey.dao.SurveyRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Survey;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SurveyJpaRepository extends SurveyRepository, JpaRepository<Survey, Long> {
}
