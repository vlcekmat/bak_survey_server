package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Survey;



import cz.cvut.fit.tjv.vlcekm15.survey.domain.Survey;

import java.util.Collection;
import java.util.HashSet;
import java.util.function.Function;

public class SurveyToDtoConverterCollection implements Function<Collection<Survey>, Collection<SurveyDto>> {
    @Override
    public Collection<SurveyDto> apply(Collection<Survey> surveys) {
        SurveyToDtoConverter surveyToDtoConverter = new SurveyToDtoConverter();
        Collection<SurveyDto> surveyDtos = new HashSet<SurveyDto>();

        for (Survey survey: surveys){
            surveyDtos.add(surveyToDtoConverter.apply(survey));
        }
        return surveyDtos;
    }
}
