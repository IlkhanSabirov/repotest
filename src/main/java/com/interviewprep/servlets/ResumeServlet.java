package com.interviewprep.servlets;

import com.interviewprep.models.Resume;
import com.interviewprep.models.User;
import com.interviewprep.services.ResumeService;
import com.interviewprep.utils.Params;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;

@WebServlet("/resume")
public class ResumeServlet extends HttpServlet {

    private ResumeService resumeService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        this.resumeService = (ResumeService) config.getServletContext().getAttribute("resumeService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Long userId = Params.parseLong(req.getParameter("userId"));
        User viewer = (User) req.getSession().getAttribute("user");
        try {
            if (userId == null || !resumeService.canView(viewer, userId)) {
                resp.sendError(HttpServletResponse.SC_FORBIDDEN);
                return;
            }
            // получили инфу о загруженном файле
            Resume fileInfo = resumeService.getFileInfo(userId);
            if (fileInfo == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            // в ответ указали тип данных
            resp.setContentType(fileInfo.getType());
            // в ответ указали размер данных
            resp.setContentLength(fileInfo.getSize().intValue());
            // в ответ указали оригинальное название файла
            String encodedName = URLEncoder.encode(fileInfo.getOriginalFileName(), StandardCharsets.UTF_8.name()).replace("+", "%20");
            resp.setHeader("Content-Disposition", "filename*=UTF-8''" + encodedName);
            // записали в ответ сам файл (данные файла)
            resumeService.writeFileFromStorage(userId, resp.getOutputStream());
            // очистка буфера
            resp.flushBuffer();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}