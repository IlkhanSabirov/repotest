package com.interviewprep.servlets;

import com.interviewprep.models.Question;
import com.interviewprep.models.Topic;
import com.interviewprep.models.User;
import com.interviewprep.services.ProgressService;
import com.interviewprep.services.QuestionsService;
import com.interviewprep.services.TopicsService;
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

@WebServlet("/topics")
public class TopicsServlet extends HttpServlet {
    private TopicsService topicsService;
    private QuestionsService questionsService;
    private ProgressService progressService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        topicsService = (TopicsService) config.getServletContext().getAttribute("topicsService");
        questionsService = (QuestionsService) config.getServletContext().getAttribute("questionsService");
        progressService = (ProgressService) config.getServletContext().getAttribute("progressService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long id = Params.parseLong(req.getParameter("id"));
        try {
            if (id == null) {
                req.setAttribute("topics", topicsService.getAll());
                req.getRequestDispatcher("/jsp/topics.jsp").forward(req, resp);
                return;
            }
            Optional<Topic> topic = topicsService.getById(id);
            if (!topic.isPresent()) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            List<Question> questions = questionsService.getByTopic(id);
            req.setAttribute("topic", topic.get());
            req.setAttribute("questions", questions);

            User user = (User) req.getSession().getAttribute("user");
            if (User.ROLE_CANDIDATE.equals(user.getRole())) {
                Map<Long, String> statuses = progressService.getStatuses(user.getId());
                req.setAttribute("statuses", statuses);
                req.setAttribute("stats", progressService.getStats(statuses, questions));
            }
            req.getRequestDispatcher("/jsp/topic.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
