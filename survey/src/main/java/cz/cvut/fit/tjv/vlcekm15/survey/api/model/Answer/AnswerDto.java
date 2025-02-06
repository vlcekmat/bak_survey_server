package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Answer;

public class AnswerDto {
    public AnswerDto(Long id_answer, float answer_value, Long question_id, String respondent_id) {
        this.id_answer = id_answer;
        this.answer_value = answer_value;
        this.question_id = question_id;
        this.respondent_id = respondent_id;
    }
    private Long id_answer;
    private float answer_value;
    private Long question_id;
    private String respondent_id;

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

    public Long getQuestion_id() {
        return question_id;
    }

    public void setQuestion_id(Long question_id) {
        this.question_id = question_id;
    }

    public String getRespondent_id() {
        return respondent_id;
    }

    public void setRespondent_id(String respondent_id) {
        this.respondent_id = respondent_id;
    }
}
