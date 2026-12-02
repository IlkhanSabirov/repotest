<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<t:layout title="Пользователи">
    <h1>Пользователи</h1>
    <table class="table">
        <tr><th>ID</th><th>Имя</th><th>Email</th><th>Роль</th><th></th></tr>
        <c:forEach items="${users}" var="u">
            <tr>
                <td>${u.id}</td>
                <td><c:out value="${u.name}"/></td>
                <td><c:out value="${u.email}"/></td>
                <td>
                    <c:choose>
                        <c:when test="${u.id == sessionScope.user.id}">
                            <t:roleName role="${u.role}"/> (вы)
                        </c:when>
                        <c:otherwise>
                            <form action="${ctx}/admin/users" method="post" class="inline-form" data-role="once">
                                <input type="hidden" name="action" value="role">
                                <input type="hidden" name="userId" value="${u.id}">
                                <select name="role" data-role="auto-submit">
                                    <option value="CANDIDATE" ${u.role == 'CANDIDATE' ? 'selected' : ''}>Кандидат</option>
                                    <option value="INTERVIEWER" ${u.role == 'INTERVIEWER' ? 'selected' : ''}>Интервьюер</option>
                                    <option value="ADMIN" ${u.role == 'ADMIN' ? 'selected' : ''}>Админ</option>
                                </select>
                                <noscript><button type="submit" class="btn btn-small">OK</button></noscript>
                            </form>
                        </c:otherwise>
                    </c:choose>
                </td>
                <td class="actions">
                    <c:if test="${u.role == 'INTERVIEWER'}">
                        <a class="btn btn-small btn-ghost" href="${ctx}/admin/users?id=${u.id}">Темы</a>
                    </c:if>
                    <c:if test="${u.id != sessionScope.user.id}">
                        <form action="${ctx}/admin/users" method="post" class="inline-form"
                              data-role="once" data-confirm="Удалить пользователя?">
                            <input type="hidden" name="action" value="delete">
                            <input type="hidden" name="userId" value="${u.id}">
                            <button type="submit" class="btn btn-small btn-danger">Удалить</button>
                        </form>
                    </c:if>
                </td>
            </tr>
        </c:forEach>
    </table>
</t:layout>
