<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<t:layout title="Запись на собеседование">
    <h1>Свободные слоты</h1>
    <form action="${ctx}/candidate/slots" method="get" class="form form-row">
        <select name="topicId" data-role="auto-submit">
            <option value="">Все темы</option>
            <t:selectOptions items="${topics}" selected="${selectedTopicId}"/>
        </select>
        <noscript><button type="submit" class="btn btn-small">Показать</button></noscript>
    </form>
    <c:choose>
        <c:when test="${empty slots}">
            <p class="muted">Свободных слотов нет. Загляните позже.</p>
        </c:when>
        <c:otherwise>
            <table class="table">
                <tr><th>Начало</th><th>Конец</th><th>Тема</th><th>Уровень</th><th>Интервьюер</th><th></th></tr>
                <c:forEach items="${slots}" var="slot">
                    <tr>
                        <td>${slot.startText}</td>
                        <td>${slot.endText}</td>
                        <td><c:out value="${slot.topicName}"/></td>
                        <td><span class="badge badge-level"><c:out value="${slot.levelName}"/></span></td>
                        <td><c:out value="${slot.interviewerName}"/></td>
                        <td>
                            <form action="${ctx}/candidate/slots" method="post" class="inline-form" data-role="once">
                                <input type="hidden" name="slotId" value="${slot.id}">
                                <button type="submit" class="btn btn-small">Записаться</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </c:otherwise>
    </c:choose>
</t:layout>
