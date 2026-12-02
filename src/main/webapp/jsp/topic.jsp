<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<c:set var="isCandidate" value="${sessionScope.user.role == 'CANDIDATE'}"/>
<t:layout title="${topic.name}">
    <a class="back" href="${ctx}/topics">← Все темы</a>
    <h1><c:out value="${topic.name}"/></h1>
    <p class="lead"><c:out value="${topic.description}"/></p>
    <c:if test="${isCandidate}">
        <t:progressBar learned="${stats.learned}" total="${stats.total}" percent="${stats.percent}" learning="${stats.learning}"/>
    </c:if>
    <c:if test="${empty questions}">
        <p class="muted">В этой теме пока нет вопросов.</p>
    </c:if>
    <section class="questions" data-scope="topic" data-scope-id="${topic.id}" data-url="${ctx}/candidate/progress">
        <c:forEach items="${questions}" var="question">
            <t:questionCard question="${question}" status="${statuses[question.id]}" editable="${isCandidate}"/>
        </c:forEach>
    </section>
</t:layout>
