<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<t:layout title="Темы">
    <h1>Темы</h1>
    <c:if test="${empty topics}">
        <p class="muted">Тем пока нет.</p>
    </c:if>
    <div class="grid grid-3">
        <c:forEach items="${topics}" var="topic">
            <a class="card card-link" href="${ctx}/topics?id=${topic.id}">
                <h3><c:out value="${topic.name}"/></h3>
                <p class="muted"><c:out value="${topic.description}"/></p>
            </a>
        </c:forEach>
    </div>
</t:layout>
