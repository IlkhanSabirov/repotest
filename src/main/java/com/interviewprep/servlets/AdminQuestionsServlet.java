package com.interviewprep.servlets;

import com.interviewprep.models.Question;
import com.interviewprep.models.User;
import com.interviewprep.services.LevelsService;
import com.interviewprep.services.QuestionsService;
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
import java.util.Optional;

@WebServlet("/admin/questions")
public class AdminQuestionsServlet extends HttpServlet {
    private QuestionsService questionsService;
    private TopicsService topicsService;
    private LevelsService levelsService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        questionsService = (QuestionsService) config.getServletContext().getAttribute("questionsService");
        topicsService = (TopicsService) config.getServletContext().getAttribute("topicsService");
        levelsService = (LevelsService) config.getServletContext().getAttribute("levelsService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long id = Params.parseLong(req.getParameter("id"));
        Long topicId = Params.parseLong(req.getParameter("topicId"));
        try {
            req.setAttribute("topics", topicsService.getAll());
            req.setAttribute("levels", levelsService.getAll());
            if (id == null) {
                req.setAttribute("questions", topicId == null ? questionsService.getAll() : questionsService.getByTopic(topicId));
                req.setAttribute("selectedTopicId", topicId);
                req.getRequestDispatcher("/jsp/admin/questions.jsp").forward(req, resp);
                return;
            }
            Optional<Question> question = questionsService.getById(id);
            if (!question.isPresent()) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            req.setAttribute("question", question.get());
            req.getRequestDispatcher("/jsp/admin/questionEdit.jsp").forward(req, resp);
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
        String text = req.getParameter("text");
        String answer = req.getParameter("answer");
        String redirect = "/admin/questions";
        try {
            switch (action == null ? "" : action) {
                case "create":
                    if (topicId != null) {
                        redirect = "/admin/questions?topicId=" + topicId;
                    }
                    questionsService.create(admin.getId(), topicId, levelId, text, answer);
                    Flash.success(req, "Вопрос добавлен");
                    break;
                case "update":
                    redirect = "/admin/questions?id=" + id;
                    questionsService.update(id, topicId, levelId, text, answer);
                    Flash.success(req, "Вопрос сохранён");
                    break;
                case "delete":
                    questionsService.delete(id);
                    Flash.success(req, "Вопрос удалён");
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
