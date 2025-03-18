package cz.cvut.fit.tjv.vlcekm15.survey.api;

import cz.cvut.fit.tjv.vlcekm15.survey.api.model.Answer.*;
import cz.cvut.fit.tjv.vlcekm15.survey.api.model.Compass.CompassDto;
import cz.cvut.fit.tjv.vlcekm15.survey.business.AnswerService;
import cz.cvut.fit.tjv.vlcekm15.survey.business.QuestionService;
import cz.cvut.fit.tjv.vlcekm15.survey.business.RespondentService;
import cz.cvut.fit.tjv.vlcekm15.survey.business.SurveyService;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Answer;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Question;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Respondent;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Survey;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Optional;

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

        fromDtoConverter = new AnswerFromDtoConverter(service);
        toDtoConverter = new AnswerToDtoConverter();
        toDtoConverterCollection = new AnswerToDtoConverterCollection();
        fromDtoConverterCollection = new AnswerFromDtoConverterCollection(service);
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
        Respondent respondent = respondentService.readById(e.getRespondent_id()).get();
        Question question = questionService.readById(e.getQuestion_id()).get();

        Survey survey = question.getSurvey();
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

        for (AnswerDto dto : dtos) {
            answerDtos.add(create(dto));
        }

        return answerDtos;
    }

    @GetMapping("/survey/{survey_id}/compass")
    public CompassDto readSurveyCompass(@PathVariable Long survey_id) {
        CompassDto dto = new CompassDto();

        // First check if the survey exists
        Optional<Survey> surveyOptional = surveyService.readById(survey_id);
        if (surveyOptional.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Survey not found");
        }
        Survey survey = surveyOptional.get();

        // Check if the survey is closed
        if (!survey.isClosed()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "This survey is currently opened and cannot be evaluated");
        }

        // Count respondents filled
        int respondentsFilled = respondentService.countUniqueRespondentsFilledSurvey(survey_id);

        // Count respondents
        int respondentsTotal = respondentService.countAllBySurveyId(survey_id);

        // Calculate points

        // Count cohesion


        return dto;
    }

}