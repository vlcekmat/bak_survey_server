package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Answer;
import java.util.function.Function;

import cz.cvut.fit.tjv.vlcekm15.survey.domain.Answer;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.AnswerFloat;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.AnswerText;

public class AnswerToDtoConverter implements Function<Answer, AnswerDto> {
    @Override
    public AnswerDto apply(Answer answer) {
        
        AnswerDto answerDto = new AnswerDto();
        answerDto.setId_answer(answer.getId_answer());
        answerDto.setQuestionType(answer.getQuestion().getQuestionType());
        answerDto.setQuestion_id(answer.getQuestion().getId_question());
        answerDto.setRespondent_id(answer.getRespondent().getId_respondent());

        switch (answer.getQuestion().getQuestionType()) {
            case "OpenText" -> {
                answerDto.setAnswer_text(((AnswerText) answer).getAnswer_text());
            }
            case "MultipleChoice" -> {
                answerDto.setAnswer_float(((AnswerFloat) answer).getAnswer_float());
            }
            default -> throw new IllegalArgumentException("Invalid question type");
        }


        
        return answerDto;
        
    }
}
