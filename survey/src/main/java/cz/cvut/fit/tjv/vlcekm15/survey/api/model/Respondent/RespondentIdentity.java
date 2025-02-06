package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Respondent;

import cz.cvut.fit.tjv.vlcekm15.survey.domain.Respondent;

import java.util.function.Function;

public class RespondentIdentity implements Function<Respondent, Respondent> {
    @Override
    public Respondent apply(Respondent respondent) {
        return respondent;
    }
}