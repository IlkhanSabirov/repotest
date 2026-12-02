package com.interviewprep.servlets;

import com.interviewprep.models.User;
import com.interviewprep.services.SignInService;
import com.interviewprep.utils.Flash;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Optional;

@WebServlet("/signIn")
public class SignInServlet extends HttpServlet {
    private SignInService signInService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        signInService = (SignInService) config.getServletContext().getAttribute("signInService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/jsp/signIn.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        Optional<User> user;
        try {
            user = signInService.signIn(email, password);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        if (user.isPresent()) {
            User sessionUser = user.get();
            sessionUser.setPasswordHash(null);
            HttpSession httpSession = req.getSession(true);
            httpSession.setAttribute("authenticated", true);
            httpSession.setAttribute("role", sessionUser.getRole());
            httpSession.setAttribute("user", sessionUser);
            resp.sendRedirect(req.getContextPath() + "/");
        } else {
            Flash.error(req, "Неверный email или пароль");
            req.getSession().setAttribute("formEmail", email);
            resp.sendRedirect(req.getContextPath() + "/signIn");
        }
    }

}
