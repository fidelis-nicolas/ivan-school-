package com.app.dao;

import com.app.entity.StudentGuardian;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentGuardianDAO {
    public void createStudentGuardian(StudentGuardian link) {
        String sql = "insert into `studentguardian` (student_id, guardian_id, is_primary) values (?, ?, ?)";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql)) {
            preparedStatement.setInt(1, link.getStudentId());
            preparedStatement.setInt(2, link.getGuardianId());
            preparedStatement.setObject(3, link.getIsPrimary());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Could not create student/guardian link", e);
        }
    }

    public StudentGuardian getById(int studentId, int guardianId) {
        String sql = "select * from `studentguardian` where student_id = ? and guardian_id = ?";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql)) {
            preparedStatement.setInt(1, studentId);
            preparedStatement.setInt(2, guardianId);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                return resultSet.next() ? mapRow(resultSet) : null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Could not read student/guardian link", e);
        }
    }

    public List<StudentGuardian> getAll() {
        List<StudentGuardian> links = new ArrayList<>();
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement("select * from `studentguardian`");
             ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()) links.add(mapRow(resultSet));
        } catch (SQLException e) {
            throw new RuntimeException("Could not list student/guardian links", e);
        }
        return links;
    }

    public void updateStudentGuardian(StudentGuardian link) {
        String sql = "update `studentguardian` set is_primary = ? where student_id = ? and guardian_id = ?";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql)) {
            preparedStatement.setObject(1, link.getIsPrimary());
            preparedStatement.setInt(2, link.getStudentId());
            preparedStatement.setInt(3, link.getGuardianId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Could not update student/guardian link", e);
        }
    }

    public void deleteStudentGuardian(int studentId, int guardianId) {
        String sql = "delete from `studentguardian` where student_id = ? and guardian_id = ?";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql)) {
            preparedStatement.setInt(1, studentId);
            preparedStatement.setInt(2, guardianId);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Could not delete student/guardian link", e);
        }
    }

    private StudentGuardian mapRow(ResultSet row) throws SQLException {
        StudentGuardian link = new StudentGuardian();
        link.setStudentId(row.getInt("student_id"));
        link.setGuardianId(row.getInt("guardian_id"));
        link.setIsPrimary((Boolean) row.getObject("is_primary"));
        return link;
    }
}
