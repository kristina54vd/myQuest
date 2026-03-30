package model;

import java.io.Serializable;

public class Answer implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long id;
    private String text;
    private boolean isCorrect;
    private Long nextId;
    private String message;

    public Answer() {
    }

    public Answer(Long id, String text, boolean isCorrect, Long nextId, String message) {
        this.id = id;
        this.text = text;
        this.isCorrect = isCorrect;
        this.nextId = nextId;
        this.message = message;
    }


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

    public boolean isCorrect() {
        return isCorrect;
    }

    public void setCorrect(boolean correct) {
        isCorrect = correct;
    }

    public Long getNextId() {
        return nextId;
    }

    public void setNextId(Long nextId) {
        this.nextId = nextId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "Answer{id=" + id + ", text='" + text + "', isCorrect=" + isCorrect + "}";
    }
}
