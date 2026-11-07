package com.app.dao;

import com.app.entity.Class;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClassDAO {
    public void createClass(Class schoolClass) {
        String sql = "insert into `class` (class_name, grade_level, section, teacher_id, created_at, updated_at) values (?, ?, ?, ?, now(), null)";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setString(1, schoolClass.getClassName());
            preparedStatement.setString(2, schoolClass.getGradeLevel());
            preparedStatement.setString(3, schoolClass.getSection());
            preparedStatement.setObject(4, schoolClass.getTeacherId());
            preparedStatement.executeUpdate();
            try (ResultSet keys = preparedStatement.getGeneratedKeys()) {
                if (keys.next()) schoolClass.setClassId(keys.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Class getById(int id) {
        String sql = "select * from `class` where class_id = ?";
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

    public void deleteClass(int id) {
        String sql = "delete from `class` where class_id = ?";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateClass(Class schoolClass) {
        String sql = "update `class` set class_name = ?, grade_level = ?, section = ?, teacher_id = ?, updated_at = now() where class_id = ?";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql)) {
            preparedStatement.setString(1, schoolClass.getClassName());
            preparedStatement.setString(2, schoolClass.getGradeLevel());
            preparedStatement.setString(3, schoolClass.getSection());
            preparedStatement.setObject(4, schoolClass.getTeacherId());
            preparedStatement.setInt(5, schoolClass.getClassId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Class> getAll() {
        String sql = "select * from `class`";
        List<Class> results = new ArrayList<>();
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

    private Class mapRow(ResultSet resultSet) throws SQLException {
        Class schoolClass = new Class();
        schoolClass.setClassId(resultSet.getInt("class_id"));
        schoolClass.setClassName(resultSet.getString("class_name"));
        schoolClass.setGradeLevel(resultSet.getString("grade_level"));
        schoolClass.setSection(resultSet.getString("section"));
        schoolClass.setTeacherId((Integer) resultSet.getObject("teacher_id"));
        if (resultSet.getTimestamp("created_at") != null) {
            schoolClass.setCreatedAt(resultSet.getTimestamp("created_at").toLocalDateTime());
        }
        if (resultSet.getTimestamp("updated_at") != null) {
            schoolClass.setUpdatedAt(resultSet.getTimestamp("updated_at").toLocalDateTime());
        }
        return schoolClass;
    }
}
