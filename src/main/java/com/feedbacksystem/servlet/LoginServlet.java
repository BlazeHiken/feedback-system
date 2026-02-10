package com.feedbacksystem.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.feedbacksystem.util.DBConnection;

public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("login.html");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || password == null) {
            response.sendRedirect("login.html?error=missing");
            return;
        }

        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT user_id, name, role FROM users WHERE email = ? AND password = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, email);
                pstmt.setString(2, password);

                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        // Login Success
                        String role = rs.getString("role");
                        System.out.println("Login Successful: User=" + rs.getString("name") + ", Role=" + role);

                        HttpSession session = request.getSession();
                        session.setAttribute("user_id", rs.getInt("user_id"));
                        session.setAttribute("name", rs.getString("name"));
                        session.setAttribute("role", role);

                        response.sendRedirect("DashboardServlet");
                    } else {
                        // Login Failed
                        System.out.println("Login Failed: Invalid email/password for " + email);
                        response.sendRedirect("login.html?error=invalid");
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Login Error: Database exception " + e.getMessage());
            response.sendRedirect("login.html?error=db");
        }
    }
}
