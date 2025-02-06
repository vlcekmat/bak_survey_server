package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Answer;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Answer;

import java.util.function.Function;

public class AnswerToDtoConverter implements Function<Answer, AnswerDto> {
    @Override
    public AnswerDto apply(Answer answer) {
        return new AnswerDto(
                answer.getId_answer(),
                answer.getAnswer_value(),
                answer.getQuestion().getId_question(),
                answer.getRespondent().getId_respondent());
    }
}
