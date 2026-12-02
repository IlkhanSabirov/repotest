<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<t:layout title="Главная">
    <section class="hero">
        <h1>Готовься к собеседованию и проверь себя на практике</h1>
        <p class="lead">Учи вопросы по темам и роадмапам, отмечай прогресс, а потом запишись на пробное
            собеседование к интервьюеру и получи оценку уровня с отзывом.</p>
        <c:choose>
            <c:when test="${empty sessionScope.user}">
                <div class="hero-actions">
                    <a class="btn" href="${ctx}/signUp">Начать подготовку</a>
                    <a class="btn btn-ghost" href="${ctx}/signIn">У меня есть аккаунт</a>
                </div>
            </c:when>
            <c:when test="${sessionScope.user.role == 'CANDIDATE'}">
                <div class="hero-actions">
                    <a class="btn" href="${ctx}/topics">Учить вопросы</a>
                    <a class="btn btn-ghost" href="${ctx}/candidate/slots">Записаться на собеседование</a>
                </div>
            </c:when>
            <c:when test="${sessionScope.user.role == 'INTERVIEWER'}">
                <div class="hero-actions">
                    <a class="btn" href="${ctx}/interviewer/slots">Создать слот</a>
                    <a class="btn btn-ghost" href="${ctx}/interviewer/interviews">Мои кандидаты</a>
                </div>
            </c:when>
            <c:otherwise>
                <div class="hero-actions">
                    <a class="btn" href="${ctx}/admin/questions">Вопросы</a>
                    <a class="btn btn-ghost" href="${ctx}/admin/users">Пользователи</a>
                </div>
            </c:otherwise>
        </c:choose>
    </section>
    <section class="grid grid-3">
        <div class="card">
            <h3>1. Учи</h3>
            <p>Вопросы с ответами по темам: Java Core, SQL, Spring и другие. Уровни от Intern до Lead.</p>
        </div>
        <div class="card">
            <h3>2. Отмечай</h3>
            <p>Ставь статус «изучаю» или «выучил» и смотри, сколько осталось по теме или роадмапу.</p>
        </div>
        <div class="card">
            <h3>3. Проверяй</h3>
            <p>Запишись на свободный слот интервьюера. После созвона увидишь свой уровень и отзыв.</p>
        </div>
    </section>
</t:layout>
