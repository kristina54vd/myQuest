<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>${gameTitle}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container">
    <h1>${gameTitle}</h1>

    <c:if test="${not empty message}">
        <div class="message
                ${fn:contains(message, '✅') ? 'good' :
                  (fn:contains(message, '🎉') ? 'win' : 'bad')}">
            <p>${message}</p>
        </div>
    </c:if>

    <c:if test="${gameOver}">
        <div class="end">
            <h2>🎉 ИГРА ЗАКОНЧЕНА! 🎉</h2>
            <p class="final-message">${message}</p>
            <a href="${pageContext.request.contextPath}/game" class="btn">▶ Сыграть снова</a>
        </div>
    </c:if>

    <c:if test="${empty sessionScope.currentQ or gameOver}">
        <div class="start">
            <h2>Начать приключение</h2>
            <p class="info-text">Тебя ждет ${totalQuestions} испытаний!</p>
            <form action="${pageContext.request.contextPath}/game" method="post">
                <input type="hidden" name="action" value="start">
                <button type="submit" class="btn">▶ СТАРТ</button>
            </form>
        </div>
    </c:if>

    <div class="info">
        <p>⚓ Отвечай правильно, чтобы найти сокровища!</p>
        <p>🔄 При ошибке вернешься назад</p>
        <p>💾 Игра сохраняется в сессии</p>
    </div>
</div>
</body>
</html>