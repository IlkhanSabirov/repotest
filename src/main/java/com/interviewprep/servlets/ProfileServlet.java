package com.interviewprep.servlets;

import com.interviewprep.dto.TopicProgress;
import com.interviewprep.models.User;
import com.interviewprep.services.ProgressService;
import com.interviewprep.services.ResumeService;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/candidate/profile")
public class ProfileServlet extends HttpServlet {
    private ProgressService progressService;
    private ResumeService resumeService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        progressService = (ProgressService) config.getServletContext().getAttribute("progressService");
        resumeService = (ResumeService) config.getServletContext().getAttribute("resumeService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        try {
            List<TopicProgress> topicsProgress = progressService.getTopicsProgress(user.getId());
            int total = 0;
            int learned = 0;
            for (TopicProgress topicProgress : topicsProgress) {
                total += topicProgress.getTotal();
                learned += topicProgress.getLearned();
            }
            req.setAttribute("topicsProgress", topicsProgress);
            req.setAttribute("totalQuestions", total);
            req.setAttribute("learnedQuestions", learned);
            req.setAttribute("totalPercent", total == 0 ? 0 : learned * 100 / total);
            req.setAttribute("resume", resumeService.getFileInfo(user.getId()));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        req.getRequestDispatcher("/jsp/candidate/profile.jsp").forward(req, resp);
    }

}
