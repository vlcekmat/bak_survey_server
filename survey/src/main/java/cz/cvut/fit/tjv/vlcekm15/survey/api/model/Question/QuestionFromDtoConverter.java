package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Question;

import cz.cvut.fit.tjv.vlcekm15.survey.business.SurveyService;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Question;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Survey;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;
import java.util.function.Function;

public class QuestionFromDtoConverter implements Function<QuestionDto, Question> {

    private final SurveyService surveyService;

    public QuestionFromDtoConverter(SurveyService surveyService){
        super();
        this.surveyService = surveyService;
    }

    @Override
    public Question apply(QuestionDto questionDto) {
        Optional<Survey> survey = surveyService.readById(questionDto.getSurvey_id());

        if (survey.isPresent()){
            Question question = new Question();
            question.setId_question(questionDto.getId_question());
            question.setText(questionDto.getText());
            question.setValue_multiplier(questionDto.getValue_multiplier());
            question.setRequired(questionDto.isRequired());
            question.setSurvey(survey.get());
            return question;
        }
        else {
            throw new ResponseStatusException(org.springframework.http.HttpStatus.BAD_REQUEST, "Survey does not exist");
        }
    }
}
