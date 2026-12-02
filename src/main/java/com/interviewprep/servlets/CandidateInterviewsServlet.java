package com.interviewprep.servlets;

import com.interviewprep.models.User;
import com.interviewprep.services.InterviewsService;
import com.interviewprep.services.ValidationException;
import com.interviewprep.utils.Flash;
import com.interviewprep.utils.Params;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/candidate/interviews")
public class CandidateInterviewsServlet extends HttpServlet {
    private InterviewsService interviewsService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        interviewsService = (InterviewsService) config.getServletContext().getAttribute("interviewsService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        try {
            req.setAttribute("interviews", interviewsService.getByCandidate(user.getId()));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        req.getRequestDispatcher("/jsp/candidate/interviews.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        try {
            interviewsService.cancel(user.getId(), Params.parseLong(req.getParameter("interviewId")));
            Flash.success(req, "Запись отменена");
        } catch (ValidationException e) {
            Flash.error(req, e.getMessage());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        resp.sendRedirect(req.getContextPath() + "/candidate/interviews");
    }

}
