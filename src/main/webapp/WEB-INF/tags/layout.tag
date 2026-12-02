<%@ tag pageEncoding="UTF-8" description="Общий каркас страницы" %>
<%@ attribute name="title" required="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title><c:out value="${title}"/> InterviewPrep</title>
    <link rel="stylesheet" href="${ctx}/css/style.css">
</head>
<body>
<jsp:include page="/jsp/parts/header.jsp"/>
<main class="container">
    <c:if test="${not empty sessionScope.flashSuccess}">
        <div class="flash flash-success" data-role="flash"><c:out value="${sessionScope.flashSuccess}"/></div>
        <c:remove var="flashSuccess" scope="session"/>
    </c:if>
    <c:if test="${not empty sessionScope.flashError}">
        <div class="flash flash-error" data-role="flash"><c:out value="${sessionScope.flashError}"/></div>
        <c:remove var="flashError" scope="session"/>
    </c:if>
    <jsp:doBody/>
</main>
<jsp:include page="/jsp/parts/footer.jsp"/>
<script src="https://code.jquery.com/jquery-3.5.1.js"
        integrity="sha256-QWo7LDvxbWT2tbbQ97B53yJnYU3WhH/C8ycbRAkjPDc="
        crossorigin="anonymous"></script>
<script src="${ctx}/js/app.js"></script>
</body>
</html>