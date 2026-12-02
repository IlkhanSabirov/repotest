package com.interviewprep.servlets;

import com.interviewprep.dto.SignUpForm;
import com.interviewprep.services.SignUpService;
import com.interviewprep.services.ValidationException;
import com.interviewprep.utils.Flash;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/signUp")
public class SignUpServlet extends HttpServlet {
    private SignUpService signUpService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        signUpService = (SignUpService) config.getServletContext().getAttribute("signUpService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/jsp/signUp.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        SignUpForm signUpForm = SignUpForm.builder()
                .name(req.getParameter("name"))
                .email(req.getParameter("email"))
                .password(req.getParameter("password"))
                .passwordRepeat(req.getParameter("passwordRepeat"))
                .build();

        try {
            signUpService.signUp(signUpForm);
            Flash.success(req, "Регистрация прошла успешно, теперь войдите");
            resp.sendRedirect(req.getContextPath() + "/signIn");
        } catch (ValidationException e) {
            Flash.error(req, e.getMessage());

            req.getSession().setAttribute("formName", signUpForm.getName());
            req.getSession().setAttribute("formEmail", signUpForm.getEmail());
            resp.sendRedirect(req.getContextPath() + "/signUp");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
