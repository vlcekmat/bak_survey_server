package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Question;

public class QuestionDto {

    public QuestionDto(Long id_question, String text, int value_multiplier, boolean required, Long survey_id) {
        this.id_question = id_question;
        this.text = text;
        this.value_multiplier = value_multiplier;
        this.required = required;
        this.survey_id = survey_id;
    }

    private Long id_question;
    private String text;
    private int value_multiplier;
    private boolean required;
    private Long survey_id;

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

    public Long getSurvey_id() {
        return survey_id;
    }

    public void setSurvey_id(Long survey_id) {
        this.survey_id = survey_id;
    }
}
