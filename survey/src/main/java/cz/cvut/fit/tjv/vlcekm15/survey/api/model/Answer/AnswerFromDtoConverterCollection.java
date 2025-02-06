package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Answer;

import cz.cvut.fit.tjv.vlcekm15.survey.business.AnswerService;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Answer;

import java.util.Collection;
import java.util.HashSet;
import java.util.function.Function;

public class AnswerFromDtoConverterCollection implements Function<Collection<AnswerDto>, Collection<Answer>> {

    private AnswerService answerService;
    public AnswerFromDtoConverterCollection(AnswerService answerService){
        this.answerService = answerService;
    }

    @Override
    public Collection<Answer> apply(Collection<AnswerDto> answerDtos) {
        AnswerFromDtoConverter answerFromDtoConverter = new AnswerFromDtoConverter(answerService);
        Collection<Answer> answers = new HashSet<Answer>();

        for (AnswerDto answerDto: answerDtos){
            answers.add(answerFromDtoConverter.apply(answerDto));
        }
        return answers;
    }
}
