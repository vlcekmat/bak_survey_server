package cz.cvut.fit.tjv.vlcekm15.survey.api;

import cz.cvut.fit.tjv.vlcekm15.survey.api.model.Compass.AnswerPointDto;
import cz.cvut.fit.tjv.vlcekm15.survey.api.model.Compass.CompassDto;
import cz.cvut.fit.tjv.vlcekm15.survey.api.model.Respondent.*;
import cz.cvut.fit.tjv.vlcekm15.survey.business.AnswerService;
import cz.cvut.fit.tjv.vlcekm15.survey.business.RespondentService;
import cz.cvut.fit.tjv.vlcekm15.survey.business.SurveyService;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.HashSet;
import java.util.Optional;

@RestController
@RequestMapping("/respondent")
public class RespondentController extends AbstractCrudController<Respondent, RespondentDto, String>{
    private final AnswerService answerService;
    RespondentService service;
    SurveyService surveyService;

    public RespondentController(RespondentService service, SurveyService surveyService, AnswerService answerService) {
        super(service);
        this.service = service;
        this.surveyService = surveyService;
        fromDtoConverter = new RespondentFromDtoConverter(surveyService);
        toDtoConverter = new RespondentToDtoConverter();
        toDtoConverterCollection = new RespondentToDtoConverterCollection();
        fromDtoConverterCollection = new RespondentFromDtoConverterCollection(surveyService);
        this.answerService = answerService;
    }

    @PostMapping("/survey")
    public Collection<RespondentDto> createSurveyGroup (
            @RequestParam Long idSurvey,
            @RequestBody GeneratedRespondentPayload payload
    ) {
        Optional<Survey> survey = surveyService.readById(idSurvey);
        if (survey.isEmpty()) {
            throw new ResponseStatusException(
                    org.springframework.http.HttpStatus.BAD_REQUEST,
                    "Survey with id " + idSurvey + " does not exist");
        }

        Collection<Respondent> result = this.service.createGeneratedGroup(payload.getRespondentNumber(), survey.get());
        return toDtoConverterCollection.apply(result);
    }

    @PostMapping("/gender")
    public RespondentDto setGender(
            @RequestParam String idRespondent,
            @RequestBody RespondentDto respondentDto
    ) {
        Optional<Respondent> respondent = service.readById(idRespondent);
        if (respondent.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Respondent not found");
        }
        Respondent r = respondent.get();
        r.setGender(respondentDto.getGender());
        return toDtoConverter.apply(service.update(r));
    }

    @GetMapping("/survey/{idSurvey}")
    public Collection<RespondentDto> readAllSurvey(@PathVariable("idSurvey") Long idSurvey) {
        Optional<Survey> survey = surveyService.readById(idSurvey);
        if (survey.isEmpty()) {
            throw new ResponseStatusException(
                    org.springframework.http.HttpStatus.BAD_REQUEST,
                    "Survey with id " + idSurvey + " does not exist");
        }

        return toDtoConverterCollection.apply(
                service.readAllBySurvey(idSurvey)
        );
    }

    @GetMapping("/{id}/finishedSurvey")
    public Boolean checkIfRespondentFinishedSurvey(@PathVariable String id) {
        return service.checkIfRespondentFinishedSurvey(id);
    }

