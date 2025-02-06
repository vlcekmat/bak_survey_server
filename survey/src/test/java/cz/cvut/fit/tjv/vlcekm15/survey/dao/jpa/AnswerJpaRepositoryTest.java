package cz.cvut.fit.tjv.vlcekm15.survey.dao.jpa;
import cz.cvut.fit.tjv.vlcekm15.survey.dao.QuestionRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Answer;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Question;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Respondent;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Collection;

@RunWith(SpringRunner.class)
@DataJpaTest
public class AnswerJpaRepositoryTest {
    @Autowired
    AnswerJpaRepository answerJpaRepository;

    @Autowired
    QuestionJpaRepository questionJpaRepository;

    @Autowired
    RespondentJpaRepository respondentJpaRepository;

    @AfterEach
    void tearDown() {
        answerJpaRepository.deleteAll();
        questionJpaRepository.deleteAll();
        respondentJpaRepository.deleteAll();
    }

    @Test
    void findAllByRespondent() {
        String respondentId = "test_respondent";
        Respondent respondent = new Respondent();
        respondent.setId(respondentId);
        respondent.setFirst_name("Petr");
        respondent.setLast_name("Kobliha");
        respondentJpaRepository.save(respondent);

        Question qa = new Question();
        qa.setRequired(true);
        qa.setText("dummyText_a");

        Question qb = new Question();
        qb.setRequired(false);
        qb.setText("dummyText_b");

        Question qc = new Question();
        qc.setRequired(false);
        qc.setText("dummyText_c");

        questionJpaRepository.save(qa);
        questionJpaRepository.save(qb);
        questionJpaRepository.save(qc);

        Answer aa = new Answer(0L, qa, respondent, 1);
        Answer ab = new Answer(0L, qb, respondent, -1);

        answerJpaRepository.save(aa);
        answerJpaRepository.save(ab);

        Collection<Answer> foundAnswers = answerJpaRepository.findAllByRespondent(respondentId);
        Assertions.assertEquals(2, foundAnswers.size());
    }

}
