package cz.cvut.fit.tjv.vlcekm15.survey.domain;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
public class Choice implements DomainEntity<Long> {
    public Choice(float value) {
        this.value = value;
    }

    public Choice() {

    }

    @Id
    @GeneratedValue
    private Long id_choice;

    private float value;

    @Override
    public Long getId() {
        return id_choice;
    }

    @Override
    public void setId(Long newId) {
        this.id_choice = newId;
    }

    public float getValue() {
        return value;
    }

    public void setValue(float value) {
        this.value = value;
    }
}
