package cz.cvut.fit.tjv.vlcekm15.survey.dao;

import cz.cvut.fit.tjv.vlcekm15.survey.domain.Question;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;

public interface QuestionRepository extends CrudRepository<Question, Long>{
    @Query(value = "SELECT q FROM Question q WHERE q.survey.id_survey = :#{#survey_id} ORDER BY q.questionOrder ASC")
    List<Question> findAllBySurvey(@Param("survey_id") Long survey_id);
}
