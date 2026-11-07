package com.app.dao;

import com.app.entity.Subject;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SubjectDAO {
    public void createSubject(Subject subject) {
        String sql = "insert into `subject` (subject_name, subject_code, description, created_at, updated_at) values (?, ?, ?, now(), null)";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setString(1, subject.getSubjectName());
            preparedStatement.setString(2, subject.getSubjectCode());
            preparedStatement.setString(3, subject.getDescription());
            preparedStatement.executeUpdate();
            try (ResultSet keys = preparedStatement.getGeneratedKeys()) {
                if (keys.next()) subject.setSubjectId(keys.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Subject getById(int id) {
        String sql = "select * from `subject` where subject_id = ?";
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

    public void deleteSubject(int id) {
        String sql = "delete from `subject` where subject_id = ?";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateSubject(Subject subject) {
        String sql = "update `subject` set subject_name = ?, subject_code = ?, description = ?, updated_at = now() where subject_id = ?";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql)) {
            preparedStatement.setString(1, subject.getSubjectName());
            preparedStatement.setString(2, subject.getSubjectCode());
            preparedStatement.setString(3, subject.getDescription());
            preparedStatement.setInt(4, subject.getSubjectId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Subject> getAll() {
        String sql = "select * from `subject`";
        List<Subject> results = new ArrayList<>();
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

    private Subject mapRow(ResultSet resultSet) throws SQLException {
        Subject subject = new Subject();
        subject.setSubjectId((Integer) resultSet.getObject("subject_id"));
        subject.setSubjectName(resultSet.getString("subject_name"));
        subject.setSubjectCode(resultSet.getString("subject_code"));
        subject.setDescription(resultSet.getString("description"));
        if (resultSet.getTimestamp("created_at") != null) {
            subject.setCreatedAt(resultSet.getTimestamp("created_at").toLocalDateTime());
        }
        if (resultSet.getTimestamp("updated_at") != null) {
            subject.setUpdatedAt(resultSet.getTimestamp("updated_at").toLocalDateTime());
        }
        return subject;
    }
}
