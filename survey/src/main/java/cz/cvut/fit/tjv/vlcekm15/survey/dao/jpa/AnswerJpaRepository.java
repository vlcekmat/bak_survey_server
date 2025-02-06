package cz.cvut.fit.tjv.vlcekm15.survey.dao.jpa;

import cz.cvut.fit.tjv.vlcekm15.survey.business.AnswerService;
import cz.cvut.fit.tjv.vlcekm15.survey.dao.AnswerRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Answer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AnswerJpaRepository extends AnswerRepository, JpaRepository<Answer, Long> {
}
