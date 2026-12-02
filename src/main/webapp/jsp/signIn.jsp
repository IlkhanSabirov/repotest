<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<t:layout title="Вход">
    <div class="auth-box card">
        <h1>Вход</h1>
        <form action="${ctx}/signIn" method="post" class="form" data-role="once">
            <label>Email
                <input type="email" name="email" required maxlength="255" value="<c:out value='${sessionScope.formEmail}'/>">
            </label>
            <label>Пароль
                <input type="password" name="password" required>
            </label>
            <button type="submit" class="btn">Войти</button>
        </form>
        <p class="muted">Нет аккаунта? <a href="${ctx}/signUp">Зарегистрироваться</a></p>
    </div>
    <c:remove var="formEmail" scope="session"/>
</t:layout>
