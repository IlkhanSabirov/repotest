<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<c:set var="isCandidate" value="${sessionScope.user.role == 'CANDIDATE'}"/>
<t:layout title="${roadmap.name}">
    <a class="back" href="${ctx}/roadmaps">← Все роадмапы</a>
    <div class="question-head">
        <span class="badge"><c:out value="${roadmap.topicName}"/></span>
        <span class="badge badge-level">до <c:out value="${roadmap.levelName}"/></span>
    </div>
    <h1><c:out value="${roadmap.name}"/></h1>
    <p class="lead"><c:out value="${roadmap.description}"/></p>
    <c:if test="${isCandidate}">
        <t:progressBar learned="${stats.learned}" total="${stats.total}" percent="${stats.percent}" learning="${stats.learning}"/>
    </c:if>
    <c:if test="${empty questions}">
        <p class="muted">В роадмапе пока нет вопросов.</p>
    </c:if>
    <section class="questions" data-scope="roadmap" data-scope-id="${roadmap.id}" data-url="${ctx}/candidate/progress">
        <c:forEach items="${questions}" var="question" varStatus="loop">
            <t:questionCard question="${question}" status="${statuses[question.id]}" editable="${isCandidate}" number="${loop.index + 1}"/>
        </c:forEach>
    </section>
</t:layout>
