<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<t:layout title="Вопросы админка">
    <h1>Вопросы</h1>
    <section class="card">
        <h2>Новый вопрос</h2>
        <form action="${ctx}/admin/questions" method="post" class="form" data-role="once">
            <input type="hidden" name="action" value="create">
            <div class="form-grid">
                <label>Тема
                    <select name="topicId" required><t:selectOptions items="${topics}" selected="${selectedTopicId}"/></select>
                </label>
                <label>Уровень
                    <select name="levelId" required><t:selectOptions items="${levels}"/></select>
                </label>
            </div>
            <label>Вопрос
                <textarea name="text" rows="2" required></textarea>
            </label>
            <label>Ответ
                <textarea name="answer" rows="4" required></textarea>
            </label>
            <button type="submit" class="btn">Добавить</button>
        </form>
    </section>

    <form action="${ctx}/admin/questions" method="get" class="form form-row">
        <select name="topicId" data-role="auto-submit">
            <option value="">Все темы</option>
            <t:selectOptions items="${topics}" selected="${selectedTopicId}"/>
        </select>
        <noscript><button type="submit" class="btn btn-small">Показать</button></noscript>
    </form>
    <table class="table">
        <tr><th>ID</th><th>Тема</th><th>Уровень</th><th>Вопрос</th><th></th></tr>
        <c:forEach items="${questions}" var="question">
            <tr>
                <td>${question.id}</td>
                <td><c:out value="${question.topicName}"/></td>
                <td><c:out value="${question.levelName}"/></td>
                <td><c:out value="${question.text}"/></td>
                <td class="actions">
                    <a class="btn btn-small btn-ghost" href="${ctx}/admin/questions?id=${question.id}">Изменить</a>
                    <form action="${ctx}/admin/questions" method="post" class="inline-form"
                          data-role="once" data-confirm="Удалить вопрос? Прогресс кандидатов по нему тоже удалится.">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="${question.id}">
                        <button type="submit" class="btn btn-small btn-danger">Удалить</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>
</t:layout>
