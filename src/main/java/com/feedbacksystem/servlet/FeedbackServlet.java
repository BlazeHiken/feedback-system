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
        HttpSession session = request.getSession(false);

        if ("new".equals(action)) {
            if (session == null || session.getAttribute("role") == null) {
                response.sendRedirect("login.html");
                return;
            }

            try {
                String role = (String) session.getAttribute("role");
                System.out.println("FeedbackServlet: Fetching questions for role=" + role);

                // Fetch dynamic questions for this role
                List<com.feedbacksystem.model.Question> questions = feedbackDAO.getQuestionsByRole(role);
                System.out.println("FeedbackServlet: Fetched " + questions.size() + " questions.");
                request.setAttribute("questions", questions);

                // Fetch teachers only if role is STUDENT (or maybe others if required)
                // For now, let's keep it simple: Everyone can optionally select a teacher?
                // Or maybe only students? The prompt implied different questions, but didn't
                // say only students target teachers.
                // However, "Target Teacher" is usually a student thing.
                // Let's pass teachers list for everyone for now, the JSP can decide to show it
                // or not.
                List<User> teachers = userDAO.getAllTeachers();
                request.setAttribute("teachers", teachers);

                request.getRequestDispatcher("add_feedback.jsp").forward(request, response);
            } catch (SQLException e) {
                e.printStackTrace();
                System.err.println("FeedbackServlet Error in doGet: " + e.getMessage());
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
                // Submit new feedback
                int userId = (int) session.getAttribute("user_id");

                int teacherId = 0;
                String teacherIdStr = request.getParameter("teacher_id");
                if (teacherIdStr != null && !teacherIdStr.isEmpty()) {
                    teacherId = Integer.parseInt(teacherIdStr);
                }

                String feedbackType = request.getParameter("feedback_type");
                String content = request.getParameter("content");

                Feedback fb = new Feedback();
                fb.setUserId(userId);
                fb.setTargetTeacherId(teacherId); // 0 means no teacher
                fb.setFeedbackType(feedbackType);
                fb.setContent(content);

                // Collect Ratings
                java.util.Map<Integer, Integer> ratings = new java.util.HashMap<>();
                java.util.Enumeration<String> paramNames = request.getParameterNames();
                while (paramNames.hasMoreElements()) {
                    String paramName = paramNames.nextElement();
                    if (paramName.startsWith("question_")) {
                        String questionIdStr = paramName.substring("question_".length());
                        int questionId = Integer.parseInt(questionIdStr);
                        int ratingValue = Integer.parseInt(request.getParameter(paramName));
                        ratings.put(questionId, ratingValue);
                    }
                }

                feedbackDAO.saveFeedback(fb, ratings);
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
