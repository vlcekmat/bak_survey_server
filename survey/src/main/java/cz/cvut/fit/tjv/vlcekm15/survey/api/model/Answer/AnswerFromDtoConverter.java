package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Answer;

import cz.cvut.fit.tjv.vlcekm15.survey.business.AnswerService;
import cz.cvut.fit.tjv.vlcekm15.survey.business.QuestionService;
import cz.cvut.fit.tjv.vlcekm15.survey.business.RespondentService;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Answer;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Question;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Respondent;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;
import java.util.function.Function;

public class AnswerFromDtoConverter implements Function<AnswerDto, Answer> {

    private final AnswerService answerService;

    public AnswerFromDtoConverter(AnswerService answerService){
        super();
        this.answerService = answerService;
    }

    @Override
    public Answer apply(AnswerDto answerDto) {

        Optional<Question> question = answerService.getQuestionById(answerDto.getQuestion_id());
        Optional<Respondent> respondent = answerService.getRespondentById(answerDto.getRespondent_id());

        if (question.isEmpty() || respondent.isEmpty()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Respondent or question does not exist");
        }
        else {
            return new Answer(
                    answerDto.getId_answer(),
                    question.get(),
                    respondent.get(),
                    answerDto.getAnswer_value()
                    );
        }
    }
}
