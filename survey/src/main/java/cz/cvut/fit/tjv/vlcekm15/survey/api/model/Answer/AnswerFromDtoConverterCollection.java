package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Answer;

import cz.cvut.fit.tjv.vlcekm15.survey.business.AnswerService;
import cz.cvut.fit.tjv.vlcekm15.survey.business.RespondentService;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Answer;

import java.util.Collection;
import java.util.HashSet;
import java.util.function.Function;

public class AnswerFromDtoConverterCollection implements Function<Collection<AnswerDto>, Collection<Answer>> {

    private AnswerService answerService;
    private RespondentService respondentService;
    public AnswerFromDtoConverterCollection(AnswerService answerService, RespondentService respondentService) {
        this.answerService = answerService;
        this.respondentService = respondentService;
    }

    @Override
    public Collection<Answer> apply(Collection<AnswerDto> answerDtos) {
        AnswerFromDtoConverter answerFromDtoConverter = new AnswerFromDtoConverter(answerService, respondentService);
        Collection<Answer> answers = new HashSet<Answer>();

        for (AnswerDto answerDto: answerDtos){
            answers.add(answerFromDtoConverter.apply(answerDto));
        }
        return answers;
    }
}
