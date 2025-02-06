package cz.cvut.fit.tjv.vlcekm15.survey.domain;

import java.io.Serializable;

public interface DomainEntity<ID> extends Serializable{

    ID getId();
    void setId(ID newId);
}
