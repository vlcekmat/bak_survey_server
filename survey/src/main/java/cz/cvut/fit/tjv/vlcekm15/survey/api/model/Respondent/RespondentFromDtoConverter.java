package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Respondent;

import cz.cvut.fit.tjv.vlcekm15.survey.domain.Respondent;

import java.util.function.Function;

public class RespondentFromDtoConverter implements Function<RespondentDto, Respondent> {
    public RespondentFromDtoConverter( ){
        super();
    }

    @Override
    public Respondent apply(RespondentDto respondentDto) {
        Respondent newRespondent = new Respondent(respondentDto.getId_respondent(),
                respondentDto.getLogin_code(),
                respondentDto.getPassword_code());
        newRespondent.setId_respondent(respondentDto.getId_respondent());
        return newRespondent;
    }
}
