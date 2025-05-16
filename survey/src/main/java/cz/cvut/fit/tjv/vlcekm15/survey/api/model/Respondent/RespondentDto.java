package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Respondent;

public class RespondentDto {
    public RespondentDto(String id_respondent, String login_code, String password_code, Long id_survey, String gender) {
        this.id_respondent = id_respondent;
        this.login_code = login_code;
        this.password_code = password_code;
        this.id_survey = id_survey;
        this.gender = gender;
    }

    private String id_respondent;

    private String login_code;

    private String password_code;

    private Long id_survey;

    private String gender;

    public String getId_respondent() {
        return id_respondent;
    }

    public void setId_respondent(String id_respondent) {
        this.id_respondent = id_respondent;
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

    public String getId() {
        return getId_respondent();
    }

    public void setId(String id) {
        setId_respondent(id);
    }

    public Long getId_survey() {
        return id_survey;
    }

    public void setId_survey(Long id_survey) {
        this.id_survey = id_survey;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
}
