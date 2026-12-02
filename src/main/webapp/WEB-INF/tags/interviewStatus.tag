<%@ tag pageEncoding="UTF-8" description="Бейдж статуса собеседования" %>
<%@ attribute name="status" required="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:choose>
    <c:when test="${status == 'SCHEDULED'}"><span class="badge status-LEARNING">Запланировано</span></c:when>
    <c:when test="${status == 'COMPLETED'}"><span class="badge status-LEARNED">Проведено</span></c:when>
    <c:when test="${status == 'CANCELLED'}"><span class="badge status-CANCELLED">Отменено</span></c:when>
    <c:otherwise><span class="badge status-NEW">Свободен</span></c:otherwise>
</c:choose>
