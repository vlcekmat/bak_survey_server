package cz.cvut.fit.tjv.vlcekm15.survey.api;

import cz.cvut.fit.tjv.vlcekm15.survey.api.model.Survey.*;
import cz.cvut.fit.tjv.vlcekm15.survey.business.QuestionService;
import cz.cvut.fit.tjv.vlcekm15.survey.business.RespondentService;
import cz.cvut.fit.tjv.vlcekm15.survey.business.SurveyService;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.AccessPair;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Respondent;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Survey;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;

@RestController
@RequestMapping("/survey")
public class SurveyController extends AbstractCrudController<Survey, SurveyDto, Long> {
    private final QuestionService questionService;
    private final RespondentService respondentService;
    public SurveyController(SurveyService service, QuestionService questionService, RespondentService respondentService) {
        super(service);

        this.questionService = questionService;
        this.respondentService = respondentService;

        fromDtoConverter = new SurveyFromDtoConverter(this.questionService);
        toDtoConverter = new SurveyToDtoConverter();
        toDtoConverterCollection = new SurveyToDtoConverterCollection();
        fromDtoConverterCollection = new SurveyFromDtoConverterCollection(this.questionService);
    }

    @PostMapping("{id}/access/validate")
    public boolean validateAccessPair(@RequestBody AccessPair accessPair, @PathVariable Long id) {
        Survey survey = service.readById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Survey not found"));
        Collection<Respondent> respondents = respondentService.readAllBySurvey(survey.getId_survey());

        for (Respondent respondent : respondents) {
            if (respondent.getLogin_code().equals(accessPair.getLoginCode()) && respondent.getPassword_code().equals(accessPair.getPasswordCode())) {
                return true;
            }
        }

        return false;
    }

    @PostMapping("{id}/duplicate")
    public SurveyDto duplicate (@PathVariable Long id) {
        Survey survey = service.readById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Survey not found"));
        Survey duplicatedSurvey = ((SurveyService)service).duplicateSurvey(survey);
        return toDtoConverter.apply(duplicatedSurvey);
    }

    @GetMapping("/TEST")
    public void debugTest() {
        System.out.println("TEST");
    }
}
