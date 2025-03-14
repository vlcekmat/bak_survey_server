package cz.cvut.fit.tjv.vlcekm15.survey.domain;

import java.util.Objects;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.ManyToOne;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public class Answer implements DomainEntity<Long> {

    public Answer(Long id_answer, Question question, Respondent respondent){
        this.id_answer = id_answer;
        this.question = Objects.requireNonNull(question);
        this.respondent = Objects.requireNonNull(respondent);
    }

    @Id
    @GeneratedValue
    private Long id_answer;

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
