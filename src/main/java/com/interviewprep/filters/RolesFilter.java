package com.interviewprep.filters;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Objects;

@WebFilter(filterName = "rolesFilter", urlPatterns = "/*")
public class RolesFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {

    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        HttpSession session = request.getSession();

        String role = (String) session.getAttribute("role");
        String path = request.getRequestURI().substring(request.getContextPath().length());

        String requiredRole = null;
        if (path.startsWith("/admin/")) {
            requiredRole = "ADMIN";
        } else if (path.startsWith("/interviewer/")) {
            requiredRole = "INTERVIEWER";
        } else if (path.startsWith("/candidate/")) {
            requiredRole = "CANDIDATE";
        }

        if (requiredRole == null || Objects.equals(role, requiredRole)) {
            filterChain.doFilter(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
        }
    }

    @Override
    public void destroy() {

    }
}
