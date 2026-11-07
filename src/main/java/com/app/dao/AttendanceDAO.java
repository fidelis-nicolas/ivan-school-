package com.app.dao;

import com.app.entity.Attendance;
import com.app.entity.AttendanceStatus;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AttendanceDAO {
    public void createAttendance(Attendance attendance) {
        String sql = "insert into `attendance` (student_id, class_id, term_id, attendance_date, status, created_at) values (?, ?, ?, ?, ?, now())";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setObject(1, attendance.getStudentId());
            preparedStatement.setObject(2, attendance.getClassId());
            preparedStatement.setObject(3, attendance.getTermId());
            preparedStatement.setDate(4, attendance.getAttendanceDate() == null ? null : Date.valueOf(attendance.getAttendanceDate()));
            preparedStatement.setString(5, attendance.getStatus() == null ? null : (attendance.getStatus().name().toLowerCase(java.util.Locale.ROOT)));
            preparedStatement.executeUpdate();
            try (ResultSet keys = preparedStatement.getGeneratedKeys()) {
                if (keys.next()) attendance.setAttendanceId(keys.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Attendance getById(int id) {
        String sql = "select * from `attendance` where attendance_id = ?";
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

    public void deleteAttendance(int id) {
        String sql = "delete from `attendance` where attendance_id = ?";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateAttendance(Attendance attendance) {
        String sql = "update `attendance` set student_id = ?, class_id = ?, term_id = ?, attendance_date = ?, status = ? where attendance_id = ?";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql)) {
            preparedStatement.setObject(1, attendance.getStudentId());
            preparedStatement.setObject(2, attendance.getClassId());
            preparedStatement.setObject(3, attendance.getTermId());
            preparedStatement.setDate(4, attendance.getAttendanceDate() == null ? null : Date.valueOf(attendance.getAttendanceDate()));
            preparedStatement.setString(5, attendance.getStatus() == null ? null : (attendance.getStatus().name().toLowerCase(java.util.Locale.ROOT)));
            preparedStatement.setInt(6, attendance.getAttendanceId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Attendance> getAll() {
        String sql = "select * from `attendance`";
        List<Attendance> results = new ArrayList<>();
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

    private Attendance mapRow(ResultSet resultSet) throws SQLException {
        Attendance attendance = new Attendance();
        attendance.setAttendanceId(resultSet.getInt("attendance_id"));
        attendance.setStudentId(resultSet.getInt("student_id"));
        attendance.setClassId(resultSet.getInt("class_id"));
        attendance.setTermId(resultSet.getInt("term_id"));
        attendance.setAttendanceDate(resultSet.getDate("attendance_date") == null ? null : resultSet.getDate("attendance_date").toLocalDate());
        attendance.setStatus(resultSet.getString("status") == null ? null : AttendanceStatus.valueOf(resultSet.getString("status").toUpperCase(java.util.Locale.ROOT)));
        if (resultSet.getTimestamp("created_at") != null) {
            attendance.setCreatedAt(resultSet.getTimestamp("created_at").toLocalDateTime());
        }
        return attendance;
    }
}
