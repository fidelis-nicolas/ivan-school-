package com.app.dao;

import com.app.entity.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    public void createStudent(Student student) {
        String sql = "insert into `student` (user_id, admission_number, first_name, last_name, gender, date_of_birth, enrollment_date, class_id, email, phone, address, is_active, created_at, updated_at) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, now(), null)";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setObject(1, student.getUserId());
            preparedStatement.setString(2, student.getAdmissionNumber());
            preparedStatement.setString(3, student.getFirstName());
            preparedStatement.setString(4, student.getLastName());
            preparedStatement.setString(5, student.getGender() == null ? null : (student.getGender().name()));
            preparedStatement.setDate(6, student.getDateOfBirth() == null ? null : Date.valueOf(student.getDateOfBirth()));
            preparedStatement.setDate(7, student.getEnrollmentDate() == null ? null : Date.valueOf(student.getEnrollmentDate()));
            preparedStatement.setObject(8, student.getClassId());
            preparedStatement.setString(9, student.getEmail());
            preparedStatement.setString(10, student.getPhone());
            preparedStatement.setString(11, student.getAddress());
            preparedStatement.setObject(12, student.getIsActive());
            preparedStatement.executeUpdate();
            try (ResultSet keys = preparedStatement.getGeneratedKeys()) {
                if (keys.next()) student.setStudentId(keys.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Student getById(int id) {
        String sql = "select * from `student` where student_id = ?";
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

    public void deleteStudent(int id) {
        String sql = "delete from `student` where student_id = ?";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateStudent(Student student) {
        String sql = "update `student` set user_id = ?, admission_number = ?, first_name = ?, last_name = ?, gender = ?, date_of_birth = ?, enrollment_date = ?, class_id = ?, email = ?, phone = ?, address = ?, is_active = ?, updated_at = now() where student_id = ?";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql)) {
            preparedStatement.setObject(1, student.getUserId());
            preparedStatement.setString(2, student.getAdmissionNumber());
            preparedStatement.setString(3, student.getFirstName());
            preparedStatement.setString(4, student.getLastName());
            preparedStatement.setString(5, student.getGender() == null ? null : (student.getGender().name()));
            preparedStatement.setDate(6, student.getDateOfBirth() == null ? null : Date.valueOf(student.getDateOfBirth()));
            preparedStatement.setDate(7, student.getEnrollmentDate() == null ? null : Date.valueOf(student.getEnrollmentDate()));
            preparedStatement.setObject(8, student.getClassId());
            preparedStatement.setString(9, student.getEmail());
            preparedStatement.setString(10, student.getPhone());
            preparedStatement.setString(11, student.getAddress());
            preparedStatement.setObject(12, student.getIsActive());
            preparedStatement.setInt(13, student.getStudentId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Student> getAll() {
        String sql = "select * from `student`";
        List<Student> results = new ArrayList<>();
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

    private Student mapRow(ResultSet resultSet) throws SQLException {
        Student student = new Student();
        student.setStudentId((Integer) resultSet.getObject("student_id"));
        student.setUserId((Integer) resultSet.getObject("user_id"));
        student.setAdmissionNumber(resultSet.getString("admission_number"));
        student.setFirstName(resultSet.getString("first_name"));
        student.setLastName(resultSet.getString("last_name"));
        student.setGender(resultSet.getString("gender") == null ? null : Student.Gender.valueOf(resultSet.getString("gender")));
        student.setDateOfBirth(resultSet.getDate("date_of_birth") == null ? null : resultSet.getDate("date_of_birth").toLocalDate());
        student.setEnrollmentDate(resultSet.getDate("enrollment_date") == null ? null : resultSet.getDate("enrollment_date").toLocalDate());
        student.setClassId((Integer) resultSet.getObject("class_id"));
        student.setEmail(resultSet.getString("email"));
        student.setPhone(resultSet.getString("phone"));
        student.setAddress(resultSet.getString("address"));
        student.setIsActive((Boolean) resultSet.getObject("is_active"));
        if (resultSet.getTimestamp("created_at") != null) {
            student.setCreatedAt(resultSet.getTimestamp("created_at").toLocalDateTime());
        }
        if (resultSet.getTimestamp("updated_at") != null) {
            student.setUpdatedAt(resultSet.getTimestamp("updated_at").toLocalDateTime());
        }
        return student;
    }
}
