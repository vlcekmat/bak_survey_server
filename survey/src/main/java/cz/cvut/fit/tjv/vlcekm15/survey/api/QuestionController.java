package cz.cvut.fit.tjv.vlcekm15.survey.api;

import cz.cvut.fit.tjv.vlcekm15.survey.api.model.Question.*;
import cz.cvut.fit.tjv.vlcekm15.survey.business.QuestionService;
import cz.cvut.fit.tjv.vlcekm15.survey.business.SurveyService;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Question;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.Optional;

@RestController
@RequestMapping("/question")
public class QuestionController extends AbstractCrudController<Question, QuestionDto, Long>{
    private final SurveyService surveyService;
    public QuestionController(QuestionService service, SurveyService surveyService) {
        super(service);

        this.surveyService = surveyService;

        fromDtoConverter = new QuestionFromDtoConverter(this.surveyService);
        toDtoConverter = new QuestionToDtoConverter();
        toDtoConverterCollection = new QuestionToDtoConverterCollection();
        fromDtoConverterCollection = new QuestionFromDtoConverterCollection(this.surveyService);
    }

    @GetMapping("/survey")
    public Collection<QuestionDto> readAllSurvey(
            @RequestParam Optional<Long> idSurvey
    ) {
        if (idSurvey.isPresent()){
            return toDtoConverterCollection.apply(((QuestionService)service).getQuestionsBySurveyId(idSurvey.get()));
        }
        else {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid request");
        }
    }
}