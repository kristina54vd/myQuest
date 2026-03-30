package conroller;

import model.Question;
import service.GameService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/game")
public class GameServlet extends HttpServlet {

    private GameService gameData;

    @Override
    public void init() {
        gameData = new GameService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Long currentQ = (Long) session.getAttribute("currentQ");
        String lastMsg = (String) session.getAttribute("lastMsg");
        Boolean gameOver = (Boolean) session.getAttribute("gameOver");

        request.setAttribute("gameTitle", gameData.getGameTitle());
        request.setAttribute("totalQuestions", gameData.getTotalQuestions());

        if (currentQ == null) {
            showStartPage(request, response);
            return;
        }

        if (gameOver != null && gameOver) {
            showResultPage(request, response, lastMsg);
            return;
        }

        showQuestionPage(request, response, currentQ, lastMsg);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        HttpSession session = request.getSession();

        if ("start".equals(action)) {
            startNewGame(session);
            response.sendRedirect(request.getContextPath() + "/game");
            return;
        }


        if ("answer".equals(action)) {
            processAnswer(request, session);
            response.sendRedirect(request.getContextPath() + "/game");
            return;
        }

        if ("reset".equals(action)) {
            resetGame(session);
            response.sendRedirect(request.getContextPath() + "/game");
        }
    }

    private void showStartPage(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/views/index.jsp")
                .forward(request, response);
    }

    private void showResultPage(HttpServletRequest request, HttpServletResponse response, String message)
            throws ServletException, IOException {
        request.setAttribute("message", message);
        request.getRequestDispatcher("/WEB-INF/views/index.jsp")
                .forward(request, response);
    }

    private void showQuestionPage(HttpServletRequest request, HttpServletResponse response,
                                  Long currentQ, String lastMsg)
            throws ServletException, IOException {
        Question question = gameData.getQuestion(currentQ);
        request.setAttribute("question", question);
        request.setAttribute("currentQ", currentQ);
        request.setAttribute("lastMsg", lastMsg);
        request.setAttribute("isGodFinish", gameData.isGodFinish(currentQ));
        request.getRequestDispatcher("/WEB-INF/views/game.jsp")
                .forward(request, response);
    }

    private void startNewGame(HttpSession session) {
        session.setAttribute("currentQ", 1L);
        session.removeAttribute("lastMsg");
        session.removeAttribute("gameOver");
    }

    private void processAnswer(HttpServletRequest request, HttpSession session) {
        Long qId = Long.parseLong(request.getParameter("qId"));
        Long aId = Long.parseLong(request.getParameter("aId"));

        String message = gameData.getMessage(aId);
        session.setAttribute("lastMsg", message);

        Long nextId = gameData.getNextQuestionId(qId, aId);

        if (nextId == 0L) {
            session.setAttribute("gameOver", true);
        } else {
            session.setAttribute("currentQ", nextId);
        }
    }

    private void resetGame(HttpSession session) {
        session.invalidate();
    }
}