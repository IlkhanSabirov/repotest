package com.interviewprep.servlets;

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

@WebServlet("/admin/users")
public class AdminUsersServlet extends HttpServlet {
    private UsersService usersService;
    private InterviewerTopicsService interviewerTopicsService;
    private TopicsService topicsService;
    private LevelsService levelsService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        usersService = (UsersService) config.getServletContext().getAttribute("usersService");
        interviewerTopicsService = (InterviewerTopicsService) config.getServletContext().getAttribute("interviewerTopicsService");
        topicsService = (TopicsService) config.getServletContext().getAttribute("topicsService");
        levelsService = (LevelsService) config.getServletContext().getAttribute("levelsService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long id = Params.parseLong(req.getParameter("id"));
        try {
            if (id == null) {
                req.setAttribute("users", usersService.getAll());
                req.getRequestDispatcher("/jsp/admin/users.jsp").forward(req, resp);
                return;
            }
            Optional<User> interviewer = usersService.getById(id);
            if (!interviewer.isPresent()) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            req.setAttribute("interviewer", interviewer.get());
            req.setAttribute("interviewerTopics", interviewerTopicsService.getByInterviewer(id));
            req.setAttribute("topics", topicsService.getAll());
            req.setAttribute("levels", levelsService.getAll());
            req.getRequestDispatcher("/jsp/admin/interviewerTopics.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User admin = (User) req.getSession().getAttribute("user");
        String action = req.getParameter("action");
        Long userId = Params.parseLong(req.getParameter("userId"));
        String redirect = "/admin/users";
        try {
            if (userId == null) {
                throw new ValidationException("Пользователь не найден");
            }
            switch (action == null ? "" : action) {
                case "role":
                    usersService.changeRole(admin.getId(), userId, req.getParameter("role"));
                    Flash.success(req, "Роль изменена");
                    break;
                case "delete":
                    usersService.delete(admin.getId(), userId);
                    Flash.success(req, "Пользователь удалён");
                    break;
                case "assignTopic":
                    redirect = "/admin/users?id=" + userId;
                    interviewerTopicsService.assign(userId,
                            Params.parseLong(req.getParameter("topicId")),
                            Params.parseLong(req.getParameter("levelId")));
                    Flash.success(req, "Тема назначена");
                    break;
                case "removeTopic":
                    redirect = "/admin/users?id=" + userId;
                    interviewerTopicsService.remove(userId, Params.parseLong(req.getParameter("topicId")));
                    Flash.success(req, "Тема снята");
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
