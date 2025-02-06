package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Respondent;

public class RespondentDto {
    public RespondentDto(String id_respondent, String first_name, String last_name) {
        this.id_respondent = id_respondent;
        this.first_name = first_name;
        this.last_name = last_name;
    }

    private String id_respondent;

    private String first_name;

    private String last_name;

    public String getId_respondent() {
        return id_respondent;
    }

    public void setId_respondent(String id_respondent) {
        this.id_respondent = id_respondent;
    }

    public String getFirst_name() {
        return first_name;
    }

    public void setFirst_name(String first_name) {
        this.first_name = first_name;
    }

    public String getLast_name() {
        return last_name;
    }

    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }

    public String getId() {
        return getId_respondent();
    }

    public void setId(String id) {
        setId_respondent(id);
    }
}
