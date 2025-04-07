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

    @Query(value = "SELECT COUNT(r) FROM Respondent r WHERE r.survey.id_survey = :#{#survey_id}")
    int countAllBySurveyId(Long survey_id);

    @Query(value = "SELECT COUNT(DISTINCT r.id_respondent) FROM Survey s JOIN Question q ON s.id_survey = q.survey.id_survey JOIN Answer a ON q.id_question = a.question.id_question JOIN Respondent r ON a.respondent.id_respondent = r.id_respondent WHERE s.id_survey = :survey_id")
    int countUniqueRespondentsFilledSurvey(@Param("survey_id") Long survey_id);

    @Query(value = "SELECT r FROM Respondent r WHERE r.login_code = :login_code AND r.survey.id_survey = :survey_id")
    Respondent findOneByLoginCodeAndSurveyId(String login_code, Long survey_id);
}
