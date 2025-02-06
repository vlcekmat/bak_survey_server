package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Respondent;

import cz.cvut.fit.tjv.vlcekm15.survey.domain.Respondent;

import java.util.Collection;
import java.util.HashSet;
import java.util.function.Function;

public class RespondentToDtoConverterCollection implements Function<Collection<Respondent>, Collection<RespondentDto>> {
    @Override
    public Collection<RespondentDto> apply(Collection<Respondent> respondents) {
        RespondentToDtoConverter respondentToDtoConverter = new RespondentToDtoConverter();
        Collection<RespondentDto> respondentDtos = new HashSet<RespondentDto>();

        for (Respondent respondent: respondents){
            respondentDtos.add(respondentToDtoConverter.apply(respondent));
        }
        return respondentDtos;
    }
}
