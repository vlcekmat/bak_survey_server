package cz.cvut.fit.tjv.vlcekm15.survey.api;

import cz.cvut.fit.tjv.vlcekm15.survey.api.model.Respondent.*;
import cz.cvut.fit.tjv.vlcekm15.survey.business.RespondentService;
import cz.cvut.fit.tjv.vlcekm15.survey.business.SurveyService;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Respondent;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Survey;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.HashSet;
import java.util.Optional;

@RestController
@RequestMapping("/respondent")
public class RespondentController extends AbstractCrudController<Respondent, RespondentDto, String>{
    RespondentService service;
    SurveyService surveyService;

    public RespondentController(RespondentService service, SurveyService surveyService) {
        super(service);
        this.service = service;
        this.surveyService = surveyService;
        fromDtoConverter = new RespondentFromDtoConverter(surveyService);
        toDtoConverter = new RespondentToDtoConverter();
        toDtoConverterCollection = new RespondentToDtoConverterCollection();
        fromDtoConverterCollection = new RespondentFromDtoConverterCollection(surveyService);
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
}

