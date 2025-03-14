package cz.cvut.fit.tjv.vlcekm15.survey.domain;

import javax.persistence.*;
import java.util.Objects;

@Entity
public class Answer implements DomainEntity<Long> {

    public Answer(Long id_answer, Question question, Respondent respondent, float answer_value){
        this.id_answer = id_answer;
        this.question = Objects.requireNonNull(question);
        this.respondent = Objects.requireNonNull(respondent);
        this.answer_value = answer_value;
    }

    @Id
    @GeneratedValue
    private Long id_answer;

    private float answer_value;

    @ManyToOne
    private Question question;

    @ManyToOne
    private Respondent respondent;

    public Answer() {

    }

    public Long getId_answer() {
        return id_answer;
    }

    public void setId_answer(Long id_answer) {
        this.id_answer = id_answer;
    }

    public float getAnswer_value() {
        return answer_value;
    }

    public void setAnswer_value(float answer_value) {
        this.answer_value = answer_value;
    }

    public Question getQuestion() {
        return question;
    }

    public void setQuestion(Question question) {
        this.question = question;
    }

    public Respondent getRespondent() {
        return respondent;
    }

    public void setRespondent(Respondent respondent) {
        this.respondent = respondent;
    }

    public Long getId() {
        return id_answer;
    }

    /*
    When an answer is being removed from the database,
    this method also removes the record in the respondent
    */
    @PreRemove
    private void removeFilledRelation(){
        respondent.removeFilled(question);
    }

    @Override
    public void setId(Long newId) {
        setId_answer(newId);
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Answer answer = (Answer) o;

        return getId_answer().equals(answer.getId_answer());
    }

    public int hashCode() {
        return getId_answer().hashCode();
    }
}
