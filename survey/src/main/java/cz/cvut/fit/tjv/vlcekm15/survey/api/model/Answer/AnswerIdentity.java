package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Answer;

import cz.cvut.fit.tjv.vlcekm15.survey.domain.Answer;

import java.util.function.Function;

public class AnswerIdentity implements Function<Answer, Answer> {
    @Override
    public Answer apply(Answer answer) {
        return answer;
    }
}
