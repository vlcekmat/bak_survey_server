package cz.cvut.fit.tjv.vlcekm15.survey.domain;

import javax.persistence.Column;
import javax.persistence.Entity;

@Entity
public class AnswerFloat extends Answer {

    @Column(nullable = true)
    private float answer_float;

    public AnswerFloat(Long id_answer, Question question, Respondent respondent, float answer_float) {
        super(id_answer, question, respondent);
        this.answer_float = answer_float;
    }

    public AnswerFloat() {
    }

    public float getAnswer_float() {
        return answer_float;
    }

    public void setAnswer_float(float answer_float) {
        this.answer_float = answer_float;
    }

}
