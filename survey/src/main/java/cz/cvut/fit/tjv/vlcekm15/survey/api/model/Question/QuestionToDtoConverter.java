package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Question;

import cz.cvut.fit.tjv.vlcekm15.survey.domain.Question;

import java.util.function.Function;

public class QuestionToDtoConverter implements Function<Question, QuestionDto> {
    @Override
    public QuestionDto apply(Question question) {
        return new QuestionDto(
                question.getId_question(),
                question.getText(),
                question.getValue_multiplier(),
                question.isRequired(),
                question.getSurvey().getId_survey());
    }
}
