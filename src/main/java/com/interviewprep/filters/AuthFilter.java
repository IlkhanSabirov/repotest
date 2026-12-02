package com.interviewprep.filters;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter(filterName = "authFilter", urlPatterns = "/*")
public class AuthFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {

    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        HttpSession session = request.getSession();

        String path = request.getRequestURI().substring(request.getContextPath().length());

        if (path.startsWith("/jsp/")) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        Boolean isAuthenticated = false;
        Boolean sessionExist = session != null;
        Boolean isLoginPage = path.equals("/signIn") || path.equals("/signUp");
        Boolean isPublicPage = path.isEmpty() || path.equals("/") || path.startsWith("/css/") || path.startsWith("/js/");

        if (sessionExist) {
            isAuthenticated = (Boolean) session.getAttribute("authenticated");
            if (isAuthenticated == null) {
                isAuthenticated = false;
            }
        }

        if (isAuthenticated && !isLoginPage || !isAuthenticated && (isLoginPage || isPublicPage)) {
            filterChain.doFilter(request, response);
        } else if (isAuthenticated && isLoginPage) {
            response.sendRedirect(request.getContextPath() + "/");
        } else {
            response.sendRedirect(request.getContextPath() + "/signIn");
        }
    }

    @Override
    public void destroy() {

    }
}
