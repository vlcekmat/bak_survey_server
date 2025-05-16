package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Survey;

import cz.cvut.fit.tjv.vlcekm15.survey.domain.Question;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Survey;

import java.util.Set;
import java.util.function.Function;

public class SurveyToDtoConverter implements Function<Survey, SurveyDto> {
    public SurveyToDtoConverter() {
        super();
    }

    @Override
    public SurveyDto apply(Survey survey) {
        return new SurveyDto(
                survey.getId_survey(),
                survey.getName(),
                survey.getClosed(),
                survey.getQuestions().stream().map(Question::getId_question).toList(),
                survey.getIntroText(),
                survey.getxAxisLabel(),
                survey.getyAxisLabel());
    }
}
