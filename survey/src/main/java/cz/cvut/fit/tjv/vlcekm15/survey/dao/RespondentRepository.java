package cz.cvut.fit.tjv.vlcekm15.survey.dao;

import cz.cvut.fit.tjv.vlcekm15.survey.domain.Respondent;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;


public interface RespondentRepository extends CrudRepository<Respondent, String>{
    @Query(value = "SELECT r FROM Respondent r WHERE r.survey.id_survey = :#{#survey_id}")
    Collection<Respondent> findAllBySurvey(@Param("survey_id") Long survey_id);
}
