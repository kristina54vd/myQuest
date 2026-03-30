package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Question implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private String text;
    private List<Answer> answers;
    private Boolean isGodFinish;

    public Question() {
        this.answers = new ArrayList<>();
        this.isGodFinish = false;
    }

    public Question(Long id, String text) {
        this();
        this.id = id;
        this.text = text;
    }

    public Question(Long id, String text, Boolean isGodFinish) {
        this(id, text);
        this.isGodFinish = isGodFinish;
    }

    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public List<Answer> getAnswers() {
        return answers;
    }

    public void setAnswers(List<Answer> answers) {
        this.answers = answers;
    }

    public Boolean getIsGodFinish() {
        return isGodFinish;
    }

    public void setIsGodFinish(Boolean isGodFinish) {
        this.isGodFinish = isGodFinish;
    }

    public void addAnswer(Answer answer) {
        answers.add(answer);
    }

    public Answer getAnswerById(Long id) {
        for (Answer answer : answers) {
            if (answer.getId().equals(id)) {
                return answer;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "Question{id=" + id + ", text='" + text + "', answersCount=" + answers.size() + "}";
    }
}
