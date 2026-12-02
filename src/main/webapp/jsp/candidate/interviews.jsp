<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<t:layout title="Мои собеседования">
    <h1>Мои собеседования</h1>
    <p class="muted">Собеседование проходит вне сайта: интервьюер свяжется с вами по email.</p>
    <c:if test="${empty interviews}">
        <p class="muted">Записей пока нет. <a href="${ctx}/candidate/slots">Найти свободный слот</a></p>
    </c:if>
    <c:forEach items="${interviews}" var="interview">
        <article class="card">
            <div class="question-head">
                <t:interviewStatus status="${interview.status}"/>
                <span class="badge"><c:out value="${interview.topicName}"/></span>
                <span class="badge badge-level"><c:out value="${interview.levelName}"/></span>
            </div>
            <h3>${interview.startText} <c:out value="${interview.interviewerName}"/></h3>
            <c:if test="${interview.status == 'COMPLETED'}">
                <p>Ваш уровень: <b><c:out value="${interview.resultLevelName}"/></b></p>
                <div class="feedback"><c:out value="${interview.feedback}"/></div>
            </c:if>
            <c:if test="${interview.status == 'SCHEDULED'}">
                <form action="${ctx}/candidate/interviews" method="post" class="inline-form"
                      data-role="once" data-confirm="Отменить запись на собеседование?">
                    <input type="hidden" name="interviewId" value="${interview.id}">
                    <button type="submit" class="btn btn-small btn-danger">Отменить запись</button>
                </form>
            </c:if>
        </article>
    </c:forEach>
</t:layout>
