package cz.cvut.fit.tjv.vlcekm15.survey.api;

import cz.cvut.fit.tjv.vlcekm15.survey.api.model.Question.QuestionCollectionIdentity;
import cz.cvut.fit.tjv.vlcekm15.survey.api.model.Question.QuestionIdentity;
import cz.cvut.fit.tjv.vlcekm15.survey.business.QuestionService;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Question;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/question")
public class QuestionController extends AbstractCrudController<Question, Question, Long>{
    public QuestionController(QuestionService service) {
        super(service);
        fromDtoConverter = new QuestionIdentity();
        toDtoConverter = new QuestionIdentity();
        toDtoConverterCollection = new QuestionCollectionIdentity();
        fromDtoConverterCollection = new QuestionCollectionIdentity();
    }
}