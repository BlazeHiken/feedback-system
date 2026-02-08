package com.feedbacksystem.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.feedbacksystem.model.User;
import com.feedbacksystem.util.DBConnection;

public class UserDAO {

    public List<User> getAllTeachers() throws SQLException {
        List<User> list = new ArrayList<>();
        String sql = "SELECT user_id, name, email FROM users WHERE role = 'TEACHER'";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                User u = new User();
                u.setUserId(rs.getInt("user_id"));
                u.setName(rs.getString("name"));
                u.setEmail(rs.getString("email"));
                u.setRole("TEACHER");
                list.add(u);
            }
        }
        return list;
    }
}
