<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<t:layout title="Роадмапы">
    <h1>Роадмапы</h1>
    <p class="lead">План изучения темы до нужного уровня: вопросы идут в рекомендованном порядке.</p>
    <c:if test="${empty roadmaps}">
        <p class="muted">Роадмапов пока нет.</p>
    </c:if>
    <div class="grid grid-3">
        <c:forEach items="${roadmaps}" var="roadmap">
            <a class="card card-link" href="${ctx}/roadmaps?id=${roadmap.id}">
                <div class="question-head">
                    <span class="badge"><c:out value="${roadmap.topicName}"/></span>
                    <span class="badge badge-level">до <c:out value="${roadmap.levelName}"/></span>
                </div>
                <h3><c:out value="${roadmap.name}"/></h3>
                <p class="muted"><c:out value="${roadmap.description}"/></p>
            </a>
        </c:forEach>
    </div>
</t:layout>
