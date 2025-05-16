package cz.cvut.fit.tjv.vlcekm15.survey.domain;

import javax.persistence.Column;
import javax.persistence.Entity;

@Entity
public class AnswerText extends Answer {

    @Column(nullable = true)
    private String answer_text;

    public AnswerText(Long id_answer, Question question, Respondent respondent, String answer_text) {
        super(id_answer, question, respondent);
        this.answer_text = answer_text;
    }

    public AnswerText() {
    }

    public String getAnswer_text() {
        return answer_text;
    }

    public void setAnswer_text(String answer_text) {
        this.answer_text = answer_text;
    }

}
