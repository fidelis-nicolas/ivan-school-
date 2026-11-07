package com.app.dao;

import com.app.entity.Teacher;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TeacherDAO {
    public void createTeacher(Teacher teacher) {
        String sql = "insert into `teacher` (user_id, employee_number, first_name, last_name, gender, specialization, email, phone, address, hire_date, is_active, created_at, updated_at) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, now(), null)";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setObject(1, teacher.getUserId());
            preparedStatement.setString(2, teacher.getEmployeeNumber());
            preparedStatement.setString(3, teacher.getFirstName());
            preparedStatement.setString(4, teacher.getLastName());
            preparedStatement.setString(5, teacher.getGender() == null ? null : (teacher.getGender().name()));
            preparedStatement.setString(6, teacher.getSpecialization());
            preparedStatement.setString(7, teacher.getEmail());
            preparedStatement.setString(8, teacher.getPhone());
            preparedStatement.setString(9, teacher.getAddress());
            preparedStatement.setDate(10, teacher.getHireDate() == null ? null : Date.valueOf(teacher.getHireDate()));
            preparedStatement.setObject(11, teacher.getIsActive());
            preparedStatement.executeUpdate();
            try (ResultSet keys = preparedStatement.getGeneratedKeys()) {
                if (keys.next()) teacher.setTeacherId(keys.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Teacher getById(int id) {
        String sql = "select * from `teacher` where teacher_id = ?";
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

    public void deleteTeacher(int id) {
        String sql = "delete from `teacher` where teacher_id = ?";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateTeacher(Teacher teacher) {
        String sql = "update `teacher` set user_id = ?, employee_number = ?, first_name = ?, last_name = ?, gender = ?, specialization = ?, email = ?, phone = ?, address = ?, hire_date = ?, is_active = ?, updated_at = now() where teacher_id = ?";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql)) {
            preparedStatement.setObject(1, teacher.getUserId());
            preparedStatement.setString(2, teacher.getEmployeeNumber());
            preparedStatement.setString(3, teacher.getFirstName());
            preparedStatement.setString(4, teacher.getLastName());
            preparedStatement.setString(5, teacher.getGender() == null ? null : (teacher.getGender().name()));
            preparedStatement.setString(6, teacher.getSpecialization());
            preparedStatement.setString(7, teacher.getEmail());
            preparedStatement.setString(8, teacher.getPhone());
            preparedStatement.setString(9, teacher.getAddress());
            preparedStatement.setDate(10, teacher.getHireDate() == null ? null : Date.valueOf(teacher.getHireDate()));
            preparedStatement.setObject(11, teacher.getIsActive());
            preparedStatement.setInt(12, teacher.getTeacherId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Teacher> getAll() {
        String sql = "select * from `teacher`";
        List<Teacher> results = new ArrayList<>();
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

    private Teacher mapRow(ResultSet resultSet) throws SQLException {
        Teacher teacher = new Teacher();
        teacher.setTeacherId((Integer) resultSet.getObject("teacher_id"));
        teacher.setUserId((Integer) resultSet.getObject("user_id"));
        teacher.setEmployeeNumber(resultSet.getString("employee_number"));
        teacher.setFirstName(resultSet.getString("first_name"));
        teacher.setLastName(resultSet.getString("last_name"));
        teacher.setGender(resultSet.getString("gender") == null ? null : Teacher.Gender.valueOf(resultSet.getString("gender")));
        teacher.setSpecialization(resultSet.getString("specialization"));
        teacher.setEmail(resultSet.getString("email"));
        teacher.setPhone(resultSet.getString("phone"));
        teacher.setAddress(resultSet.getString("address"));
        teacher.setHireDate(resultSet.getDate("hire_date") == null ? null : resultSet.getDate("hire_date").toLocalDate());
        teacher.setIsActive((Boolean) resultSet.getObject("is_active"));
        if (resultSet.getTimestamp("created_at") != null) {
            teacher.setCreatedAt(resultSet.getTimestamp("created_at").toLocalDateTime());
        }
        if (resultSet.getTimestamp("updated_at") != null) {
            teacher.setUpdatedAt(resultSet.getTimestamp("updated_at").toLocalDateTime());
        }
        return teacher;
    }
}
