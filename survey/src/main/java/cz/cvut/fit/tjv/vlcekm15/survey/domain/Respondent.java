package cz.cvut.fit.tjv.vlcekm15.survey.domain;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Respondent implements DomainEntity<String>{

    public Respondent(String id_respondent, String login_code, String password_code){
        this.login_code = login_code;
        this.password_code = password_code;
        this.id_respondent = id_respondent;
    }
    @Id
    private String id_respondent;

    private String login_code;

    private String password_code;

    @ManyToMany
    private final Set<Question> filled = new HashSet<>();

    public Respondent() {

    }


    public String getId_respondent() {
        return id_respondent;
    }

    public void setId_respondent(String id_respondent) {
        this.id_respondent = id_respondent;
    }

    public String getLogin_code() {
        return login_code;
    }

    public void setLogin_code(String first_name) {
        this.login_code = first_name;
    }

    public String getPassword_code() {
        return password_code;
    }

    public void setPassword_code(String last_name) {
        this.password_code = last_name;
    }

    @Override
    public String getId() {
        return getId_respondent();
    }

    @Override
    public void setId(String newId){
        setId_respondent(newId);
    }
    public void addFilled(Question question){
        filled.add(question);
    }

    public void removeFilled(Question question){
        filled.remove(question);
    }

    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Respondent answer = (Respondent) o;

        return getId_respondent().equals(answer.getId_respondent());
    }

    public int hashCode() {
        return getId_respondent().hashCode();
    }
}
