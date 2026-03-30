package model;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Тесты для сущности Answer")
class AnswerTest {

    private Answer answer;

    @BeforeEach
    void setUp() {
        answer = new Answer();
    }

    @Test
    @DisplayName("Тест: Создание ответа с параметрами через конструктор")
    void testConstructorWithParameters() {
        // given
        Long id = 11L;
        String text = "Начать одеваться";
        boolean isCorrect = true;
        Long nextId = 2L;
        String message = "✅ Ты проснулся!";

        // when
        Answer answer = new Answer(id, text, isCorrect, nextId, message);

        // then
        assertEquals(id, answer.getId());
        assertEquals(text, answer.getText());
        assertTrue(answer.isCorrect());
        assertEquals(nextId, answer.getNextId());
        assertEquals(message, answer.getMessage());
    }

    @Test
    @DisplayName("Тест: Геттеры и сеттеры")
    void testGettersAndSetters() {
        // given
        Long id = 21L;
        String text = "Перебороть себя";
        boolean isCorrect = true;
        Long nextId = 3L;
        String message = "✅ Отличное решение!";

        // when
        answer.setId(id);
        answer.setText(text);
        answer.setCorrect(isCorrect);
        answer.setNextId(nextId);
        answer.setMessage(message);

        // then
        assertEquals(id, answer.getId());
        assertEquals(text, answer.getText());
        assertTrue(answer.isCorrect());
        assertEquals(nextId, answer.getNextId());
        assertEquals(message, answer.getMessage());
    }

    @Test
    @DisplayName("Тест: toString() метод")
    void testToString() {
        // given
        answer.setId(11L);
        answer.setText("Тестовый ответ");
        answer.setCorrect(true);

        // when
        String result = answer.toString();

        // then
        assertTrue(result.contains("11"));
        assertTrue(result.contains("Тестовый ответ"));
        assertTrue(result.contains("true"));
    }
}