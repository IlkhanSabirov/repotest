<%@ tag pageEncoding="UTF-8" description="Полоса прогресса изучения" %>
<%@ attribute name="learned" required="true" type="java.lang.Integer" %>
<%@ attribute name="total" required="true" type="java.lang.Integer" %>
<%@ attribute name="percent" required="true" type="java.lang.Integer" %>
<%@ attribute name="learning" type="java.lang.Integer" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div class="progress" data-role="progress">
    <div class="progress-info">
        <span>Выучено <b data-role="progress-learned">${learned}</b> из <b data-role="progress-total">${total}</b></span>
        <span class="progress-percent" data-role="progress-percent">${percent}%</span>
    </div>
    <div class="progress-track">
        <div class="progress-fill" data-role="progress-fill" style="width: ${percent}%"></div>
    </div>
    <c:if test="${learning != null}">
        <div class="progress-sub">В процессе: <b data-role="progress-learning">${learning}</b></div>
    </c:if>
</div>
