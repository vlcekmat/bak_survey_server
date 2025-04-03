package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Question;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;

import org.springframework.web.server.ResponseStatusException;

import cz.cvut.fit.tjv.vlcekm15.survey.business.SurveyService;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Axis;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Question;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.QuestionMultipleChoice;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.QuestionOpenText;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Survey;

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
            Question question;

            switch (questionDto.getQuestionType()) {
                case "OpenText" -> question = new QuestionOpenText();
                case "MultipleChoice" -> {
                    question = new QuestionMultipleChoice();
                    QuestionMultipleChoice mcQuestion = (QuestionMultipleChoice) question;
                    mcQuestion.setAxis(
                            Objects.equals(questionDto.getAxis().toLowerCase(), "x") ? Axis.X : Axis.Y
                    );
                    mcQuestion.setValueMultiplier(questionDto.getValue_multiplier());
                    mcQuestion.setChoices(questionDto.getChoices());
                }
                default -> throw new ResponseStatusException(org.springframework.http.HttpStatus.BAD_REQUEST, "Invalid question type");
            }

            question.setId_question(questionDto.getId_question());
            question.setText(questionDto.getText());
            question.setRequired(questionDto.isRequired());
            question.setSurvey(survey.get());
            question.setQuestionOrder(questionDto.getQuestionOrder());
            return question;
        }
        else {
            throw new ResponseStatusException(org.springframework.http.HttpStatus.BAD_REQUEST, "Survey does not exist");
        }
    }
}
