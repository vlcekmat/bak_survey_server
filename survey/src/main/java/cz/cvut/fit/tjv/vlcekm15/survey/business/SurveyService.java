package cz.cvut.fit.tjv.vlcekm15.survey.business;

import cz.cvut.fit.tjv.vlcekm15.survey.dao.CrudRepository;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Question;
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

    public Survey duplicateSurvey(Survey survey) {
        Survey duplicatedSurvey = new Survey();
        duplicatedSurvey.setName(survey.getName());
        duplicatedSurvey.setClosed(survey.isClosed());
        duplicatedSurvey.setIntroText(survey.getIntroText());
        duplicatedSurvey.setxAxisLabel(survey.getxAxisLabel());
        duplicatedSurvey.setyAxisLabel(survey.getyAxisLabel());

        duplicatedSurvey = create(duplicatedSurvey);

        for (var question : survey.getQuestions()) {
            Question duplicatedQuestion = questionService.duplicateQuestion(question, duplicatedSurvey);
            duplicatedQuestion.setSurvey(duplicatedSurvey);
            duplicatedSurvey.addQuestion(duplicatedQuestion);
        }
        return update(duplicatedSurvey);
    }
}
