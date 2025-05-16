package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Compass;

import java.util.Collection;

public class CompassDto {
    public CompassDto(int num_of_respondents, int num_of_answers, Collection<AnswerPointDto> answer_points, AnswerPointDto average_point, float cohesion, float max_x_raw, float max_y_raw) {
        this.num_of_respondents = num_of_respondents;
        this.num_of_filled_respondents = num_of_answers;
        this.answer_points = answer_points;
        this.average_point = average_point;
        this.cohesion = cohesion;
        this.max_x_raw = max_x_raw;
        this.max_y_raw = max_y_raw;
    }

    public CompassDto() {}

    private int num_of_respondents;
    private int num_of_filled_respondents;
    private Collection<AnswerPointDto> answer_points;
    private AnswerPointDto average_point;
    private float cohesion;
    private float max_x_raw;
    private float max_y_raw;

    public int getNum_of_respondents() {
        return num_of_respondents;
    }

    public void setNum_of_respondents(int num_of_respondents) {
        this.num_of_respondents = num_of_respondents;
    }

    public int getNum_of_answers() {
        return num_of_filled_respondents;
    }

    public void setNum_of_answers(int num_of_answers) {
        this.num_of_filled_respondents = num_of_answers;
    }

    public Collection<AnswerPointDto> getAnswer_points() {
        return answer_points;
    }

    public void setAnswer_points(Collection<AnswerPointDto> answer_points) {
        this.answer_points = answer_points;
    }

    public AnswerPointDto getAverage_point() {
        return average_point;
    }

    public void setAverage_point(AnswerPointDto average_point) {
        this.average_point = average_point;
    }

    public float getCohesion() {
        return cohesion;
    }

    public void setCohesion(float cohesion) {
        this.cohesion = cohesion;
    }

    public float getMax_x_raw() {
        return max_x_raw;
    }

    public void setMax_x_raw(float max_x_raw) {
        this.max_x_raw = max_x_raw;
    }

    public float getMax_y_raw() {
        return max_y_raw;
    }

    public void setMax_y_raw(float max_y_raw) {
        this.max_y_raw = max_y_raw;
    }
}
