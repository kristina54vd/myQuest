package service;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import model.Answer;
import model.Question;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GameService implements Serializable {
    private Map<Long, Question> questionsMap;
    private Map<Long, Answer> answersMap;
    private String gameTitle;
    private int totalQuestions;

    public GameService() {
        questionsMap = new HashMap<>();
        answersMap = new HashMap<>();
        loadFromJson();
    }

    private void loadFromJson() {
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream("game-data.json"); Reader reader = new InputStreamReader(inputStream)) {

            Gson gson = new Gson();
            JsonObject jsonObject = gson.fromJson(reader, JsonObject.class);

            gameTitle = jsonObject.get("gameTitle").getAsString();
            totalQuestions = jsonObject.get("totalQuestions").getAsInt();

            Type listType = new TypeToken<List<Question>>() {
            }.getType();
            List<Question> questions = gson.fromJson(jsonObject.get("questions"), listType);

            for (Question q : questions) {
                questionsMap.put(q.getId(), q);
                for (Answer a : q.getAnswers()) {
                    answersMap.put(a.getId(), a);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            loadDefaultData();
        }
    }

    private void loadDefaultData() {
        gameTitle = "🏴‍☠️ ПИРАТСКИЙ КВЕСТ 🏴‍☠️";
        totalQuestions = 4;

        Question q1 = new Question(1L, "Ты просыпаешься от громких звуков на палубе...");
        q1.addAnswer(new Answer(11L, "Начать одеваться", true, 2L, "✅ Ты проснулся!"));
        q1.addAnswer(new Answer(12L, "Продолжить спать", false, 1L, "❌ Капитан выгнал тебя!"));
        questionsMap.put(1L, q1);

        Question q2 = new Question(2L, "Проснувшись, ты понял, что тебе уже 40...");
        q2.addAnswer(new Answer(21L, "Все таки спать", false, 1L, "❌ Ты так и не смог стать великим пиратом!"));
        q2.addAnswer(new Answer(22L, "Перебороть себя!", true, 3L, "✅ Ты отправился в путешествие!"));
        questionsMap.put(2L, q2);

        Question q3 = new Question(3L, "На вас нападает стая огромных лемуров...");
        q3.addAnswer(new Answer(31L, "Жестоко сражаться", false, 1L, "❌ Ты погиб!"));
        q3.addAnswer(new Answer(32L, "Притвориться мертвым", true, 4L, "✅ Лемуры отступили!"));
        questionsMap.put(3L, q3);

        Question q4 = new Question(4L, "Ты замечаешь пещеру отмеченную на карте", true);
        q4.addAnswer(new Answer(41L, "Зайти в пещеру", true, 0L, "🎉 ПОБЕДА!"));
        q4.addAnswer(new Answer(42L, "Уплыть домой", false, 1L, "❌ Ты остался бедным!"));
        questionsMap.put(4L, q4);
    }

    public Question getQuestion(Long id) {
        return questionsMap.get(id);
    }

    public Answer getAnswer(Long id) {
        return answersMap.get(id);
    }

    public boolean isCorrect(Long questionId, Long answerId) {
        Answer answer = getAnswer(answerId);
        return answer != null && answer.isCorrect();
    }

    public Long getNextQuestionId(Long questionId, Long answerId) {
        Answer answer = getAnswer(answerId);
        return answer != null ? answer.getNextId() : 1L;
    }

    public String getMessage(Long answerId) {
        Answer answer = getAnswer(answerId);
        return answer != null ? answer.getMessage() : "";
    }

    public boolean isGodFinish(Long questionId) {
        Question q = getQuestion(questionId);
        return q != null && q.getIsGodFinish();
    }

    public String getGameTitle() {
        return gameTitle;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }
}