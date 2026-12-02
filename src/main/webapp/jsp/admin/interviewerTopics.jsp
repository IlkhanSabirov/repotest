<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<t:layout title="Темы интервьюера">
    <a class="back" href="${ctx}/admin/users">← Пользователи</a>
    <h1>Темы интервьюера: <c:out value="${interviewer.name}"/></h1>
    <c:if test="${interviewer.role != 'INTERVIEWER'}">
        <p class="flash flash-error">Пользователь не интервьюер. Сначала смените ему роль.</p>
    </c:if>

    <section class="card">
        <h2>Назначить тему</h2>
        <p class="muted small">Если тема уже назначена, изменится только уровень.</p>
        <form action="${ctx}/admin/users" method="post" class="form form-grid" data-role="once">
            <input type="hidden" name="action" value="assignTopic">
            <input type="hidden" name="userId" value="${interviewer.id}">
            <label>Тема
                <select name="topicId" required><t:selectOptions items="${topics}"/></select>
            </label>
            <label>Уровень
                <select name="levelId" required><t:selectOptions items="${levels}"/></select>
            </label>
            <button type="submit" class="btn">Назначить</button>
        </form>
    </section>

    <c:choose>
        <c:when test="${empty interviewerTopics}">
            <p class="muted">Темы не назначены.</p>
        </c:when>
        <c:otherwise>
            <table class="table">
                <tr><th>Тема</th><th>Уровень</th><th></th></tr>
                <c:forEach items="${interviewerTopics}" var="it">
                    <tr>
                        <td><c:out value="${it.topicName}"/></td>
                        <td><c:out value="${it.levelName}"/></td>
                        <td>
                            <form action="${ctx}/admin/users" method="post" class="inline-form"
                                  data-role="once" data-confirm="Снять тему?">
                                <input type="hidden" name="action" value="removeTopic">
                                <input type="hidden" name="userId" value="${interviewer.id}">
                                <input type="hidden" name="topicId" value="${it.topicId}">
                                <button type="submit" class="btn btn-small btn-danger">Снять</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </c:otherwise>
    </c:choose>
</t:layout>
