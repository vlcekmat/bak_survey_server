package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Survey;

import cz.cvut.fit.tjv.vlcekm15.survey.business.QuestionService;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Question;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Survey;

import java.util.Optional;
import java.util.function.Function;

public class SurveyFromDtoConverter implements Function<SurveyDto, Survey> {
    public SurveyFromDtoConverter(QuestionService questionService) {
        super();
        this.questionService = questionService;
    }

    private final QuestionService questionService;

    @Override
    public Survey apply(SurveyDto surveyDto) {
        Survey newSurvey = new Survey(surveyDto.getId_survey(), surveyDto.getName(), surveyDto.getIntroText(), surveyDto.getxAxisLabel(), surveyDto.getyAxisLabel());
        newSurvey.setClosed(surveyDto.getClosed());

        if (surveyDto.getQuestions() == null)
            return newSurvey;

        for (Long questionId : surveyDto.getQuestions()) {
            Optional<Question> questionOption = questionService.readById(questionId);

            if (questionOption.isPresent()) {
                newSurvey.addQuestion(questionOption.get());
            }
            else {
                throw new IllegalArgumentException("Question with id " + questionId + " not found.");
            }
        }
        return newSurvey;
    }
}
