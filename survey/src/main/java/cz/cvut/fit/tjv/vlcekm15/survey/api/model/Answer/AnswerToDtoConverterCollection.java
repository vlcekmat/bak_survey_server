package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Answer;

import cz.cvut.fit.tjv.vlcekm15.survey.business.AnswerService;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Answer;

import java.util.Collection;
import java.util.HashSet;
import java.util.function.Function;

public class AnswerToDtoConverterCollection implements Function<Collection<Answer>, Collection<AnswerDto>> {

    @Override
    public Collection<AnswerDto> apply(Collection<Answer> answers) {
        AnswerToDtoConverter answerToDtoConverter = new AnswerToDtoConverter();
        Collection<AnswerDto> answerDtos = new HashSet<AnswerDto>();

        for (Answer answer: answers){
            answerDtos.add(answerToDtoConverter.apply(answer));
        }
        return answerDtos;
    }
}
