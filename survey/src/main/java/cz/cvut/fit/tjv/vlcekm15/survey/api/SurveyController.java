package cz.cvut.fit.tjv.vlcekm15.survey.api;

import cz.cvut.fit.tjv.vlcekm15.survey.api.model.Survey.*;
import cz.cvut.fit.tjv.vlcekm15.survey.business.QuestionService;
import cz.cvut.fit.tjv.vlcekm15.survey.business.SurveyService;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Survey;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/survey")
public class SurveyController extends AbstractCrudController<Survey, SurveyDto, Long> {
    private final QuestionService questionService;
    public SurveyController(SurveyService service, QuestionService questionService) {
        super(service);

        this.questionService = questionService;

        fromDtoConverter = new SurveyFromDtoConverter(this.questionService);
        toDtoConverter = new SurveyToDtoConverter();
        toDtoConverterCollection = new SurveyToDtoConverterCollection();
        fromDtoConverterCollection = new SurveyFromDtoConverterCollection(this.questionService);
    }
}
