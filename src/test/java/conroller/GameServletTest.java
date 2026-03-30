package conroller;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import model.Answer;
import model.Question;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import service.GameService;

class GameServletTest {
    private GameServlet servlet;
    private GameService gameData;

    GameServletTest() {
    }

    @BeforeEach
    void setUp() {
        this.servlet = new GameServlet();
        this.servlet.init();

        try {
            Field field = GameServlet.class.getDeclaredField("gameData");
            field.setAccessible(true);
            this.gameData = (GameService)field.get(this.servlet);
        } catch (Exception var2) {
            Assertions.fail("Не удалось получить gameData: " + var2.getMessage());
        }

    }

    @Nested
    @DisplayName("Тесты приватных методов")
    class PrivateMethodTests {
        PrivateMethodTests() {
        }

        @Test
        @DisplayName("Проверка метода showStartPage")
        void testShowStartPage() throws Exception {
            Method method = GameServlet.class.getDeclaredMethod("showStartPage", HttpServletRequest.class, HttpServletResponse.class);
            method.setAccessible(true);
            Assertions.assertNotNull(method);
        }

        @Test
        @DisplayName("Проверка метода showQuestionPage")
        void testShowQuestionPage() throws Exception {
            Method method = GameServlet.class.getDeclaredMethod("showQuestionPage", HttpServletRequest.class, HttpServletResponse.class, Long.class, String.class);
            method.setAccessible(true);
            Assertions.assertNotNull(method);
        }

        @Test
        @DisplayName("Проверка метода startNewGame")
        void testStartNewGame() throws Exception {
            Method method = GameServlet.class.getDeclaredMethod("startNewGame", HttpSession.class);
            method.setAccessible(true);
            Assertions.assertNotNull(method);
        }

        @Test
        @DisplayName("Проверка метода processAnswer")
        void testProcessAnswer() throws Exception {
            Method method = GameServlet.class.getDeclaredMethod("processAnswer", HttpServletRequest.class, HttpSession.class);
            method.setAccessible(true);
            Assertions.assertNotNull(method);
        }

        @Test
        @DisplayName("Проверка метода resetGame")
        void testResetGame() throws Exception {
            Method method = GameServlet.class.getDeclaredMethod("resetGame", HttpSession.class);
            method.setAccessible(true);
            Assertions.assertNotNull(method);
        }
    }

    @Nested
    @DisplayName("Тесты граничных случаев")
    class EdgeCaseTests {
        EdgeCaseTests() {
        }

        @Test
        @DisplayName("Получение несуществующего вопроса")
        void testNonExistentQuestion() {
            Question q = GameServletTest.this.gameData.getQuestion(99L);
            Assertions.assertNull(q);
        }

        @Test
        @DisplayName("Получение несуществующего ответа")
        void testNonExistentAnswer() {
            Answer a = GameServletTest.this.gameData.getAnswer(99L);
            Assertions.assertNull(a);
        }

        @Test
        @DisplayName("nextId для несуществующего ответа")
        void testNextIdForNonExistentAnswer() {
            Long nextId = GameServletTest.this.gameData.getNextQuestionId(1L, 99L);
            Assertions.assertEquals(1L, nextId);
        }

        @Test
        @DisplayName("isCorrect для несуществующего ответа")
        void testIsCorrectForNonExistentAnswer() {
            boolean isCorrect = GameServletTest.this.gameData.isCorrect(1L, 99L);
            Assertions.assertFalse(isCorrect);
        }
    }

    @Nested
    @DisplayName("Тесты метаданных игры")
    class MetadataTests {
        MetadataTests() {
        }

        @Test
        @DisplayName("Проверка названия игры")
        void testGameTitle() {
            String title = GameServletTest.this.gameData.getGameTitle();
            Assertions.assertNotNull(title);
            Assertions.assertTrue(title.contains("ПИРАТСКИЙ") || title.contains("пиратский"));
        }

        @Test
        @DisplayName("Проверка количества вопросов")
        void testTotalQuestions() {
            Assertions.assertEquals(4, GameServletTest.this.gameData.getTotalQuestions());
        }

        @Test
        @DisplayName("Проверка количества ответов у каждого вопроса")
        void testAnswersCount() {
            Assertions.assertEquals(2, GameServletTest.this.gameData.getQuestion(1L).getAnswers().size());
            Assertions.assertEquals(2, GameServletTest.this.gameData.getQuestion(2L).getAnswers().size());
            Assertions.assertEquals(2, GameServletTest.this.gameData.getQuestion(3L).getAnswers().size());
            Assertions.assertEquals(2, GameServletTest.this.gameData.getQuestion(4L).getAnswers().size());
        }
    }

    @Nested
    @DisplayName("Тесты флага финального вопроса")
    class GodFinishTests {
        GodFinishTests() {
        }

