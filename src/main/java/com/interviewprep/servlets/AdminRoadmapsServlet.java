package com.interviewprep.servlets;

import com.interviewprep.models.Roadmap;
import com.interviewprep.models.User;
import com.interviewprep.services.*;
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
import java.util.Optional;

@WebServlet("/admin/roadmaps")
public class AdminRoadmapsServlet extends HttpServlet {
    private RoadmapsService roadmapsService;
    private QuestionsService questionsService;
    private TopicsService topicsService;
    private LevelsService levelsService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        roadmapsService = (RoadmapsService) config.getServletContext().getAttribute("roadmapsService");
        questionsService = (QuestionsService) config.getServletContext().getAttribute("questionsService");
        topicsService = (TopicsService) config.getServletContext().getAttribute("topicsService");
        levelsService = (LevelsService) config.getServletContext().getAttribute("levelsService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long id = Params.parseLong(req.getParameter("id"));
        try {
            req.setAttribute("topics", topicsService.getAll());
            req.setAttribute("levels", levelsService.getAll());
            if (id == null) {
                req.setAttribute("roadmaps", roadmapsService.getAll());
                req.getRequestDispatcher("/jsp/admin/roadmaps.jsp").forward(req, resp);
                return;
            }
            Optional<Roadmap> roadmap = roadmapsService.getById(id);
            if (!roadmap.isPresent()) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            req.setAttribute("roadmap", roadmap.get());
            req.setAttribute("roadmapQuestions", questionsService.getByRoadmap(id));
            req.setAttribute("availableQuestions", questionsService.getNotInRoadmap(roadmap.get().getTopicId(), id));
            req.getRequestDispatcher("/jsp/admin/roadmapEdit.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User admin = (User) req.getSession().getAttribute("user");
        String action = req.getParameter("action");
        Long id = Params.parseLong(req.getParameter("id"));
        Long topicId = Params.parseLong(req.getParameter("topicId"));
        Long levelId = Params.parseLong(req.getParameter("levelId"));
        String name = req.getParameter("name");
        String description = Params.trim(req.getParameter("description"));
        String redirect = "/admin/roadmaps?id=" + id;
        try {
            switch (action == null ? "" : action) {
                case "create":
                    redirect = "/admin/roadmaps";
                    roadmapsService.create(admin.getId(), topicId, levelId, name, description);
                    Flash.success(req, "Роадмап создан");
                    break;
                case "update":
                    roadmapsService.update(id, topicId, levelId, name, description);
                    Flash.success(req, "Роадмап сохранён");
                    break;
                case "delete":
                    redirect = "/admin/roadmaps";
                    roadmapsService.delete(id);
                    Flash.success(req, "Роадмап удалён");
                    break;
                case "addQuestion":
                    roadmapsService.addQuestion(id, Params.parseLong(req.getParameter("questionId")));
                    Flash.success(req, "Вопрос добавлен в роадмап");
                    break;
                case "removeQuestion":
                    roadmapsService.removeQuestion(id, Params.parseLong(req.getParameter("questionId")));
                    Flash.success(req, "Вопрос убран из роадмапа");
                    break;
                default:
                    throw new ValidationException("Неизвестное действие");
            }
        } catch (ValidationException e) {
            Flash.error(req, e.getMessage());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        resp.sendRedirect(req.getContextPath() + redirect);
    }

}
