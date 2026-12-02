package com.interviewprep.listeners;

import com.interviewprep.repository.*;
import com.interviewprep.services.*;
import org.postgresql.ds.PGSimpleDataSource;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class CustomServletContextListener implements ServletContextListener {
    private static final String DB_USERNAME = "postgres";
    private static final String DB_PASSWORD = "";
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/interview_prep";

    @Override
    public void contextInitialized(ServletContextEvent servletContextEvent) {
        ServletContext servletContext = servletContextEvent.getServletContext();

        PGSimpleDataSource dataSource = new PGSimpleDataSource();
        dataSource.setUrl(DB_URL);
        dataSource.setUser(DB_USERNAME);
        dataSource.setPassword(DB_PASSWORD);

        UsersRepository usersRepository = new UsersRepositoryJdbcImpl(dataSource);
        LevelsRepository levelsRepository = new LevelsRepositoryJdbcImpl(dataSource);
        TopicsRepository topicsRepository = new TopicsRepositoryJdbcImpl(dataSource);
        QuestionsRepository questionsRepository = new QuestionsRepositoryJdbcImpl(dataSource);
        RoadmapsRepository roadmapsRepository = new RoadmapsRepositoryJdbcImpl(dataSource);
        ProgressRepository progressRepository = new ProgressRepositoryJdbcImpl(dataSource);
        ResumesRepository resumesRepository = new ResumesRepositoryJdbcImpl(dataSource);
        InterviewerTopicsRepository interviewerTopicsRepository = new InterviewerTopicsRepositoryJdbcImpl(dataSource);
        SlotsRepository slotsRepository = new SlotsRepositoryJdbcImpl(dataSource);
        InterviewsRepository interviewsRepository = new InterviewsRepositoryJdbcImpl(dataSource);

        SignUpService signUpService = new SignUpServiceImpl(usersRepository);
        SignInService signInService = new SignInServiceImpl(usersRepository);
        UsersService usersService = new UsersServiceImpl(usersRepository);
        LevelsService levelsService = new LevelsServiceImpl(levelsRepository);
        TopicsService topicsService = new TopicsServiceImpl(topicsRepository);
        QuestionsService questionsService = new QuestionsServiceImpl(questionsRepository);
        RoadmapsService roadmapsService = new RoadmapsServiceImpl(roadmapsRepository, questionsRepository);
        ProgressService progressService = new ProgressServiceImpl(progressRepository, questionsRepository);
        ResumeService resumeService = new ResumeServiceImpl(resumesRepository, interviewsRepository);
        InterviewerTopicsService interviewerTopicsService =
                new InterviewerTopicsServiceImpl(interviewerTopicsRepository, usersRepository);
        SlotsService slotsService = new SlotsServiceImpl(slotsRepository, interviewerTopicsRepository);
        InterviewsService interviewsService = new InterviewsServiceImpl(interviewsRepository, slotsRepository);

        servletContext.setAttribute("usersRepository", usersRepository);
        servletContext.setAttribute("levelsRepository", levelsRepository);
        servletContext.setAttribute("topicsRepository", topicsRepository);
        servletContext.setAttribute("questionsRepository", questionsRepository);
        servletContext.setAttribute("roadmapsRepository", roadmapsRepository);
        servletContext.setAttribute("progressRepository", progressRepository);
        servletContext.setAttribute("resumesRepository", resumesRepository);
        servletContext.setAttribute("interviewerTopicsRepository", interviewerTopicsRepository);
        servletContext.setAttribute("slotsRepository", slotsRepository);
        servletContext.setAttribute("interviewsRepository", interviewsRepository);
        servletContext.setAttribute("signUpService", signUpService);
        servletContext.setAttribute("signInService", signInService);
        servletContext.setAttribute("usersService", usersService);
        servletContext.setAttribute("levelsService", levelsService);
        servletContext.setAttribute("topicsService", topicsService);
        servletContext.setAttribute("questionsService", questionsService);
        servletContext.setAttribute("roadmapsService", roadmapsService);
        servletContext.setAttribute("progressService", progressService);
        servletContext.setAttribute("resumeService", resumeService);
        servletContext.setAttribute("interviewerTopicsService", interviewerTopicsService);
        servletContext.setAttribute("slotsService", slotsService);
        servletContext.setAttribute("interviewsService", interviewsService);
    }

    @Override
    public void contextDestroyed(ServletContextEvent servletContextEvent) {

    }
}
