package com.interviewprep.servlets;

import com.interviewprep.models.Topic;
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

@WebServlet("/admin/topics")
public class AdminTopicsServlet extends HttpServlet {
    private TopicsService topicsService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        topicsService = (TopicsService) config.getServletContext().getAttribute("topicsService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long id = Params.parseLong(req.getParameter("id"));
        try {
            if (id == null) {
                req.setAttribute("topics", topicsService.getAll());
                req.getRequestDispatcher("/jsp/admin/topics.jsp").forward(req, resp);
                return;
            }
            Optional<Topic> topic = topicsService.getById(id);
            if (!topic.isPresent()) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            req.setAttribute("topic", topic.get());
            req.getRequestDispatcher("/jsp/admin/topicEdit.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        Long id = Params.parseLong(req.getParameter("id"));
        String name = req.getParameter("name");
        String description = Params.trim(req.getParameter("description"));
        String redirect = "/admin/topics";
        try {
            switch (action == null ? "" : action) {
                case "create":
                    topicsService.create(name, description);
                    Flash.success(req, "Тема создана");
                    break;
                case "update":
                    redirect = "/admin/topics?id=" + id;
                    topicsService.update(id, name, description);
                    Flash.success(req, "Тема сохранена");
                    break;
                case "delete":
                    topicsService.delete(id);
                    Flash.success(req, "Тема удалена");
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
