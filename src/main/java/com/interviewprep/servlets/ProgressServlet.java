package com.interviewprep.servlets;

import com.interviewprep.dto.ProgressRequest;
import com.interviewprep.dto.ProgressStats;
import com.interviewprep.models.User;
import com.interviewprep.services.ProgressService;
import com.interviewprep.services.ValidationException;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Collections;

@WebServlet("/candidate/progress")
public class ProgressServlet extends HttpServlet {

    private ProgressService progressService;
    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void init(ServletConfig config) throws ServletException {
        progressService = (ProgressService) config.getServletContext().getAttribute("progressService");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        resp.setContentType("application/json");
        try {
            ProgressRequest progressRequest = objectMapper.readValue(req.getReader(), ProgressRequest.class);
            ProgressStats stats = progressService.updateStatus(user.getId(), progressRequest);
            resp.getWriter().println(objectMapper.writeValueAsString(stats));
        } catch (ValidationException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().println(objectMapper.writeValueAsString(Collections.singletonMap("error", e.getMessage())));
        } catch (JacksonException e) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            resp.getWriter().println(objectMapper.writeValueAsString(Collections.singletonMap("error", "Некорректный запрос")));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
