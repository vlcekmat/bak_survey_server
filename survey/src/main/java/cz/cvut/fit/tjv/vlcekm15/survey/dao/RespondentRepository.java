package cz.cvut.fit.tjv.vlcekm15.survey.dao;

import cz.cvut.fit.tjv.vlcekm15.survey.domain.Answer;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Respondent;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;


public interface RespondentRepository extends CrudRepository<Respondent, String>{
    @Query(value = "SELECT r FROM Respondent r WHERE r.survey.id_survey = :#{#survey_id}")
    Collection<Respondent> findAllBySurvey(@Param("survey_id") Long survey_id);

    @Query(value = "SELECT r FROM Respondent r JOIN r.filled f WHERE r.id_respondent = :res_id AND f.id_question = :question_id")
    Collection<Respondent> findAllByFilledQuestion(@Param("res_id") String res_id, @Param("question_id") Long question_id);
}
