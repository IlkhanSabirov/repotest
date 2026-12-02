<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<t:layout title="Редактирование вопроса">
    <a class="back" href="${ctx}/admin/questions?topicId=${question.topicId}">← Вопросы</a>
    <h1>Вопрос #${question.id}</h1>
    <form action="${ctx}/admin/questions" method="post" class="form card" data-role="once">
        <input type="hidden" name="action" value="update">
        <input type="hidden" name="id" value="${question.id}">
        <div class="form-grid">
            <label>Тема
                <select name="topicId" required><t:selectOptions items="${topics}" selected="${question.topicId}"/></select>
            </label>
            <label>Уровень
                <select name="levelId" required><t:selectOptions items="${levels}" selected="${question.levelId}"/></select>
            </label>
        </div>
        <label>Вопрос
            <textarea name="text" rows="2" required><c:out value="${question.text}"/></textarea>
        </label>
        <label>Ответ
            <textarea name="answer" rows="6" required><c:out value="${question.answer}"/></textarea>
        </label>
        <button type="submit" class="btn">Сохранить</button>
    </form>
</t:layout>
