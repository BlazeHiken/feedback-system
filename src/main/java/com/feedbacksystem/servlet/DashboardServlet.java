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

public class DashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private FeedbackDAO feedbackDAO;
    private UserDAO userDAO;

    public void init() {
        feedbackDAO = new FeedbackDAO();
        userDAO = new UserDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user_id") == null) {
            response.sendRedirect("login.html");
            return;
        }

        String role = (String) session.getAttribute("role");
        int userId = (int) session.getAttribute("user_id");
        System.out.println("DashboardServlet: Processing for UserID=" + userId + ", Role=" + role);

        try {
            if ("STUDENT".equals(role)) {
                // Students need: List of Teachers (for dropdown), List of their own feedbacks
                List<User> teachers = userDAO.getAllTeachers();
                List<Feedback> myFeedbacks = feedbackDAO.getFeedbacksByStudent(userId);

                request.setAttribute("teachers", teachers);
                request.setAttribute("feedbacks", myFeedbacks);
                request.getRequestDispatcher("student_dashboard.jsp").forward(request, response);

            } else if ("TEACHER".equals(role)) {
                // Teachers need: List of feedbacks directed to them (Anonymous)
                List<Feedback> receivedFeedbacks = feedbackDAO.getFeedbacksForTeacher(userId);
                request.setAttribute("feedbacks", receivedFeedbacks);
                request.getRequestDispatcher("teacher_dashboard.jsp").forward(request, response);

            } else if ("HR".equals(role)) {
                System.out.println("DashboardServlet: Forwarding to HR Dashboard");
                request.getRequestDispatcher("hr_dashboard.jsp").forward(request, response);

            } else if ("VISITOR".equals(role)) {
                System.out.println("DashboardServlet: Forwarding to Visitor Dashboard");
                request.getRequestDispatcher("visitor_dashboard.jsp").forward(request, response);

            } else if ("ADMIN".equals(role)) {
                // Admins need: All feedbacks
                List<Feedback> allFeedbacks = feedbackDAO.getAllFeedbacksForAdmin();
                request.setAttribute("feedbacks", allFeedbacks);
                request.getRequestDispatcher("admin_dashboard.jsp").forward(request, response);

            } else {
                System.out.println("DashboardServlet: Unknown role " + role + ", redirecting to login");
                response.sendRedirect("login.html");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("DashboardServlet Error: " + e.getMessage());
            throw new ServletException("Database error in DashboardServlet", e);
        }
    }
}
