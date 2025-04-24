package cz.cvut.fit.tjv.vlcekm15.survey.dao;

import cz.cvut.fit.tjv.vlcekm15.survey.domain.Answer;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;

public interface AnswerRepository extends CrudRepository<Answer, Long>{
    @Query(value = "SELECT a FROM Answer a WHERE a.respondent.id_respondent = :#{#res_id}")
    Collection<Answer> findAllByRespondent(@Param("res_id") String res_id);

    @Query(value = "SELECT a FROM Answer a WHERE a.question.id_question = :#{#question_id}")
    Collection<Answer> findAllByQuestion(@Param("question_id") Long question_id);
}
