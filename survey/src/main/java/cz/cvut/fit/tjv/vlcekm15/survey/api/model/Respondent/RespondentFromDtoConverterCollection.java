package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Respondent;

import cz.cvut.fit.tjv.vlcekm15.survey.business.SurveyService;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Respondent;

import java.util.Collection;
import java.util.HashSet;
import java.util.function.Function;

public class RespondentFromDtoConverterCollection implements Function<Collection<RespondentDto>, Collection<Respondent>> {

    private SurveyService surveyService;

    public RespondentFromDtoConverterCollection(SurveyService surveyService){
        super();
        this.surveyService = surveyService;
    }

    @Override
    public Collection<Respondent> apply(Collection<RespondentDto> respondentDtos) {
        RespondentFromDtoConverter respondentFromDtoConverter = new RespondentFromDtoConverter(surveyService);
        Collection<Respondent> respondents = new HashSet<Respondent>();

        for (RespondentDto respondentDto: respondentDtos){
            respondents.add(respondentFromDtoConverter.apply(respondentDto));
        }
        return respondents;
    }
}
