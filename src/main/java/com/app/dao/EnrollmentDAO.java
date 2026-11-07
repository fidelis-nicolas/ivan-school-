package com.app.dao;

import com.app.entity.Enrollment;

import com.app.entity.EnrollmentStatus;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentDAO {
    public void createEnrollment(Enrollment enrollment) {
        String sql = "insert into `enrollment` (student_id, subject_id, term_id, enrollment_date, status, created_at, updated_at) values (?, ?, ?, ?, ?, now(), null)";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setObject(1, enrollment.getStudentId());
            preparedStatement.setObject(2, enrollment.getSubjectId());
            preparedStatement.setObject(3, enrollment.getTermId());
            preparedStatement.setDate(4, enrollment.getEnrollmentDate() == null ? null : Date.valueOf(enrollment.getEnrollmentDate()));
            preparedStatement.setString(5, enrollment.getStatus() == null ? null : (enrollment.getStatus().name().toLowerCase(java.util.Locale.ROOT)));
            preparedStatement.executeUpdate();
            try (ResultSet keys = preparedStatement.getGeneratedKeys()) {
                if (keys.next()) enrollment.setEnrollmentId(keys.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Enrollment getById(int id) {
        String sql = "select * from `enrollment` where enrollment_id = ?";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                return resultSet.next() ? mapRow(resultSet) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteEnrollment(int id) {
        String sql = "delete from `enrollment` where enrollment_id = ?";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateEnrollment(Enrollment enrollment) {
        String sql = "update `enrollment` set student_id = ?, subject_id = ?, term_id = ?, enrollment_date = ?, status = ?, updated_at = now() where enrollment_id = ?";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql)) {
            preparedStatement.setObject(1, enrollment.getStudentId());
            preparedStatement.setObject(2, enrollment.getSubjectId());
            preparedStatement.setObject(3, enrollment.getTermId());
            preparedStatement.setDate(4, enrollment.getEnrollmentDate() == null ? null : Date.valueOf(enrollment.getEnrollmentDate()));
            preparedStatement.setString(5, enrollment.getStatus() == null ? null : (enrollment.getStatus().name().toLowerCase(java.util.Locale.ROOT)));
            preparedStatement.setInt(6, enrollment.getEnrollmentId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Enrollment> getAll() {
        String sql = "select * from `enrollment`";
        List<Enrollment> results = new ArrayList<>();
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql);
             ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()) {
                results.add(mapRow(resultSet));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return results;
    }

    private Enrollment mapRow(ResultSet resultSet) throws SQLException {
        Enrollment enrollment = new Enrollment();
        enrollment.setEnrollmentId((Integer) resultSet.getObject("enrollment_id"));
        enrollment.setStudentId((Integer) resultSet.getObject("student_id"));
        enrollment.setSubjectId((Integer) resultSet.getObject("subject_id"));
        enrollment.setTermId((Integer) resultSet.getObject("term_id"));
        enrollment.setEnrollmentDate(resultSet.getDate("enrollment_date") == null ? null : resultSet.getDate("enrollment_date").toLocalDate());
        enrollment.setStatus(resultSet.getString("status") == null ? null : EnrollmentStatus.valueOf(resultSet.getString("status").toUpperCase(java.util.Locale.ROOT)));
        if (resultSet.getTimestamp("created_at") != null) {
            enrollment.setCreatedAt(resultSet.getTimestamp("created_at").toLocalDateTime());
        }
        if (resultSet.getTimestamp("updated_at") != null) {
            enrollment.setUpdatedAt(resultSet.getTimestamp("updated_at").toLocalDateTime());
        }
        return enrollment;
    }
}
