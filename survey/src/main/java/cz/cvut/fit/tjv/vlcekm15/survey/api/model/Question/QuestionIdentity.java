package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Question;

import cz.cvut.fit.tjv.vlcekm15.survey.domain.Question;

import java.util.function.Function;

public class QuestionIdentity implements Function<Question, Question> {
    @Override
    public Question apply(Question question) {
        return question;
    }
}