<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>${gameTitle} - Вопрос ${currentQ}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
    <h1>${gameTitle}</h1>

    <div class="progress">
        <div class="progress-bar">
            <div class="progress-fill" style="width: ${(currentQ / totalQuestions) * 100}%"></div>
        </div>
        <p>Вопрос ${currentQ} из ${totalQuestions}</p>
        <c:if test="${isGodFinish}">
            <p class="final-warning">⚡ ФИНАЛЬНЫЙ ВОПРОС! ⚡</p>
        </c:if>
    </div>

    <c:if test="${not empty lastMsg}">
        <div class="last-msg
                ${fn:contains(lastMsg, '✅') ? 'correct' :
                  (fn:contains(lastMsg, '🎉') ? 'win' :
                    (fn:contains(lastMsg, '❌') ? 'wrong' : 'info'))}">
            <p>${lastMsg}</p>
        </div>
    </c:if>

    <div class="question">
        <h2>${question.text}</h2>

        <form action="${pageContext.request.contextPath}/game" method="post" class="answers-form">
            <input type="hidden" name="action" value="answer">
            <input type="hidden" name="qId" value="${currentQ}">

            <c:forEach items="${question.answers}" var="answer" varStatus="status">
                <button type="submit" name="aId" value="${answer.id}" class="answer-btn">
                    <span class="answer-number">${currentQ}.${status.index + 1}</span>
                        ${answer.text}
                </button>
            </c:forEach>
        </form>
    </div>

    <div class="game-actions">
        <form action="${pageContext.request.contextPath}/game" method="post">
            <input type="hidden" name="action" value="reset">
            <button type="submit" class="reset-btn">🔄 Начать заново</button>
        </form>
    </div>
</div>
</body>
</html>