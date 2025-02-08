package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Question;

import cz.cvut.fit.tjv.vlcekm15.survey.domain.Question;

import java.util.Collection;
import java.util.HashSet;
import java.util.function.Function;

public class QuestionToDtoConverterCollection implements Function<Collection<Question>, Collection<QuestionDto>> {

    @Override
    public Collection<QuestionDto> apply(Collection<Question> questions) {
        QuestionToDtoConverter questionToDtoConverter = new QuestionToDtoConverter();
        Collection<QuestionDto> questionDtos = new HashSet<QuestionDto>();

        for (Question question: questions){
            questionDtos.add(questionToDtoConverter.apply(question));
        }
        return questionDtos;
    }
}
