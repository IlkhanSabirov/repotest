<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<t:layout title="Редактирование роадмапа">
    <a class="back" href="${ctx}/admin/roadmaps">← Роадмапы</a>
    <h1>Роадмап: <c:out value="${roadmap.name}"/></h1>
    <form action="${ctx}/admin/roadmaps" method="post" class="form card" data-role="once">
        <input type="hidden" name="action" value="update">
        <input type="hidden" name="id" value="${roadmap.id}">
        <div class="form-grid">
            <label>Тема
                <select name="topicId" required><t:selectOptions items="${topics}" selected="${roadmap.topicId}"/></select>
            </label>
            <label>До уровня
                <select name="levelId" required><t:selectOptions items="${levels}" selected="${roadmap.levelId}"/></select>
            </label>
        </div>
        <label>Название
            <input type="text" name="name" required maxlength="150" value="<c:out value='${roadmap.name}'/>">
        </label>
        <label>Описание
            <textarea name="description" rows="3"><c:out value="${roadmap.description}"/></textarea>
        </label>
        <button type="submit" class="btn">Сохранить</button>
    </form>

    <section class="card">
        <h2>Вопросы роадмапа</h2>
        <c:choose>
            <c:when test="${empty availableQuestions}">
                <p class="muted small">Все вопросы темы уже в роадмапе.</p>
            </c:when>
            <c:otherwise>
                <form action="${ctx}/admin/roadmaps" method="post" class="form form-row" data-role="once">
                    <input type="hidden" name="action" value="addQuestion">
                    <input type="hidden" name="id" value="${roadmap.id}">
                    <select name="questionId" required>
                        <c:forEach items="${availableQuestions}" var="q">
                            <option value="${q.id}">[<c:out value="${q.levelName}"/>] <c:out value="${q.text}"/></option>
                        </c:forEach>
                    </select>
                    <button type="submit" class="btn btn-small">Добавить в конец</button>
                </form>
            </c:otherwise>
        </c:choose>
        <c:if test="${empty roadmapQuestions}">
            <p class="muted">В роадмапе пока нет вопросов.</p>
        </c:if>
        <ol class="roadmap-list">
            <c:forEach items="${roadmapQuestions}" var="q">
                <li>
                    <span><span class="badge badge-level"><c:out value="${q.levelName}"/></span> <c:out value="${q.text}"/></span>
                    <form action="${ctx}/admin/roadmaps" method="post" class="inline-form" data-role="once">
                        <input type="hidden" name="action" value="removeQuestion">
                        <input type="hidden" name="id" value="${roadmap.id}">
                        <input type="hidden" name="questionId" value="${q.id}">
                        <button type="submit" class="btn btn-small btn-danger">Убрать</button>
                    </form>
                </li>
            </c:forEach>
        </ol>
    </section>
</t:layout>
