package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Respondent;

import cz.cvut.fit.tjv.vlcekm15.survey.business.SurveyService;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Respondent;
import cz.cvut.fit.tjv.vlcekm15.survey.domain.Survey;

import java.util.Optional;
import java.util.function.Function;

public class RespondentFromDtoConverter implements Function<RespondentDto, Respondent> {
    public RespondentFromDtoConverter(SurveyService surveyService){
        super();
        this.surveyService = surveyService;
    }

    private SurveyService surveyService;

    @Override
    public Respondent apply(RespondentDto respondentDto) {
        Optional<Survey> foundSurvey = surveyService.readById(respondentDto.getId_survey());
        if (foundSurvey.isEmpty()) {
            throw new IllegalArgumentException("Survey with id " + respondentDto.getId_survey() + " not found.");
        }

        Respondent newRespondent = new Respondent(
                respondentDto.getId_respondent(),
                respondentDto.getLogin_code(),
                respondentDto.getPassword_code(),
                foundSurvey.get(),
                respondentDto.getGender()
                );
        newRespondent.setId_respondent(respondentDto.getId_respondent());
        return newRespondent;
    }
}
