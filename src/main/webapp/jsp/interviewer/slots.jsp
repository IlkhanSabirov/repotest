<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<t:layout title="Мои слоты">
    <h1>Мои слоты</h1>

    <section class="card">
        <h2>Новый слот</h2>
        <c:choose>
            <c:when test="${empty myTopics}">
                <p class="muted">Вам ещё не назначены темы. Обратитесь к администратору.</p>
            </c:when>
            <c:otherwise>
                <p class="muted small">Мои темы:
                    <c:forEach items="${myTopics}" var="mt" varStatus="loop">
                        <c:out value="${mt.topicName}"/> (<c:out value="${mt.levelName}"/>)${loop.last ? '' : ', '}
                    </c:forEach>
                </p>
                <form action="${ctx}/interviewer/slots" method="post" class="form form-grid" data-role="once">
                    <label>Тема
                        <select name="topicId" required>
                            <c:forEach items="${myTopics}" var="mt">
                                <option value="${mt.topicId}"><c:out value="${mt.topicName}"/></option>
                            </c:forEach>
                        </select>
                    </label>
                    <label>Уровень
                        <select name="levelId" required>
                            <t:selectOptions items="${levels}"/>
                        </select>
                    </label>
                    <label>Начало
                        <input type="datetime-local" name="startTime" required data-role="slot-start">
                    </label>
                    <label>Конец
                        <input type="datetime-local" name="endTime" required data-role="slot-end">
                    </label>
                    <button type="submit" class="btn">Создать слот</button>
                </form>
            </c:otherwise>
        </c:choose>
    </section>

    <c:choose>
        <c:when test="${empty slots}">
            <p class="muted">Слотов пока нет.</p>
        </c:when>
        <c:otherwise>
            <table class="table">
                <tr><th>Начало</th><th>Конец</th><th>Тема</th><th>Уровень</th><th>Статус</th><th>Кандидат</th></tr>
                <c:forEach items="${slots}" var="slot">
                    <tr>
                        <td>${slot.startText}</td>
                        <td>${slot.endText}</td>
                        <td><c:out value="${slot.topicName}"/></td>
                        <td><c:out value="${slot.levelName}"/></td>
                        <td><t:interviewStatus status="${empty slot.interviewStatus ? 'FREE' : slot.interviewStatus}"/></td>
                        <td><c:out value="${empty slot.candidateName ? '—' : slot.candidateName}"/></td>
                    </tr>
                </c:forEach>
            </table>
        </c:otherwise>
    </c:choose>
</t:layout>
