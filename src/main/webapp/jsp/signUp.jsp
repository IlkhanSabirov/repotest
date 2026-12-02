<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<t:layout title="Регистрация">
    <div class="auth-box card">
        <h1>Регистрация</h1>
        <form action="${ctx}/signUp" method="post" class="form" data-role="once" id="signUpForm">
            <label>Имя
                <input type="text" name="name" required maxlength="100" value="<c:out value='${sessionScope.formName}'/>">
            </label>
            <label>Email
                <input type="email" name="email" required maxlength="255" value="<c:out value='${sessionScope.formEmail}'/>">
            </label>
            <label>Пароль (не короче 6 символов)
                <input type="password" name="password" required minlength="6">
            </label>
            <label>Повторите пароль
                <input type="password" name="passwordRepeat" required minlength="6">
                <span class="field-error" data-role="password-error"></span>
            </label>
            <button type="submit" class="btn">Зарегистрироваться</button>
        </form>
        <p class="muted">Уже есть аккаунт? <a href="${ctx}/signIn">Войти</a></p>
    </div>
    <c:remove var="formName" scope="session"/>
    <c:remove var="formEmail" scope="session"/>
</t:layout>
