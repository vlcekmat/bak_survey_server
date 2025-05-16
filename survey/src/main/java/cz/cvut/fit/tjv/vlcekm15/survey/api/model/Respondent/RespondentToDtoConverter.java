package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Respondent;

import cz.cvut.fit.tjv.vlcekm15.survey.domain.Respondent;

import java.util.function.Function;

public class RespondentToDtoConverter implements Function<Respondent, RespondentDto> {

    public RespondentToDtoConverter( ){
        super();
    }

    @Override
    public RespondentDto apply(Respondent respondent) {
        return new RespondentDto(
                respondent.getId_respondent(),
                respondent.getLogin_code(),
                respondent.getPassword_code(),
                respondent.getSurvey().getId_survey(),
                respondent.getGender()
        );
    }
}
