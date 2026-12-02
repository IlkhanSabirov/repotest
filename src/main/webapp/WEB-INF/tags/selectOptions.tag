<%@ tag pageEncoding="UTF-8" description="Пункты выпадающего списка" %>
<%@ attribute name="items" type="java.util.Collection" required="true" %>
<%@ attribute name="selected" type="java.lang.Object" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:forEach items="${items}" var="item">
    <option value="${item.id}" ${item.id == selected ? 'selected' : ''}><c:out value="${item.name}"/></option>
</c:forEach>
