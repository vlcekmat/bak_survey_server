package cz.cvut.fit.tjv.vlcekm15.survey.domain;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.OneToMany;
import java.util.Collection;

@Entity
public class QuestionMultipleChoice extends Question {

    public QuestionMultipleChoice(Long id_question, String text, boolean required, Survey survey, Axis axis, float valueMultiplier) {
        super(id_question, text, required, survey);
        this.axis = axis;
        this.valueMultiplier = valueMultiplier;
    }

    public QuestionMultipleChoice() {}

    @Column(nullable = true)
    private Axis axis;

    @Column(nullable = true)
    private float valueMultiplier;

    @Column(nullable = true)
    @OneToMany
    private Collection<Choice> choices;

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

    public Collection<Choice> getChoices() {
        return choices;
    }

    public void setChoices(Collection<Choice> choices) {
        this.choices = choices;
    }
}
