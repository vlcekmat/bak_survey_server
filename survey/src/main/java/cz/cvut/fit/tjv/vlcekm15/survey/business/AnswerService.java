package cz.cvut.fit.tjv.vlcekm15.survey.business;

import cz.cvut.fit.tjv.vlcekm15.survey.dao.AnswerRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.dao.CrudRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Answer;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Question;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Respondent;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Optional;

@Service
public class AnswerService extends AbstractCrudService<Answer, Long>{

    private final QuestionService questionService;
    protected AnswerService(AnswerRepository repository, QuestionService questionService) {
        super(repository);
        this.questionService = questionService;
    }

    public Optional<Question> getQuestionById(Long id){
        return questionService.readById(id);
    }

    public Collection<Answer> getAnswersByRespondentId(String respondent_id){
        return ((AnswerRepository)repository).findAllByRespondent(respondent_id);
    }

    public Collection<Answer> getAnswersByQuestionId(Long question_id){
        return ((AnswerRepository)repository).findAllByQuestion(question_id);
    }

}
