package com.feedbacksystem.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.feedbacksystem.dao.FeedbackDAO;
import com.feedbacksystem.dao.UserDAO;
import com.feedbacksystem.model.Feedback;
import com.feedbacksystem.model.User;

public class FeedbackServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private FeedbackDAO feedbackDAO;
    private UserDAO userDAO;

    public void init() {
        feedbackDAO = new FeedbackDAO();
        userDAO = new UserDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("new".equals(action)) {
            try {
                List<User> teachers = userDAO.getAllTeachers();
                request.setAttribute("teachers", teachers);
                request.getRequestDispatcher("add_feedback.jsp").forward(request, response);
            } catch (SQLException e) {
                throw new ServletException(e);
            }
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user_id") == null) {
            response.sendRedirect("login.html");
            return;
        }

        try {
            if ("submit".equals(action)) {
                // Submit new feedback (Student)
                int userId = (int) session.getAttribute("user_id");
                int teacherId = Integer.parseInt(request.getParameter("teacher_id"));
                String feedbackType = request.getParameter("feedback_type");
                String content = request.getParameter("content");

                Feedback fb = new Feedback();
                fb.setUserId(userId);
                fb.setTargetTeacherId(teacherId);
                fb.setFeedbackType(feedbackType);
                fb.setContent(content);

                feedbackDAO.saveFeedback(fb);
                response.sendRedirect("DashboardServlet");

            } else if ("update_visibility".equals(action)) {
                // Update visibility (Admin)
                String role = (String) session.getAttribute("role");
                if ("ADMIN".equals(role)) {
                    int feedbackId = Integer.parseInt(request.getParameter("feedback_id"));
                    String status = request.getParameter("status"); // PUBLIC or HIDDEN
                    feedbackDAO.updateVisibility(feedbackId, status);
                    response.sendRedirect("DashboardServlet");
                } else {
                    response.sendError(HttpServletResponse.SC_FORBIDDEN);
                }
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
