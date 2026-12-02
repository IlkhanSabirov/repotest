package com.interviewprep.servlets;

import com.interviewprep.models.User;
import com.interviewprep.services.InterviewsService;
import com.interviewprep.services.SlotsService;
import com.interviewprep.services.TopicsService;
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

@WebServlet("/candidate/slots")
public class CandidateSlotsServlet extends HttpServlet {
    private SlotsService slotsService;
    private TopicsService topicsService;
    private InterviewsService interviewsService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        slotsService = (SlotsService) config.getServletContext().getAttribute("slotsService");
        topicsService = (TopicsService) config.getServletContext().getAttribute("topicsService");
        interviewsService = (InterviewsService) config.getServletContext().getAttribute("interviewsService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long topicId = Params.parseLong(req.getParameter("topicId"));
        try {
            req.setAttribute("slots", slotsService.getFree(topicId));
            req.setAttribute("topics", topicsService.getAll());
            req.setAttribute("selectedTopicId", topicId);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        req.getRequestDispatcher("/jsp/candidate/slots.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        try {
            interviewsService.book(user.getId(), Params.parseLong(req.getParameter("slotId")));
            Flash.success(req, "Вы записаны на собеседование");
            resp.sendRedirect(req.getContextPath() + "/candidate/interviews");
        } catch (ValidationException e) {
            Flash.error(req, e.getMessage());
            resp.sendRedirect(req.getContextPath() + "/candidate/slots");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
