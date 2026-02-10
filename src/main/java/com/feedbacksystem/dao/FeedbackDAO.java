package com.feedbacksystem.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.feedbacksystem.model.Feedback;
import com.feedbacksystem.model.Question;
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

    public List<Question> getQuestionsByRole(String role) throws SQLException {
        List<Question> questions = new ArrayList<>();
        String sql = "SELECT * FROM feedback_questions WHERE target_role = ? AND is_active = TRUE";
        try (Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, role);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Question q = new Question();
                    q.setQuestionId(rs.getInt("question_id"));
                    q.setQuestionText(rs.getString("question_text"));
                    q.setTargetRole(rs.getString("target_role"));
                    q.setAppliesToFeedbackType(rs.getString("applies_to_feedback_type"));
                    questions.add(q);
                }
            }
        }
        return questions;
    }

    public void saveFeedback(Feedback fb, java.util.Map<Integer, Integer> ratings) throws SQLException {
        String sqlFeedback = "INSERT INTO feedback (user_id, target_teacher_id, content, feedback_type, status, visibility) VALUES (?, ?, ?, ?, 'SUBMITTED', 'PENDING')";
        String sqlRating = "INSERT INTO feedback_ratings (feedback_id, question_id, rating) VALUES (?, ?, ?)";

        Connection conn = null;
        PreparedStatement pstmtFeedback = null;
        PreparedStatement pstmtRating = null;

        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false); // Start transaction

            // Insert Feedback
            pstmtFeedback = conn.prepareStatement(sqlFeedback, java.sql.Statement.RETURN_GENERATED_KEYS);
            pstmtFeedback.setInt(1, fb.getUserId());
            if (fb.getTargetTeacherId() == 0) {
                pstmtFeedback.setNull(2, java.sql.Types.INTEGER);
            } else {
                pstmtFeedback.setInt(2, fb.getTargetTeacherId());
            }
            pstmtFeedback.setString(3, fb.getContent());
            pstmtFeedback.setString(4, fb.getFeedbackType());
            pstmtFeedback.executeUpdate();

            int feedbackId = 0;
            try (ResultSet generatedKeys = pstmtFeedback.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    feedbackId = generatedKeys.getInt(1);
                }
            }

            // Insert Ratings
            if (ratings != null && !ratings.isEmpty() && feedbackId > 0) {
                pstmtRating = conn.prepareStatement(sqlRating);
                for (java.util.Map.Entry<Integer, Integer> entry : ratings.entrySet()) {
                    pstmtRating.setInt(1, feedbackId);
                    pstmtRating.setInt(2, entry.getKey());
                    pstmtRating.setInt(3, entry.getValue());
                    pstmtRating.addBatch();
                }
                pstmtRating.executeBatch();
            }

            conn.commit(); // Commit transaction

        } catch (SQLException e) {
            if (conn != null)
                conn.rollback();
            throw e;
        } finally {
            if (pstmtRating != null)
                pstmtRating.close();
            if (pstmtFeedback != null)
                pstmtFeedback.close();
            if (conn != null)
                conn.setAutoCommit(true);
            if (conn != null)
                conn.close();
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
