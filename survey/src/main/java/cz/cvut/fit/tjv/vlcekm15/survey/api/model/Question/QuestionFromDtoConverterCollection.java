package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Question;

import cz.cvut.fit.tjv.vlcekm15.survey.business.SurveyService;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Question;

import java.util.Collection;
import java.util.HashSet;
import java.util.function.Function;

public class QuestionFromDtoConverterCollection implements Function<Collection<QuestionDto>, Collection<Question>> {

    private final SurveyService surveyService;

    public QuestionFromDtoConverterCollection(SurveyService surveyService) {
        super();
        this.surveyService = surveyService;
    }

    @Override
    public Collection<Question> apply(Collection<QuestionDto> questionDtos) {
        QuestionFromDtoConverter questionFromDtoConverter = new QuestionFromDtoConverter(surveyService);
        Collection<Question> questions = new HashSet<Question>();

        for (QuestionDto questionDto: questionDtos){
            questions.add(questionFromDtoConverter.apply(questionDto));
        }
        return questions;
    }
}
