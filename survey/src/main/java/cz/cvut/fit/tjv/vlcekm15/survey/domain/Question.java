package cz.cvut.fit.tjv.vlcekm15.survey.domain;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import java.util.Objects;

@Entity
public class Question implements DomainEntity<Long>{

    public Question (Long id_question, String text, int value_multiplier, boolean required, Survey survey) {
        this.id_question = id_question;
        this.text = Objects.requireNonNull(text);
        this.value_multiplier = value_multiplier;
        this.required = required;
        this.survey = survey;
    }

    @Id
    @GeneratedValue
    private Long id_question;

    private String text;

    private int value_multiplier;

    private boolean required;

    @ManyToOne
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

    public int getValue_multiplier() {
        return value_multiplier;
    }

    public void setValue_multiplier(int value_multiplier) {
        this.value_multiplier = value_multiplier;
    }

    public boolean isRequired() {
        return required;
    }

    public void setRequired(boolean required) {
        this.required = required;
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
}
