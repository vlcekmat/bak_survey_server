package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Survey;

import cz.cvut.fit.tjv.vlcekm15.survey.api.model.Respondent.RespondentFromDtoConverter;
import cz.cvut.fit.tjv.vlcekm15.survey.business.QuestionService;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Respondent;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Survey;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.function.Function;

public class SurveyFromDtoConverterCollection implements Function<Collection<SurveyDto>, Collection<Survey>> {

    private final QuestionService questionService;

    public SurveyFromDtoConverterCollection(QuestionService questionService) {
        super();
        this.questionService = questionService;
    }

    @Override
    public Collection<Survey> apply(Collection<SurveyDto> surveyDtos) {
        SurveyFromDtoConverter surveyFromDtoConverter = new SurveyFromDtoConverter(this.questionService);
        Collection<Survey> surveys = new HashSet<Survey>();

        for (SurveyDto surveyDto: surveyDtos){
            surveys.add(surveyFromDtoConverter.apply(surveyDto));
        }
        return surveys;
    }
}
