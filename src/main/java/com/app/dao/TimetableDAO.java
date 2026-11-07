package com.app.dao;

import com.app.entity.Timetable;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TimetableDAO {
    public void createTimetable(Timetable timetable) {
        String sql = "insert into `timetable` (class_id, subject_id, teacher_id, day_of_week, start_time, end_time, created_at, updated_at) values (?, ?, ?, ?, ?, ?, now(), null)";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setObject(1, timetable.getClassId());
            preparedStatement.setObject(2, timetable.getSubjectId());
            preparedStatement.setObject(3, timetable.getTeacherId());
            preparedStatement.setString(4, timetable.getDayOfWeek() == null ? null : (timetable.getDayOfWeek().name().substring(0, 1) + timetable.getDayOfWeek().name().substring(1).toLowerCase(java.util.Locale.ROOT)));
            preparedStatement.setTime(5, timetable.getStartTime() == null ? null : Time.valueOf(timetable.getStartTime()));
            preparedStatement.setTime(6, timetable.getEndTime() == null ? null : Time.valueOf(timetable.getEndTime()));
            preparedStatement.executeUpdate();
            try (ResultSet keys = preparedStatement.getGeneratedKeys()) {
                if (keys.next()) timetable.setTimetableId(keys.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Timetable getById(int id) {
        String sql = "select * from `timetable` where timetable_id = ?";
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

    public void deleteTimetable(int id) {
        String sql = "delete from `timetable` where timetable_id = ?";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateTimetable(Timetable timetable) {
        String sql = "update `timetable` set class_id = ?, subject_id = ?, teacher_id = ?, day_of_week = ?, start_time = ?, end_time = ?, updated_at = now() where timetable_id = ?";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql)) {
            preparedStatement.setObject(1, timetable.getClassId());
            preparedStatement.setObject(2, timetable.getSubjectId());
            preparedStatement.setObject(3, timetable.getTeacherId());
            preparedStatement.setString(4, timetable.getDayOfWeek() == null ? null : (timetable.getDayOfWeek().name().substring(0, 1) + timetable.getDayOfWeek().name().substring(1).toLowerCase(java.util.Locale.ROOT)));
            preparedStatement.setTime(5, timetable.getStartTime() == null ? null : Time.valueOf(timetable.getStartTime()));
            preparedStatement.setTime(6, timetable.getEndTime() == null ? null : Time.valueOf(timetable.getEndTime()));
            preparedStatement.setInt(7, timetable.getTimetableId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Timetable> getAll() {
        String sql = "select * from `timetable`";
        List<Timetable> results = new ArrayList<>();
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

    private Timetable mapRow(ResultSet resultSet) throws SQLException {
        Timetable timetable = new Timetable();
        timetable.setTimetableId((Integer) resultSet.getObject("timetable_id"));
        timetable.setClassId((Integer) resultSet.getObject("class_id"));
        timetable.setSubjectId((Integer) resultSet.getObject("subject_id"));
        timetable.setTeacherId((Integer) resultSet.getObject("teacher_id"));
        timetable.setDayOfWeek(resultSet.getString("day_of_week") == null ? null : Timetable.DayOfWeek.valueOf(resultSet.getString("day_of_week").toUpperCase(java.util.Locale.ROOT)));
        timetable.setStartTime(resultSet.getTime("start_time") == null ? null : resultSet.getTime("start_time").toLocalTime());
        timetable.setEndTime(resultSet.getTime("end_time") == null ? null : resultSet.getTime("end_time").toLocalTime());
        if (resultSet.getTimestamp("created_at") != null) {
            timetable.setCreatedAt(resultSet.getTimestamp("created_at").toLocalDateTime());
        }
        if (resultSet.getTimestamp("updated_at") != null) {
            timetable.setUpdatedAt(resultSet.getTimestamp("updated_at").toLocalDateTime());
        }
        return timetable;
    }
}
