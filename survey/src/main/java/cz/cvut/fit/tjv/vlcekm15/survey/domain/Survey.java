package cz.cvut.fit.tjv.vlcekm15.survey.domain;

import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import java.util.HashSet;
import java.util.Set;

public class Survey implements DomainEntity<Long> {

    public Survey(Long id_survey, String name){
        this.id_survey = id_survey;
        this.name = name;
    }

    @Id
    @GeneratedValue
    private Long id_survey;

    private String name;

    private Boolean closed = true;

    @OneToMany
    private final Set<Question> questions = new HashSet<>();

    public Boolean isClosed(){
        return closed;
    }

    public Boolean isOpen(){
        return !closed;
    }

    public void close(){
        closed = true;
    }

    public void open(){
        closed = false;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Boolean getClosed() {
        return closed;
    }

    public void setClosed(Boolean closed) {
        this.closed = closed;
    }

    @Override
    public Long getId() {
        return id_survey;
    }

    @Override
    public void setId(Long newId) {
        this.id_survey = newId;
    }
}