        @Test
        @DisplayName("Проверка isGodFinish для всех вопросов")
        void testIsGodFinish() {
            Assertions.assertFalse(GameServletTest.this.gameData.isGodFinish(1L));
            Assertions.assertFalse(GameServletTest.this.gameData.isGodFinish(2L));
            Assertions.assertFalse(GameServletTest.this.gameData.isGodFinish(3L));
            Assertions.assertTrue(GameServletTest.this.gameData.isGodFinish(4L));
        }
    }

    @Nested
    @DisplayName("Тесты сообщений")
    class MessageTests {
        MessageTests() {
        }

        @Test
        @DisplayName("Проверка сообщений для всех ответов")
        void testAllMessages() {
            Assertions.assertTrue(GameServletTest.this.gameData.getMessage(11L).contains("✅"));
            Assertions.assertTrue(GameServletTest.this.gameData.getMessage(12L).contains("❌"));
            Assertions.assertTrue(GameServletTest.this.gameData.getMessage(21L).contains("❌"));
            Assertions.assertTrue(GameServletTest.this.gameData.getMessage(22L).contains("✅"));
            Assertions.assertTrue(GameServletTest.this.gameData.getMessage(31L).contains("❌"));
            Assertions.assertTrue(GameServletTest.this.gameData.getMessage(32L).contains("✅"));
            Assertions.assertTrue(GameServletTest.this.gameData.getMessage(41L).contains("\ud83c\udf89"));
            Assertions.assertTrue(GameServletTest.this.gameData.getMessage(42L).contains("❌"));
        }
    }

    @Nested
    @DisplayName("Тесты проверки правильности ответов")
    class CorrectnessTests {
        CorrectnessTests() {
        }

        @Test
        @DisplayName("Проверка всех правильных ответов")
        void testAllCorrectAnswers() {
            Assertions.assertTrue(GameServletTest.this.gameData.isCorrect(1L, 11L));
            Assertions.assertFalse(GameServletTest.this.gameData.isCorrect(1L, 12L));
            Assertions.assertFalse(GameServletTest.this.gameData.isCorrect(2L, 21L));
            Assertions.assertTrue(GameServletTest.this.gameData.isCorrect(2L, 22L));
            Assertions.assertFalse(GameServletTest.this.gameData.isCorrect(3L, 31L));
            Assertions.assertTrue(GameServletTest.this.gameData.isCorrect(3L, 32L));
            Assertions.assertTrue(GameServletTest.this.gameData.isCorrect(4L, 41L));
            Assertions.assertFalse(GameServletTest.this.gameData.isCorrect(4L, 42L));
        }
    }

    @Nested
    @DisplayName("Тесты полного прохождения игры")
    class FullGameTests {
        FullGameTests() {
        }

        @Test
        @DisplayName("Полный путь к победе")
        void testFullWinPath() {
            Long nextId = GameServletTest.this.gameData.getNextQuestionId(1L, 11L);
            Assertions.assertEquals(2L, nextId);
            nextId = GameServletTest.this.gameData.getNextQuestionId(2L, 22L);
            Assertions.assertEquals(3L, nextId);
            nextId = GameServletTest.this.gameData.getNextQuestionId(3L, 32L);
            Assertions.assertEquals(4L, nextId);
            nextId = GameServletTest.this.gameData.getNextQuestionId(4L, 41L);
            Assertions.assertEquals(0L, nextId);
        }

        @Test
        @DisplayName("Путь с ошибкой на первом вопросе")
        void testWrongOnFirstQuestion() {
            Long nextId = GameServletTest.this.gameData.getNextQuestionId(1L, 12L);
            Assertions.assertEquals(1L, nextId);
        }

        @Test
        @DisplayName("Путь с ошибкой на втором вопросе")
        void testWrongOnSecondQuestion() {
            Long nextId = GameServletTest.this.gameData.getNextQuestionId(1L, 11L);
            Assertions.assertEquals(2L, nextId);
            nextId = GameServletTest.this.gameData.getNextQuestionId(2L, 21L);
            Assertions.assertEquals(1L, nextId);
        }

        @Test
        @DisplayName("Путь с ошибкой на третьем вопросе")
        void testWrongOnThirdQuestion() {
            Long nextId = GameServletTest.this.gameData.getNextQuestionId(1L, 11L);
            Assertions.assertEquals(2L, nextId);
            nextId = GameServletTest.this.gameData.getNextQuestionId(2L, 22L);
            Assertions.assertEquals(3L, nextId);
            nextId = GameServletTest.this.gameData.getNextQuestionId(3L, 31L);
            Assertions.assertEquals(1L, nextId);
        }

        @Test
        @DisplayName("Путь с ошибкой на финальном вопросе")
        void testWrongOnFinalQuestion() {
            Long nextId = GameServletTest.this.gameData.getNextQuestionId(1L, 11L);
            Assertions.assertEquals(2L, nextId);
            nextId = GameServletTest.this.gameData.getNextQuestionId(2L, 22L);
            Assertions.assertEquals(3L, nextId);
            nextId = GameServletTest.this.gameData.getNextQuestionId(3L, 32L);
            Assertions.assertEquals(4L, nextId);
            nextId = GameServletTest.this.gameData.getNextQuestionId(4L, 42L);
            Assertions.assertEquals(1L, nextId);
        }
    }

