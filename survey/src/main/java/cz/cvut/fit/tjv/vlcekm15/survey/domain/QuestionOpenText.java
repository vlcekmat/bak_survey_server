package cz.cvut.fit.tjv.vlcekm15.survey.domain;

import javax.persistence.Entity;

@Entity
public class QuestionOpenText extends Question {
    public QuestionOpenText(Long id_question, String text, boolean required, Survey survey, int questionOrder) {
        super(id_question, text, required, survey, questionOrder);
    }

    public QuestionOpenText() {}

    @Override
    public String getQuestionType() {
        return "OpenText";
    }
}
