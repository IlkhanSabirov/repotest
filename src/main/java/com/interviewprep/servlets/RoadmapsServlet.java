package com.interviewprep.servlets;

import com.interviewprep.models.Question;
import com.interviewprep.models.Roadmap;
import com.interviewprep.models.User;
import com.interviewprep.services.ProgressService;
import com.interviewprep.services.QuestionsService;
import com.interviewprep.services.RoadmapsService;
import com.interviewprep.utils.Params;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@WebServlet("/roadmaps")
public class RoadmapsServlet extends HttpServlet {
    private RoadmapsService roadmapsService;
    private QuestionsService questionsService;
    private ProgressService progressService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        roadmapsService = (RoadmapsService) config.getServletContext().getAttribute("roadmapsService");
        questionsService = (QuestionsService) config.getServletContext().getAttribute("questionsService");
        progressService = (ProgressService) config.getServletContext().getAttribute("progressService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long id = Params.parseLong(req.getParameter("id"));
        try {
            if (id == null) {
                req.setAttribute("roadmaps", roadmapsService.getAll());
                req.getRequestDispatcher("/jsp/roadmaps.jsp").forward(req, resp);
                return;
            }
            Optional<Roadmap> roadmap = roadmapsService.getById(id);
            if (!roadmap.isPresent()) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            List<Question> questions = questionsService.getByRoadmap(id);
            req.setAttribute("roadmap", roadmap.get());
            req.setAttribute("questions", questions);

            User user = (User) req.getSession().getAttribute("user");
            if (User.ROLE_CANDIDATE.equals(user.getRole())) {
                Map<Long, String> statuses = progressService.getStatuses(user.getId());
                req.setAttribute("statuses", statuses);
                req.setAttribute("stats", progressService.getStats(statuses, questions));
            }
            req.getRequestDispatcher("/jsp/roadmap.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
