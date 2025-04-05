package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Question;

import cz.cvut.fit.tjv.vlcekm15.survey.domain.Question;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.QuestionMultipleChoice;

import java.util.function.Function;

public class QuestionToDtoConverter implements Function<Question, QuestionDto> {
    @Override
    public QuestionDto apply(Question question) {
        QuestionDto questionDto = new QuestionDto();
        questionDto.setId_question(question.getId_question());
        questionDto.setText(question.getText());
        questionDto.setRequired(question.isRequired());
        questionDto.setSurvey_id(question.getSurvey().getId_survey());
        questionDto.setQuestionType(question.getQuestionType());
        questionDto.setQuestionOrder(question.getQuestionOrder());

        // Assign specific fields from subclasses
        if (question.getQuestionType().equals("MultipleChoice")) {
            questionDto.setAxis(((QuestionMultipleChoice) question).getAxis().toString());
            questionDto.setValue_multiplier(((QuestionMultipleChoice) question).getValueMultiplier());
            questionDto.setChoices(((QuestionMultipleChoice) question).getChoices());
        }

        return questionDto;
    }
}
