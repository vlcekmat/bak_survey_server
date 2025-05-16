package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Answer;

public class AnswerDto {
    public AnswerDto(Long id_answer, Long question_id, String respondent_id, float answer_float, String answer_text, String login_code, String password_code) {
        this.id_answer = id_answer;
        this.answer_float = answer_float;
        this.answer_text = answer_text;
        this.question_id = question_id;
        this.respondent_id = respondent_id;
        this.login_code = login_code;
        this.password_code = password_code;
    }

    public AnswerDto() {
    }
    
    private Long id_answer;
    private float answer_float;
    private String answer_text;
    private Long question_id;
    private String respondent_id;

    private String login_code;
    private String password_code;

    public Long getId_answer() {
        return id_answer;
    }

    public void setId_answer(Long id_answer) {
        this.id_answer = id_answer;
    }

    public float getAnswer_float() {
        return answer_float;
    }

    public void setAnswer_float(float answer_float) {
        this.answer_float = answer_float;
    }

    public void setAnswer_text(String answer_text) {
        this.answer_text = answer_text;
    }

    public String getAnswer_text() {
        return answer_text;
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

    public String getLogin_code() {
        return login_code;
    }

    public void setLogin_code(String login_code) {
        this.login_code = login_code;
    }

    public String getPassword_code() {
        return password_code;
    }

    public void setPassword_code(String password_code) {
        this.password_code = password_code;
    }
}
