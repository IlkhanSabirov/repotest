<%@ tag pageEncoding="UTF-8" description="Название роли" %>
<%@ attribute name="role" required="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:choose>
    <c:when test="${role == 'ADMIN'}">Админ</c:when>
    <c:when test="${role == 'INTERVIEWER'}">Интервьюер</c:when>
    <c:otherwise>Кандидат</c:otherwise>
</c:choose>
