package cz.cvut.fit.tjv.vlcekm15.survey.api.model.Compass;

public class AnswerPointDto {
    public AnswerPointDto(String color, float x, float y) {
        this.color = color;
        this.x = x;
        this.y = y;
    }

    public AnswerPointDto() {}

    private String color;
    private float x;
    private float y;

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public float getX() {
        return x;
    }

    public void setX(float x) {
        this.x = x;
    }

    public float getY() {
        return y;
    }

    public void setY(float y) {
        this.y = y;
    }
}
