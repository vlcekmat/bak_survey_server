package cz.cvut.fit.tjv.vlcekm15.survey.business;

import cz.cvut.fit.tjv.vlcekm15.survey.dao.CrudRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Survey;
import org.springframework.stereotype.Service;

@Service
public class SurveyService extends AbstractCrudService<Survey, Long>{
    protected SurveyService(CrudRepository<Survey, Long> repository, QuestionService questionService, RespondentService respondentService) {
        super(repository);
        this.questionService = questionService;
        this.respondentService = respondentService;
    }

    private QuestionService questionService;
    private RespondentService respondentService;

    @Override
    public void deleteById(Long id) {
        Survey survey = readById(id).orElseThrow(() -> new EntityStateException("Survey not found"));

        for (var respondent : respondentService.readAllBySurvey(survey.getId())) {
            respondentService.deleteById(respondent.getId());
        }


        for (var question : survey.getQuestions()) {
            questionService.deleteById(question.getId());
        }

        super.deleteById(id);
    }
}
