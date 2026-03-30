<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<body>

<h2>

    <c:choose>

        <c:when test="${sessionScope.result=='win'}">
            Победа! Ты настоящий киноман!
        </c:when>

        <c:otherwise>
            Поражение. Попробуй снова.
        </c:otherwise>

    </c:choose>

</h2>

<p>
    Сыграно игр:
    ${sessionScope.games}
</p>

<a href="restart">
    Начать заново
</a>

</body>
</html>
