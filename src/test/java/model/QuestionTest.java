package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Тесты для сущности Question")
class QuestionTest {

    private Question question;

    @BeforeEach
    void setUp() {
        question = new Question();
    }

    @Test
    @DisplayName("Тест: Создание вопроса через конструктор с ID и текстом")
    void testConstructorWithIdAndText() {
        // given
        Long id = 1L;
        String text = "Ты просыпаешься...";

        // when
        Question question = new Question(id, text);

        // then
        assertEquals(id, question.getId());
        assertEquals(text, question.getText());
        assertFalse(question.getIsGodFinish());
        assertNotNull(question.getAnswers());
        assertTrue(question.getAnswers().isEmpty());
    }

    @Test
    @DisplayName("Тест: Создание вопроса через конструктор с ID, текстом и флагом финала")
    void testConstructorWithAllParameters() {
        // given
        Long id = 4L;
        String text = "Финальный вопрос";
        Boolean isGodFinish = true;

        // when
        Question question = new Question(id, text, isGodFinish);

        // then
        assertEquals(id, question.getId());
        assertEquals(text, question.getText());
        assertTrue(question.getIsGodFinish());
    }

    @Test
    @DisplayName("Тест: Добавление ответа к вопросу")
    void testAddAnswer() {
        // given
        Answer answer1 = new Answer(11L, "Ответ 1", true, 2L, "Сообщение 1");
        Answer answer2 = new Answer(12L, "Ответ 2", false, 1L, "Сообщение 2");

        // when
        question.addAnswer(answer1);
        question.addAnswer(answer2);

        // then
        assertEquals(2, question.getAnswers().size());
        assertEquals(answer1, question.getAnswers().get(0));
        assertEquals(answer2, question.getAnswers().get(1));
    }

    @Test
    @DisplayName("Тест: Получение ответа по ID")
    void testGetAnswerById() {
        // given
        Answer answer1 = new Answer(11L, "Ответ 1", true, 2L, "Сообщение 1");
        Answer answer2 = new Answer(12L, "Ответ 2", false, 1L, "Сообщение 2");
        question.addAnswer(answer1);
        question.addAnswer(answer2);

        // when
        Answer found = question.getAnswerById(11L);
        Answer notFound = question.getAnswerById(99L);

        // then
        assertNotNull(found);
        assertEquals("Ответ 1", found.getText());
        assertNull(notFound);
    }

    @Test
    @DisplayName("Тест: Сеттеры и геттеры")
    void testSettersAndGetters() {
        // given
        Long id = 3L;
        String text = "Тестовый вопрос";
        List<Answer> answers = new ArrayList<>();
        Boolean isGodFinish = false;

        // when
        question.setId(id);
        question.setText(text);
        question.setAnswers(answers);
        question.setIsGodFinish(isGodFinish);

        // then
        assertEquals(id, question.getId());
        assertEquals(text, question.getText());
        assertEquals(answers, question.getAnswers());
        assertEquals(isGodFinish, question.getIsGodFinish());
    }

    @Test
    @DisplayName("Тест: toString() метод")
    void testToString() {
        // given
        question.setId(1L);
        question.setText("Тестовый вопрос");
        question.addAnswer(new Answer(11L, "Ответ 1", true, 2L, "msg"));
        question.addAnswer(new Answer(12L, "Ответ 2", false, 1L, "msg"));

        // when
        String result = question.toString();

        // then
        assertTrue(result.contains("1"));
        assertTrue(result.contains("Тестовый вопрос"));
        assertTrue(result.contains("2")); // answersCount
    }

    @Test
    @DisplayName("Тест: Инициализация списка ответов в конструкторе")
    void testAnswersInitializedInConstructor() {
        // when
        Question newQuestion = new Question();

        // then
        assertNotNull(newQuestion.getAnswers());
        assertTrue(newQuestion.getAnswers().isEmpty());
        assertFalse(newQuestion.getIsGodFinish());
    }
}