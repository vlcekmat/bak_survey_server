package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Question;

import java.util.Collection;

public class QuestionDto {

    public QuestionDto(Long id_question, String text, float value_multiplier, boolean required, Long survey_id, String questionType, String axis, Collection<Float> choices, int questionOrder) {
        this.id_question = id_question;
        this.text = text;
        this.value_multiplier = value_multiplier;
        this.required = required;
        this.survey_id = survey_id;
        this.questionType = questionType;
        this.axis = axis;
        this.choices = choices;
        this.questionOrder = questionOrder;
    }

    public QuestionDto() {
    }

    private Long id_question;
    private String text;
    private float value_multiplier;
    private boolean required;
    private Long survey_id;
    private String questionType;
    private String axis;
    private Collection<Float> choices;
    private int questionOrder;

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

    public float getValue_multiplier() {
        return value_multiplier;
    }

    public void setValue_multiplier(float value_multiplier) {
        this.value_multiplier = value_multiplier;
    }

    public boolean isRequired() {
        return required;
    }

    public void setRequired(boolean required) {
        this.required = required;
    }

    public Long getSurvey_id() {
        return survey_id;
    }

    public void setSurvey_id(Long survey_id) {
        this.survey_id = survey_id;
    }

    public String getQuestionType() {
        return questionType;
    }

    public void setQuestionType(String questionType) {
        this.questionType = questionType;
    }

    public String getAxis() {
        return axis;
    }

    public void setAxis(String axis) {
        this.axis = axis;
    }

    public Collection<Float> getChoices() {
        return choices;
    }

    public int getQuestionOrder() {
        return questionOrder;
    }

    public void setQuestionOrder(int questionOrder) {
        this.questionOrder = questionOrder;
    }

    public void setChoices(Collection<Float> choices) {
        this.choices = choices;
    }
}