    @GetMapping("/survey/{survey_id}/{login_code}")
    public RespondentDto readByLoginCodeAndSurveyId(
            @PathVariable String login_code,
            @PathVariable Long survey_id
    ) {
        Optional<Respondent> respondent = service.readOneByLoginCodeAndSurveyid(login_code, survey_id);
        if (respondent.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Respondent not found");
        }
        return toDtoConverter.apply(respondent.get());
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
        /*if (!survey.isClosed()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "This survey is currently opened and cannot be evaluated");
        }*/

        // Count respondents filled
        int respondentsFilled = service.countUniqueRespondentsFilledSurvey(survey_id);
        dto.setNum_of_answers(respondentsFilled);

        // Count respondents
        int respondentsTotal = service.countAllBySurveyId(survey_id);
        dto.setNum_of_respondents(respondentsTotal);

        // Count max x and y raw
        float max_x_raw = 0;
        float max_y_raw = 0;

        Collection<Question> questions = survey.getQuestions();
        for (Question question : questions) {
            if (question.getClass().getSimpleName().equals("QuestionMultipleChoice")) {
                QuestionMultipleChoice questionMultipleChoice = (QuestionMultipleChoice) question;
                if (questionMultipleChoice.getAxis().equals(Axis.X)) {

                    if (questionMultipleChoice.getValueMultiplier() < 0) {
                        max_x_raw += Math.abs(questionMultipleChoice.getValueMultiplier());
                    }
                    else {
                        max_x_raw += questionMultipleChoice.getValueMultiplier();
                    }
                } else if (questionMultipleChoice.getAxis().equals(Axis.Y)) {
                    if (questionMultipleChoice.getValueMultiplier() < 0) {
                        max_y_raw += Math.abs(questionMultipleChoice.getValueMultiplier());
                    }
                    else {
                        max_y_raw += questionMultipleChoice.getValueMultiplier();
                    }
                }
            }
        }

        dto.setMax_x_raw(max_x_raw);
        dto.setMax_y_raw(max_y_raw);

        // Create point representations
        Collection<Respondent> respondents = service.readAllBySurvey(survey_id);
        if (respondents.isEmpty()) {
            return dto;
        }
        for (Respondent respondent : respondents) {
            AnswerPointDto point = new AnswerPointDto();

            // Sum all answers' values multiplied by the question multipliers
            // Only MultipleChoice questions are considered
            Collection<Answer> answers = answerService.getAnswersByRespondentId(respondent.getId_respondent());

            // Skip respondents with no answers
            if (answers.isEmpty()) {
                continue;
            }

            float xAccumulator = 0;
            float yAccumulator = 0;
            for (Answer answer : answers) {
                Question question = answer.getQuestion();
                if (question.getClass().getSimpleName().equals("QuestionMultipleChoice")) {
                    QuestionMultipleChoice questionMultipleChoice = (QuestionMultipleChoice) question;
                    AnswerFloat answerFloat = (AnswerFloat) answer;

                    xAccumulator +=
                             questionMultipleChoice.getAxis().equals(Axis.X)
                                     ? questionMultipleChoice.getValueMultiplier() * answerFloat.getAnswer_float()
                                     : 0;
                    yAccumulator +=
                            questionMultipleChoice.getAxis().equals(Axis.Y)
                                    ? questionMultipleChoice.getValueMultiplier() * answerFloat.getAnswer_float()
                                    : 0;
                }
            }

            point.setX(xAccumulator);
            point.setY(yAccumulator);

            switch (respondent.getGender()){
                case "male":
                    point.setColor("blue");
                    break;
                case "female":
                    point.setColor("red");
                    break;
                default:
                    break;
            }

            if (dto.getAnswer_points() == null) {
                dto.setAnswer_points(new HashSet<>());
            }
            dto.getAnswer_points().add(point);
        }

        if (dto.getAnswer_points() == null) {
            dto.setAnswer_points(new HashSet<>());
        }

        // Create average point representation
        AnswerPointDto averagePoint = new AnswerPointDto();
        for (AnswerPointDto point : dto.getAnswer_points()) {
            averagePoint.setX(averagePoint.getX() + point.getX());
            averagePoint.setY(averagePoint.getY() + point.getY());
        }
        averagePoint.setX(averagePoint.getX() / dto.getAnswer_points().size());
        averagePoint.setY(averagePoint.getY() / dto.getAnswer_points().size());
        dto.setAverage_point(averagePoint);
        // TODO: make this customizable
        averagePoint.setColor("green");

        // Count cohesion
        float cohesion = 0;

        for (AnswerPointDto point : dto.getAnswer_points()) {
            cohesion += (float) Math.sqrt(
                    Math.pow(point.getX() - averagePoint.getX(), 2) +
                    Math.pow(point.getY() - averagePoint.getY(), 2)
            );
        }

        cohesion = cohesion / dto.getAnswer_points().size();
        dto.setCohesion(cohesion);

        return dto;
    }
}

