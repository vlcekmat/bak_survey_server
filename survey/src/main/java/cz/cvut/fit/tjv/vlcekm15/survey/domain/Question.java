package cz.cvut.fit.tjv.vlcekm15.survey.domain;

import javax.persistence.*;
import java.util.Objects;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public abstract class Question implements DomainEntity<Long>{

    public Question (Long id_question, String text, boolean required, Survey survey, int questionOrder) {
        this.id_question = id_question;
        this.text = Objects.requireNonNull(text);
        this.required = required;
        this.survey = survey;
        this.questionOrder = questionOrder;
    }

    @Id
    @GeneratedValue
    private Long id_question;

    @Column(nullable = false, length = 3000)
    private String text;

    private boolean required;

    private int questionOrder;

    @ManyToOne(fetch= FetchType.LAZY)
    private Survey survey;

    public Question() {

    }

    public Survey getSurvey() {
        return survey;
    }

    public void setSurvey(Survey survey) {
        this.survey = survey;
    }

    public Long getId_question() {
        return id_question;
    }

    public void setId_question(Long id_question) {
        this.id_question = id_question;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public boolean isRequired() {
        return required;
    }

    public void setRequired(boolean required) {
        this.required = required;
    }

    public int getQuestionOrder() {
        return questionOrder;
    }

    public void setQuestionOrder(int questionOrder) {
        this.questionOrder = questionOrder;
    }

    public Long getId() {
        return getId_question();
    }

    @Override
    public void setId(Long newId) {
        setId_question(newId);
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Question answer = (Question) o;

        return getId_question().equals(answer.getId_question());
    }

    public int hashCode() {
        return getId_question().hashCode();
    }

    public String getQuestionType() {
        return "Question";
    }

}
