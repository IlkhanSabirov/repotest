<%@ tag pageEncoding="UTF-8" description="Статус изучения вопроса" %>
<%@ attribute name="status" required="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:choose>
    <c:when test="${status == 'LEARNED'}">Выучил</c:when>
    <c:when test="${status == 'LEARNING'}">Изучаю</c:when>
    <c:otherwise>Не изучал</c:otherwise>
</c:choose>
