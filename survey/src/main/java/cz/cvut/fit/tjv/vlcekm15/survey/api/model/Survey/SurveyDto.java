package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Survey;

import java.util.List;
import java.util.Set;

public class SurveyDto {
    public SurveyDto(Long id_survey, String name, Boolean closed, List<Long> questions, String introText, String xAxisLabel, String yAxisLabel) {
        this.id_survey = id_survey;
        this.name = name;
        this.closed = closed;
        this.questions = questions;
        this.introText = introText;
        this.xAxisLabel = xAxisLabel;
        this.yAxisLabel = yAxisLabel;
    }

    private Long id_survey;
    private String name;
    private Boolean closed;
    private List<Long> questions;
    private String introText;
    private String xAxisLabel;
    private String yAxisLabel;

    public Long getId_survey() {
        return id_survey;
    }

    public void setId_survey(Long id_survey) {
        this.id_survey = id_survey;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Boolean getClosed() {
        return closed;
    }

    public void setClosed(Boolean closed) {
        this.closed = closed;
    }

    public List<Long> getQuestions() {
        return questions;
    }

    public void setQuestions(List<Long> questions) {
        this.questions = questions;
    }

    public String getIntroText() {
        return introText;
    }

    public void setIntroText(String introText) {
        this.introText = introText;
    }

    public String getxAxisLabel() {
        return xAxisLabel;
    }

    public void setxAxisLabel(String xAxisLabel) {
        this.xAxisLabel = xAxisLabel;
    }

    public String getyAxisLabel() {
        return yAxisLabel;
    }

    public void setyAxisLabel(String yAxisLabel) {
        this.yAxisLabel = yAxisLabel;
    }
}
