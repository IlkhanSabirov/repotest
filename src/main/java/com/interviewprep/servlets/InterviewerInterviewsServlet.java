package com.interviewprep.servlets;

import com.interviewprep.models.User;
import com.interviewprep.services.InterviewsService;
import com.interviewprep.services.LevelsService;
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

@WebServlet("/interviewer/interviews")
public class InterviewerInterviewsServlet extends HttpServlet {
    private InterviewsService interviewsService;
    private LevelsService levelsService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        interviewsService = (InterviewsService) config.getServletContext().getAttribute("interviewsService");
        levelsService = (LevelsService) config.getServletContext().getAttribute("levelsService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        try {
            req.setAttribute("interviews", interviewsService.getByInterviewer(user.getId()));
            req.setAttribute("levels", levelsService.getAll());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        req.getRequestDispatcher("/jsp/interviewer/interviews.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        try {
            interviewsService.complete(user.getId(),
                    Params.parseLong(req.getParameter("interviewId")),
                    Params.parseLong(req.getParameter("levelId")),
                    req.getParameter("feedback"));
            Flash.success(req, "Результат сохранён");
        } catch (ValidationException e) {
            Flash.error(req, e.getMessage());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        resp.sendRedirect(req.getContextPath() + "/interviewer/interviews");
    }

}
