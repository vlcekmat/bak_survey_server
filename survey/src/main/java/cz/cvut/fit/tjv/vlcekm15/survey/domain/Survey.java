package cz.cvut.fit.tjv.vlcekm15.survey.domain;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Survey implements DomainEntity<Long> {

    public Survey(Long id_survey, String name, String introText, String xAxisLabel, String yAxisLabel) {
        this.id_survey = id_survey;
        this.name = name;
        this.IntroText = introText;
        this.xAxisLabel = xAxisLabel;
        this.yAxisLabel = yAxisLabel;
    }

    @Id
    @GeneratedValue
    private Long id_survey;

    private String name;

    private Boolean closed = true;

    @Column(nullable = true, length = 3000)
    private String IntroText;

    private String xAxisLabel = "Osa X";

    private String yAxisLabel = "Osa Y";

    // TODO: Make it a list, we need to know the order of questions
    @OneToMany(mappedBy = "survey")
    private final Set<Question> questions = new HashSet<>();

    public Survey() {

    }

    public Long getId_survey() {
        return id_survey;
    }

    public Boolean isClosed(){
        return closed;
    }

    public Boolean isOpen(){
        return !closed;
    }

    public void close(){
        closed = true;
    }

    public void open(){
        closed = false;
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

    public String getIntroText() {
        return IntroText;
    }

    public void setIntroText(String introText) {
        this.IntroText = introText;
    }

    public void setClosed(Boolean closed) {
        this.closed = closed;
    }

    public Set<Question> getQuestions() {
        return questions;
    }

    public void addQuestion(Question question){
        questions.add(question);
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

    @Override
    public Long getId() {
        return id_survey;
    }

    @Override
    public void setId(Long newId) {
        this.id_survey = newId;
    }
}
