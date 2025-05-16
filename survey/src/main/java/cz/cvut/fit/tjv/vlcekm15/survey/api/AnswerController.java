package cz.cvut.fit.tjv.vlcekm15.survey.api;

import cz.cvut.fit.tjv.vlcekm15.survey.api.model.Answer.*;
import cz.cvut.fit.tjv.vlcekm15.survey.api.model.Compass.CompassDto;
import cz.cvut.fit.tjv.vlcekm15.survey.business.AnswerService;
import cz.cvut.fit.tjv.vlcekm15.survey.business.QuestionService;
import cz.cvut.fit.tjv.vlcekm15.survey.business.RespondentService;
import cz.cvut.fit.tjv.vlcekm15.survey.business.SurveyService;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

@RestController
@RequestMapping("/answer")
public class AnswerController extends AbstractCrudController<Answer, AnswerDto, Long>{

    private final SurveyService surveyService;
    private QuestionService questionService;
    private RespondentService respondentService;
    public AnswerController(AnswerService service, QuestionService questionService, RespondentService respondentService, SurveyService surveyService) {
        super(service);

        this.questionService = questionService;
        this.respondentService = respondentService;

        fromDtoConverter = new AnswerFromDtoConverter(service, respondentService);
        toDtoConverter = new AnswerToDtoConverter();
        toDtoConverterCollection = new AnswerToDtoConverterCollection();
        fromDtoConverterCollection = new AnswerFromDtoConverterCollection(service, respondentService);
        this.surveyService = surveyService;
    }

    @GetMapping("/respondent")
    public Collection<AnswerDto> readAllRespondent(
            @RequestParam Optional<String> idRespondent
    ) {
        if (idRespondent.isPresent()){
            return toDtoConverterCollection.apply(((AnswerService)service).getAnswersByRespondentId(idRespondent.get()));
        }
        else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid request");
        }
    }

    @PostMapping
    public AnswerDto create(@RequestBody AnswerDto e) {
        Optional<Respondent> respondentOptional = respondentService.readById(e.getRespondent_id());
        Optional<Question> questionOptional = questionService.readById(e.getQuestion_id());

        if (respondentOptional.isEmpty() || questionOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Respondent or question does not exist");
        }

        Respondent respondent = respondentOptional.get();
        Question question = questionOptional.get();

        if (question.getClass().getSimpleName().equals("QuestionMultipleChoice")) {
            QuestionMultipleChoice mcQuestion = (QuestionMultipleChoice) question;
            if (!mcQuestion.getChoices().contains(e.getAnswer_float())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid answer");
            }
        }

        if (!Objects.equals(respondent.getSurvey().getId_survey(), question.getSurvey().getId_survey())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Respondent and question are not from the same survey");
        }

        Survey survey = question.getSurvey();

        // Check access pair
        // AccessPair = login code and password code that ensures the respondent responds for themselves
        if (!respondent.getLogin_code().equals(e.getLogin_code()) || !respondent.getPassword_code().equals(e.getPassword_code())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Invalid access pair");
        }


        if (survey.isClosed()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "This survey is currently closed");
        }

        if (respondentService.respondentAlreadyFilled(respondent.getId(), question.getId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Respondent already filled this question");
        }

        respondent.addFilled(question);
        respondentService.update(respondent);

        try {
            AnswerDto dtoToReturn = toDtoConverter.apply(service.create(fromDtoConverter.apply(e)));
            return dtoToReturn;
        }
        catch (ClassCastException ex){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Wrong question type");
        }
    }

    @PostMapping("/batch")
    public Collection<AnswerDto> batchCreate(@RequestBody Collection<AnswerDto> dtos) {
        Collection<AnswerDto> answerDtos = new LinkedList<>();

        LinkedList<Long> submittedAnswerIds = new LinkedList<>();

        try{
            for (AnswerDto dto : dtos) {
                AnswerDto submitted = create(dto);
                answerDtos.add(submitted);

                submittedAnswerIds.add(submitted.getId_answer());
            }
        }
        catch (ResponseStatusException e){
            // If error, rollback answers
            for (Long id : submittedAnswerIds) {
                service.deleteById(id);
            }

            if (e.getStatus() == HttpStatus.BAD_REQUEST || e.getStatus() == HttpStatus.FORBIDDEN) {
                answerDtos.clear();
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getReason());
            }
        }

        return answerDtos;
    }

    @GetMapping("/question/{idQuestion}")
    public Collection<AnswerDto> readAllQuestion(
            @PathVariable("idQuestion") Optional<Long> idQuestion
    ) {
        if (idQuestion.isPresent()){
            return toDtoConverterCollection.apply(((AnswerService)service).getAnswersByQuestionId(idQuestion.get()));
        }
        else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid request");
        }
    }

}