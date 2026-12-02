<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<t:layout title="Кандидаты">
    <h1>Записавшиеся кандидаты</h1>
    <c:if test="${empty interviews}">
        <p class="muted">На ваши слоты пока никто не записался.</p>
    </c:if>
    <c:forEach items="${interviews}" var="interview">
        <article class="card">
            <div class="question-head">
                <t:interviewStatus status="${interview.status}"/>
                <span class="badge"><c:out value="${interview.topicName}"/></span>
                <span class="badge badge-level"><c:out value="${interview.levelName}"/></span>
            </div>
            <h3>${interview.startText} <c:out value="${interview.candidateName}"/></h3>
            <p class="muted">
                <a href="mailto:<c:out value='${interview.candidateEmail}'/>"><c:out value="${interview.candidateEmail}"/></a>
                <c:choose>
                    <c:when test="${interview.candidateHasResume}">
                        <a href="${ctx}/resume?userId=${interview.candidateId}" target="_blank">Резюме</a>
                    </c:when>
                    <c:otherwise>резюме не загружено</c:otherwise>
                </c:choose>
            </p>
            <c:choose>
                <c:when test="${interview.status == 'SCHEDULED'}">
                    <form action="${ctx}/interviewer/interviews" method="post" class="form" data-role="once">
                        <input type="hidden" name="interviewId" value="${interview.id}">
                        <label>Итоговый уровень
                            <select name="levelId" required>
                                <option value="">Выберите уровень</option>
                                <t:selectOptions items="${levels}"/>
                            </select>
                        </label>
                        <label>Отзыв
                            <textarea name="feedback" rows="4" required maxlength="5000"
                                      placeholder="Что получилось хорошо, что стоит подтянуть"></textarea>
                        </label>
                        <button type="submit" class="btn">Сохранить результат</button>
                    </form>
                </c:when>
                <c:when test="${interview.status == 'COMPLETED'}">
                    <p>Уровень: <b><c:out value="${interview.resultLevelName}"/></b></p>
                    <div class="feedback"><c:out value="${interview.feedback}"/></div>
                </c:when>
            </c:choose>
        </article>
    </c:forEach>
</t:layout>
