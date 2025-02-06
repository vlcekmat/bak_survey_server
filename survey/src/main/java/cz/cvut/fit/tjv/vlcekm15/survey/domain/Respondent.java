package cz.cvut.fit.tjv.vlcekm15.survey.domain;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Respondent implements DomainEntity<String>{

    public Respondent(String id_respondent, String first_name, String last_name){
        this.first_name = first_name;
        this.last_name = last_name;
        this.id_respondent = id_respondent;
    }
    @Id
    private String id_respondent;

    private String first_name;

    private String last_name;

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
