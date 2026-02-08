package com.feedbacksystem.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.feedbacksystem.model.Feedback;
import com.feedbacksystem.util.DBConnection;

public class FeedbackDAO {

    public List<Feedback> getFeedbacksByStudent(int studentId) throws SQLException {
        List<Feedback> list = new ArrayList<>();
        String sql = "SELECT f.*, t.name as teacher_name FROM feedback f " +
                "JOIN users t ON f.target_teacher_id = t.user_id " +
                "WHERE f.user_id = ? ORDER BY f.created_at DESC";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, studentId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapResultSetToFeedback(rs, true));
                }
            }
        }
        return list;
    }

    public List<Feedback> getFeedbacksForTeacher(int teacherId) throws SQLException {
        List<Feedback> list = new ArrayList<>();
        // For teachers, we only show PUBLIC feedbacks or PENDING (if policy allows, but
        // let's say ALL for now based on prompt "teacher can see all feedbacks")
        // Prompt says "teacher can see all feedbacks but who sent those is anonymous".
        String sql = "SELECT f.*, 'Anonymous' as student_name FROM feedback f " +
                "WHERE f.target_teacher_id = ? ORDER BY f.created_at DESC";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, teacherId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    list.add(mapResultSetToFeedback(rs, false)); // Student name is manually handled in query or ignored
                }
            }
        }
        return list;
    }

    public List<Feedback> getAllFeedbacksForAdmin() throws SQLException {
        List<Feedback> list = new ArrayList<>();
        String sql = "SELECT f.*, s.name as student_name, t.name as teacher_name FROM feedback f " +
                "JOIN users s ON f.user_id = s.user_id " +
                "JOIN users t ON f.target_teacher_id = t.user_id " +
                "ORDER BY f.created_at DESC";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                list.add(mapResultSetToFeedback(rs, true)); // Admin sees everything
            }
        }
        return list;
    }

    public void saveFeedback(Feedback fb) throws SQLException {
        String sql = "INSERT INTO feedback (user_id, target_teacher_id, content, feedback_type, status, visibility) VALUES (?, ?, ?, ?, 'SUBMITTED', 'PENDING')";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, fb.getUserId());
            pstmt.setInt(2, fb.getTargetTeacherId());
            pstmt.setString(3, fb.getContent());
            pstmt.setString(4, fb.getFeedbackType());
            pstmt.executeUpdate();
        }
    }

    public void updateVisibility(int feedbackId, String visibility) throws SQLException {
        String sql = "UPDATE feedback SET visibility = ? WHERE feedback_id = ?";

        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, visibility);
            pstmt.setInt(2, feedbackId);
            pstmt.executeUpdate();
        }
    }

    private Feedback mapResultSetToFeedback(ResultSet rs, boolean includeNames) throws SQLException {
        Feedback f = new Feedback();
        f.setFeedbackId(rs.getInt("feedback_id"));
        f.setContent(rs.getString("content"));
        f.setFeedbackType(rs.getString("feedback_type"));
        f.setStatus(rs.getString("status"));
        f.setVisibility(rs.getString("visibility"));
        f.setCreatedAt(rs.getTimestamp("created_at"));
        f.setUserId(rs.getInt("user_id"));
        f.setTargetTeacherId(rs.getInt("target_teacher_id"));

        if (includeNames) {
            try {
                f.setStudentName(rs.getString("student_name"));
            } catch (SQLException e) {
            }
            try {
                f.setTeacherName(rs.getString("teacher_name"));
            } catch (SQLException e) {
            }
        }
        return f;
    }

}
