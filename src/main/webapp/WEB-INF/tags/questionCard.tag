<%@ tag pageEncoding="UTF-8" description="Карточка вопроса: уровень, текст, ответ под спойлером, кнопки статуса для кандидата" %>
<%@ attribute name="question" required="true" type="com.interviewprep.models.Question" %>
<%@ attribute name="status" %>
<%@ attribute name="editable" type="java.lang.Boolean" %>
<%@ attribute name="number" type="java.lang.Integer" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="current" value="${empty status ? 'NEW' : status}"/>
<article class="card question" data-question-id="${question.id}">
    <div class="question-head">
        <c:if test="${number != null}"><span class="question-number">${number}.</span></c:if>
        <span class="badge badge-level"><c:out value="${question.levelName}"/></span>
        <c:if test="${editable}">
            <span class="badge status-${current}" data-role="status-badge"><t:progressStatus status="${current}"/></span>
        </c:if>
    </div>
    <h3 class="question-text"><c:out value="${question.text}"/></h3>
    <details class="answer">
        <summary>Показать ответ</summary>
        <div class="answer-text"><c:out value="${question.answer}"/></div>
    </details>
    <c:if test="${editable}">
        <div class="status-buttons">
            <button type="button" class="btn btn-small status-btn ${current == 'NEW' ? 'active' : ''}" data-status="NEW" onclick="sendStatus(this, ${question.id}, 'NEW')">Не изучал</button>
            <button type="button" class="btn btn-small status-btn ${current == 'LEARNING' ? 'active' : ''}" data-status="LEARNING" onclick="sendStatus(this, ${question.id}, 'LEARNING')">Изучаю</button>
            <button type="button" class="btn btn-small status-btn ${current == 'LEARNED' ? 'active' : ''}" data-status="LEARNED" onclick="sendStatus(this, ${question.id}, 'LEARNED')">Выучил</button>
            <span class="status-error" data-role="status-error"></span>
        </div>
    </c:if>
</article>
