package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Answer;

import java.util.Optional;
import java.util.function.Function;

import cz.cvut.fit.tjv.vlcekm15.survey.business.RespondentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import cz.cvut.fit.tjv.vlcekm15.survey.business.AnswerService;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Answer;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.AnswerFloat;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.AnswerText;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Question;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Respondent;

public class AnswerFromDtoConverter implements Function<AnswerDto, Answer> {

    private final AnswerService answerService;
    private final RespondentService respondentService;

    public AnswerFromDtoConverter(AnswerService answerService, RespondentService respondentService) {
        super();
        this.answerService = answerService;
        this.respondentService = respondentService;
    }

    @Override
    public Answer apply(AnswerDto answerDto) {

        Optional<Question> question = answerService.getQuestionById(answerDto.getQuestion_id());
        Optional<Respondent> respondent = respondentService.readById(answerDto.getRespondent_id());

        if (question.isEmpty() || respondent.isEmpty()){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Respondent or question does not exist");
        }
        else {

            switch (question.get().getQuestionType()) {
                case "OpenText" -> {
                    return new AnswerText(
                            answerDto.getId_answer(),
                            question.get(),
                            respondent.get(),
                            answerDto.getAnswer_text()
                    );
                }
                case "MultipleChoice" -> {
                    return new AnswerFloat(
                            answerDto.getId_answer(),
                            question.get(),
                            respondent.get(),
                            answerDto.getAnswer_float()
                    );
                }
                default -> throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid question type");
            }

            /*return new Answer(
                    answerDto.getId_answer(),
                    question.get(),
                    respondent.get(),
                    answerDto.getAnswer_float()
                    );*/
        }
    }
}
