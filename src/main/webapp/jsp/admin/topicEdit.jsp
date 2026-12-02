<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<t:layout title="Редактирование темы">
    <a class="back" href="${ctx}/admin/topics">← Темы</a>
    <h1>Тема: <c:out value="${topic.name}"/></h1>
    <form action="${ctx}/admin/topics" method="post" class="form card" data-role="once">
        <input type="hidden" name="action" value="update">
        <input type="hidden" name="id" value="${topic.id}">
        <label>Название
            <input type="text" name="name" required maxlength="100" value="<c:out value='${topic.name}'/>">
        </label>
        <label>Описание
            <textarea name="description" rows="3"><c:out value="${topic.description}"/></textarea>
        </label>
        <button type="submit" class="btn">Сохранить</button>
    </form>
</t:layout>
