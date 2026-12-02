<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<t:layout title="Профиль">
    <h1>Профиль: <c:out value="${sessionScope.user.name}"/></h1>

    <section class="card">
        <h2>Общий прогресс</h2>
        <t:progressBar learned="${learnedQuestions}" total="${totalQuestions}" percent="${totalPercent}"/>
        <c:if test="${not empty topicsProgress}">
            <table class="table">
                <tr><th>Тема</th><th>Выучено</th><th class="col-wide">Прогресс</th></tr>
                <c:forEach items="${topicsProgress}" var="tp">
                    <tr>
                        <td><a href="${ctx}/topics?id=${tp.topicId}"><c:out value="${tp.topicName}"/></a></td>
                        <td>${tp.learned} / ${tp.total}</td>
                        <td>
                            <div class="progress-track"><div class="progress-fill" style="width: ${tp.percent}%"></div></div>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </c:if>
    </section>

    <section class="card">
        <h2>Резюме</h2>
        <c:choose>
            <c:when test="${not empty resume}">
                <p>Загружено: <a href="${ctx}/resume?userId=${sessionScope.user.id}" target="_blank"><c:out value="${resume.originalFileName}"/></a></p>
            </c:when>
            <c:otherwise>
                <p class="muted">Резюме ещё не загружено. Интервьюер увидит его, когда вы запишетесь на слот.</p>
            </c:otherwise>
        </c:choose>
        <form action="${ctx}/candidate/resume" method="post" enctype="multipart/form-data" class="form form-row" data-role="once">
            <input type="file" name="file" required accept=".pdf,.doc,.docx" data-role="resume-input" data-max-size="5242880">
            <button type="submit" class="btn">${empty resume ? 'Загрузить' : 'Заменить'}</button>
            <span class="field-error" data-role="file-error"></span>
        </form>
        <p class="muted small">PDF, DOC или DOCX, до 5 МБ.</p>
    </section>
</t:layout>