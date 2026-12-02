<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<c:set var="code" value="${requestScope['javax.servlet.error.status_code']}"/>
<t:layout title="Ошибка">
    <div class="card error-box">
        <h1>
            <c:choose>
                <c:when test="${code == 403}">Нет доступа</c:when>
                <c:when test="${code == 404}">Страница не найдена</c:when>
                <c:otherwise>Что-то пошло не так</c:otherwise>
            </c:choose>
        </h1>
        <p class="muted">Код ошибки: ${code}</p>
        <a class="btn" href="${ctx}/">На главную</a>
    </div>
</t:layout>
