package cz.cvut.fit.tjv.vlcekm15.survey.dao.jpa;

import cz.cvut.fit.tjv.vlcekm15.survey.dao.QuestionRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuestionJpaRepository extends QuestionRepository, JpaRepository<Question, Long> {
}
