<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<t:layout title="Роадмапы админка">
    <h1>Роадмапы</h1>
    <section class="card">
        <h2>Новый роадмап</h2>
        <form action="${ctx}/admin/roadmaps" method="post" class="form" data-role="once">
            <input type="hidden" name="action" value="create">
            <div class="form-grid">
                <label>Тема
                    <select name="topicId" required><t:selectOptions items="${topics}"/></select>
                </label>
                <label>До уровня
                    <select name="levelId" required><t:selectOptions items="${levels}"/></select>
                </label>
            </div>
            <label>Название
                <input type="text" name="name" required maxlength="150">
            </label>
            <label>Описание
                <textarea name="description" rows="2"></textarea>
            </label>
            <button type="submit" class="btn">Создать</button>
        </form>
    </section>
    <table class="table">
        <tr><th>ID</th><th>Название</th><th>Тема</th><th>Уровень</th><th></th></tr>
        <c:forEach items="${roadmaps}" var="roadmap">
            <tr>
                <td>${roadmap.id}</td>
                <td><c:out value="${roadmap.name}"/></td>
                <td><c:out value="${roadmap.topicName}"/></td>
                <td><c:out value="${roadmap.levelName}"/></td>
                <td class="actions">
                    <a class="btn btn-small btn-ghost" href="${ctx}/admin/roadmaps?id=${roadmap.id}">Изменить</a>
                    <form action="${ctx}/admin/roadmaps" method="post" class="inline-form"
                          data-role="once" data-confirm="Удалить роадмап?">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="${roadmap.id}">
                        <button type="submit" class="btn btn-small btn-danger">Удалить</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>
</t:layout>