    @Nested
    @DisplayName("Тесты логики обработки ответов")
    class AnswerProcessingTests {
        AnswerProcessingTests() {
        }

        @Test
        @DisplayName("Правильный ответ на вопрос 1")
        void testCorrectAnswerQuestion1() {
            Long nextId = GameServletTest.this.gameData.getNextQuestionId(1L, 11L);
            Assertions.assertEquals(2L, nextId);
            String message = GameServletTest.this.gameData.getMessage(11L);
            Assertions.assertTrue(message.contains("✅"));
        }

        @Test
        @DisplayName("Неправильный ответ на вопрос 1")
        void testIncorrectAnswerQuestion1() {
            Long nextId = GameServletTest.this.gameData.getNextQuestionId(1L, 12L);
            Assertions.assertEquals(1L, nextId);
            String message = GameServletTest.this.gameData.getMessage(12L);
            Assertions.assertTrue(message.contains("❌"));
        }

        @Test
        @DisplayName("Правильный ответ на вопрос 2")
        void testCorrectAnswerQuestion2() {
            Long nextId = GameServletTest.this.gameData.getNextQuestionId(2L, 22L);
            Assertions.assertEquals(3L, nextId);
            String message = GameServletTest.this.gameData.getMessage(22L);
            Assertions.assertTrue(message.contains("✅"));
        }

        @Test
        @DisplayName("Неправильный ответ на вопрос 2")
        void testIncorrectAnswerQuestion2() {
            Long nextId = GameServletTest.this.gameData.getNextQuestionId(2L, 21L);
            Assertions.assertEquals(1L, nextId);
            String message = GameServletTest.this.gameData.getMessage(21L);
            Assertions.assertTrue(message.contains("❌"));
        }

        @Test
        @DisplayName("Правильный ответ на вопрос 3")
        void testCorrectAnswerQuestion3() {
            Long nextId = GameServletTest.this.gameData.getNextQuestionId(3L, 32L);
            Assertions.assertEquals(4L, nextId);
            String message = GameServletTest.this.gameData.getMessage(32L);
            Assertions.assertTrue(message.contains("✅"));
        }

        @Test
        @DisplayName("Неправильный ответ на вопрос 3")
        void testIncorrectAnswerQuestion3() {
            Long nextId = GameServletTest.this.gameData.getNextQuestionId(3L, 31L);
            Assertions.assertEquals(1L, nextId);
            String message = GameServletTest.this.gameData.getMessage(31L);
            Assertions.assertTrue(message.contains("❌"));
        }

        @Test
        @DisplayName("Правильный ответ на финальный вопрос 4")
        void testCorrectAnswerQuestion4() {
            Long nextId = GameServletTest.this.gameData.getNextQuestionId(4L, 41L);
            Assertions.assertEquals(0L, nextId);
            String message = GameServletTest.this.gameData.getMessage(41L);
            Assertions.assertTrue(message.contains("\ud83c\udf89"));
        }

        @Test
        @DisplayName("Неправильный ответ на финальный вопрос 4")
        void testIncorrectAnswerQuestion4() {
            Long nextId = GameServletTest.this.gameData.getNextQuestionId(4L, 42L);
            Assertions.assertEquals(1L, nextId);
            String message = GameServletTest.this.gameData.getMessage(42L);
            Assertions.assertTrue(message.contains("❌"));
        }
    }

    @Nested
    @DisplayName("Тесты инициализации сервлета")
    class InitTests {
        InitTests() {
        }

        @Test
        @DisplayName("Сервлет должен инициализироваться без ошибок")
        void testServletInit() {
            Assertions.assertNotNull(GameServletTest.this.servlet);
        }

        @Test
        @DisplayName("GameData должна загрузиться")
        void testGameDataLoaded() {
            Assertions.assertNotNull(GameServletTest.this.gameData);
            Assertions.assertEquals(4, GameServletTest.this.gameData.getTotalQuestions());
            Assertions.assertNotNull(GameServletTest.this.gameData.getGameTitle());
        }

        @Test
        @DisplayName("Вопросы должны загрузиться")
        void testQuestionsLoaded() {
            for(long i = 1L; i <= 4L; ++i) {
                Question q = GameServletTest.this.gameData.getQuestion(i);
                Assertions.assertNotNull(q, "Вопрос " + i + " не загружен");
                Assertions.assertNotNull(q.getText(), "Текст вопроса " + i + " пуст");
                Assertions.assertFalse(q.getAnswers().isEmpty(), "У вопроса " + i + " нет ответов");
            }

        }
    }
}

