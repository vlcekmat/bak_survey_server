package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Respondent;

import cz.cvut.fit.tjv.vlcekm15.survey.api.model.Answer.AnswerDto;
import cz.cvut.fit.tjv.vlcekm15.survey.business.RespondentService;
import cz.cvut.fit.tjv.vlcekm15.survey.dao.RespondentRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Answer;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Question;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Respondent;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashSet;
import java.util.Optional;
import java.util.function.Function;

public class RespondentFromDtoConverter implements Function<RespondentDto, Respondent> {
    public RespondentFromDtoConverter( ){
        super();
    }

    @Override
    public Respondent apply(RespondentDto respondentDto) {
        Respondent newRespondent = new Respondent(respondentDto.getId_respondent(),
                respondentDto.getFirst_name(),
                respondentDto.getLast_name());
        newRespondent.setId_respondent(respondentDto.getId_respondent());
        return newRespondent;
    }
}
