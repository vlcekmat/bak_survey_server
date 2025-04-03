package cz.cvut.fit.tjv.vlcekm15.survey.domain;

import javax.persistence.Column;
import javax.persistence.ElementCollection;
import javax.persistence.Entity;
import javax.persistence.OneToMany;
import java.util.Collection;
import java.util.HashSet;

@Entity
public class QuestionMultipleChoice extends Question {

    public QuestionMultipleChoice(Long id_question, String text, boolean required, Survey survey, Axis axis, float valueMultiplier, int questionOrder) {
        super(id_question, text, required, survey, questionOrder);
        this.axis = axis;
        this.valueMultiplier = valueMultiplier;
    }

    public QuestionMultipleChoice() {}

    @Column(nullable = true)
    private Axis axis;

    @Column(nullable = true)
    private float valueMultiplier;

    @ElementCollection
    private Collection<Float> choices = new HashSet<>();

    @Override
    public String getQuestionType() {
        return "MultipleChoice";
    }

    public Axis getAxis() {
        return axis;
    }

    public void setAxis(Axis axis) {
        this.axis = axis;
    }

    public float getValueMultiplier() {
        return valueMultiplier;
    }

    public void setValueMultiplier(float valueMultiplier) {
        this.valueMultiplier = valueMultiplier;
    }

    public Collection<Float> getChoices() {
        return choices;
    }

    public void setChoices(Collection<Float> choices) {
        this.choices = choices;
    }
}
