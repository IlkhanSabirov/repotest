package com.interviewprep.servlets;

import com.interviewprep.models.User;
import com.interviewprep.services.InterviewerTopicsService;
import com.interviewprep.services.LevelsService;
import com.interviewprep.services.SlotsService;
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

@WebServlet("/interviewer/slots")
public class InterviewerSlotsServlet extends HttpServlet {
    private SlotsService slotsService;
    private InterviewerTopicsService interviewerTopicsService;
    private LevelsService levelsService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        slotsService = (SlotsService) config.getServletContext().getAttribute("slotsService");
        interviewerTopicsService = (InterviewerTopicsService) config.getServletContext().getAttribute("interviewerTopicsService");
        levelsService = (LevelsService) config.getServletContext().getAttribute("levelsService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        try {
            req.setAttribute("slots", slotsService.getByInterviewer(user.getId()));
            req.setAttribute("myTopics", interviewerTopicsService.getByInterviewer(user.getId()));
            req.setAttribute("levels", levelsService.getAll());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        req.getRequestDispatcher("/jsp/interviewer/slots.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        try {
            slotsService.create(user.getId(),
                    Params.parseLong(req.getParameter("topicId")),
                    Params.parseLong(req.getParameter("levelId")),
                    req.getParameter("startTime"),
                    req.getParameter("endTime"));
            Flash.success(req, "Слот создан");
        } catch (ValidationException e) {
            Flash.error(req, e.getMessage());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        resp.sendRedirect(req.getContextPath() + "/interviewer/slots");
    }

}
