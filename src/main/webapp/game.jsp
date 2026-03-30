<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c"
           uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<body>

<h3>
    ${question.text}
</h3>

<form action="logic" method="post" accept-charset="UTF-8">

    <input type="hidden"
           name="step"
           value="${currentStep}">

    <button type="submit"
            name="answer"
            value="${question.option1}">

        ${question.option1}

    </button>

    <button type="submit"
            name="answer"
            value="${question.option2}">

        ${question.option2}

    </button>

</form>

</body>
</html>
