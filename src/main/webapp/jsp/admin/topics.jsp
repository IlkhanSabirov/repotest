<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<t:layout title="Темы админка">
    <h1>Темы</h1>
    <section class="card">
        <h2>Новая тема</h2>
        <form action="${ctx}/admin/topics" method="post" class="form" data-role="once">
            <input type="hidden" name="action" value="create">
            <label>Название
                <input type="text" name="name" required maxlength="100">
            </label>
            <label>Описание
                <textarea name="description" rows="2"></textarea>
            </label>
            <button type="submit" class="btn">Создать</button>
        </form>
    </section>
    <table class="table">
        <tr><th>ID</th><th>Название</th><th>Описание</th><th></th></tr>
        <c:forEach items="${topics}" var="topic">
            <tr>
                <td>${topic.id}</td>
                <td><c:out value="${topic.name}"/></td>
                <td class="muted"><c:out value="${topic.description}"/></td>
                <td class="actions">
                    <a class="btn btn-small btn-ghost" href="${ctx}/admin/topics?id=${topic.id}">Изменить</a>
                    <form action="${ctx}/admin/topics" method="post" class="inline-form"
                          data-role="once" data-confirm="Удалить тему?">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="${topic.id}">
                        <button type="submit" class="btn btn-small btn-danger">Удалить</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>
</t:layout>
