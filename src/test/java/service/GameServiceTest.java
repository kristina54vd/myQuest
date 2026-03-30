package service;

import model.Answer;
import model.Question;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Тесты для GameService")
class GameServiceTest {

    private GameService gameService;

    @BeforeEach
    void setUp() {
        gameService = new GameService();
    }

    @Test
    @DisplayName("Загрузка метаданных игры")
    void testGameMetadata() {
        assertEquals("🏴‍☠️ ПИРАТСКИЙ КВЕСТ 🏴‍☠️", gameService.getGameTitle());
        assertEquals(4, gameService.getTotalQuestions());
    }

    @Test
    @DisplayName("Получение вопроса по ID - существующий")
    void testGetQuestion_existing() {
        Question question = gameService.getQuestion(1L);

        assertNotNull(question);
        assertEquals(1L, question.getId());
    }

    @Test
    @DisplayName("Получение вопроса по ID - несуществующий")
    void testGetQuestion_nonExisting() {
        Question question = gameService.getQuestion(999L);

        assertNull(question);
    }

    @Test
    @DisplayName("Все 4 вопроса загружаются")
    void testAllQuestionsLoaded() {
        assertNotNull(gameService.getQuestion(1L));
        assertNotNull(gameService.getQuestion(2L));
        assertNotNull(gameService.getQuestion(3L));
        assertNotNull(gameService.getQuestion(4L));
    }

    @Test
    @DisplayName("Получение ответа по ID")
    void testGetAnswer_existing() {
        Answer answer = gameService.getAnswer(11L);

        assertNotNull(answer);
        assertEquals(11L, answer.getId());
    }

    @Test
    @DisplayName("Получение ответа по ID - несуществующий")
    void testGetAnswer_nonExisting() {
        Answer answer = gameService.getAnswer(999L);

        assertNull(answer);
    }


    @Test
    @DisplayName("Переход при правильном ответе ")
    void testNextId_correct_Q1() {
        assertEquals(2L, gameService.getNextQuestionId(1L, 11L));
    }
    // ===== Проверка правильности =====

    @Test
    @DisplayName("isCorrect = true для правильных ответов")
    void testIsCorrect_true() {
        assertTrue(gameService.isCorrect(1L, 11L));
        assertTrue(gameService.isCorrect(2L, 22L));
        assertTrue(gameService.isCorrect(3L, 32L));
        assertTrue(gameService.isCorrect(4L, 41L));
    }

    @Test
    @DisplayName("isCorrect = false для неправильных ответов")
    void testIsCorrect_false() {
        assertFalse(gameService.isCorrect(1L, 12L));
        assertFalse(gameService.isCorrect(2L, 21L));
        assertFalse(gameService.isCorrect(3L, 31L));
        assertFalse(gameService.isCorrect(4L, 42L));
    }

    @Test
    @DisplayName("isCorrect = false для несуществующего ответа")
    void testIsCorrect_nonExisting() {
        assertFalse(gameService.isCorrect(1L, 999L));
    }

    @Test
    @DisplayName("Сообщение правильного ответа 1")
    void testMessage_correct_Q1() {
        String msg = gameService.getMessage(11L);

        assertTrue(msg.contains("✅"));
        assertTrue(msg.contains("проснулся"));
    }

    @Test
    @DisplayName("Сообщение неправильного ответа 1")
    void testMessage_wrong_Q1() {
        String msg = gameService.getMessage(12L);

        assertTrue(msg.contains("❌"));
    }

    @Test
    @DisplayName("Сообщение при смерти (3)")
    void testMessage_death() {
        String msg = gameService.getMessage(31L);

        assertTrue(msg.contains("погиб"));
    }

    @Test
    @DisplayName("Сообщение победы (4)")
    void testMessage_win() {
        String msg = gameService.getMessage(41L);

        assertTrue(msg.contains("🎉"));
        assertTrue(msg.contains("ПОБЕДА"));
        assertTrue(msg.contains("золота"));
    }

    @Test
    @DisplayName("Пустое сообщение для несуществующего ответа")
    void testMessage_empty() {
        assertEquals("", gameService.getMessage(999L));
    }

    @Test
    @DisplayName("isGodFinish = false для обычных вопросов")
    void testIsGodFinish_false() {
        assertFalse(gameService.isGodFinish(1L));
        assertFalse(gameService.isGodFinish(2L));
        assertFalse(gameService.isGodFinish(3L));
    }

    @Test
    @DisplayName("isGodFinish = true для финального вопроса")
    void testIsGodFinish_true() {
        assertTrue(gameService.isGodFinish(4L));
    }

    @Test
    @DisplayName("isGodFinish = false для несуществующего вопроса")
    void testIsGodFinish_nonExisting() {
        assertFalse(gameService.isGodFinish(999L));
    }
}