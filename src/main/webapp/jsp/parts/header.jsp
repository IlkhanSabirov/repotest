<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<c:set var="user" value="${sessionScope.user}"/>
<header class="site-header">
    <div class="container header-inner">
        <a class="logo" href="${ctx}/">Interview<span>Prep</span></a>
        <nav class="nav">
            <c:if test="${not empty user}">
                <a href="${ctx}/topics">Темы</a>
                <a href="${ctx}/roadmaps">Роадмапы</a>
                <c:if test="${user.role == 'CANDIDATE'}">
                    <a href="${ctx}/candidate/profile">Профиль</a>
                    <a href="${ctx}/candidate/slots">Записаться</a>
                    <a href="${ctx}/candidate/interviews">Мои собеседования</a>
                </c:if>
                <c:if test="${user.role == 'INTERVIEWER'}">
                    <a href="${ctx}/interviewer/slots">Мои слоты</a>
                    <a href="${ctx}/interviewer/interviews">Кандидаты</a>
                </c:if>
                <c:if test="${user.role == 'ADMIN'}">
                    <a href="${ctx}/admin/users">Пользователи</a>
                    <a href="${ctx}/admin/topics">Темы ⚙</a>
                    <a href="${ctx}/admin/questions">Вопросы ⚙</a>
                    <a href="${ctx}/admin/roadmaps">Роадмапы ⚙</a>
                </c:if>
            </c:if>
        </nav>
        <div class="header-user">
            <c:choose>
                <c:when test="${not empty user}">
                    <span class="user-name"><c:out value="${user.name}"/> <t:roleName role="${user.role}"/></span>
                    <form action="${ctx}/logout" method="post" class="inline-form">
                        <button type="submit" class="btn btn-small btn-ghost">Выйти</button>
                    </form>
                </c:when>
                <c:otherwise>
                    <a class="btn btn-small btn-ghost" href="${ctx}/signIn">Вход</a>
                    <a class="btn btn-small" href="${ctx}/signUp">Регистрация</a>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</header>
