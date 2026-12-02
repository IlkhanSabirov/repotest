package com.interviewprep.servlets;

import com.interviewprep.models.User;
import com.interviewprep.services.ResumeService;
import com.interviewprep.services.ValidationException;
import com.interviewprep.utils.Flash;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.IOException;

@WebServlet("/candidate/resume")
@MultipartConfig(maxFileSize = 5 * 1024 * 1024, maxRequestSize = 6 * 1024 * 1024)
public class ResumeUploadServlet extends HttpServlet {

    private ResumeService resumeService;

    @Override
    public void init(ServletConfig config) throws ServletException {
        this.resumeService = (ResumeService) config.getServletContext().getAttribute("resumeService");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("user");
        try {
            Part part = req.getPart("file");
            resumeService.saveFileToStorage(user.getId(), part.getInputStream(),
                    part.getSubmittedFileName(),
                    part.getContentType(),
                    part.getSize());
            Flash.success(req, "Резюме загружено");
        } catch (ValidationException e) {
            Flash.error(req, e.getMessage());
        } catch (IllegalStateException e) {
            Flash.error(req, "Файл больше 5 МБ");
        }
        resp.sendRedirect(req.getContextPath() + "/candidate/profile");
    }

}
