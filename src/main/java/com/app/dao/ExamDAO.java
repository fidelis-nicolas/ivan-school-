package com.app.dao;

import com.app.entity.Exam;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ExamDAO {
    public void createExam(Exam exam) {
        String sql = "insert into `exam` (student_id, subject_id, term_id, exam_type, exam_date, score, grade, created_at, updated_at) values (?, ?, ?, ?, ?, ?, ?, now(), null)";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setObject(1, exam.getStudentId());
            preparedStatement.setObject(2, exam.getSubjectId());
            preparedStatement.setObject(3, exam.getTermId());
            preparedStatement.setString(4, exam.getExamType() == null ? null : (exam.getExamType().name().equals("CA") ? "CA" : exam.getExamType().name().substring(0, 1) + exam.getExamType().name().substring(1).toLowerCase(java.util.Locale.ROOT)));
            preparedStatement.setDate(5, exam.getExamDate() == null ? null : Date.valueOf(exam.getExamDate()));
            preparedStatement.setBigDecimal(6, exam.getScore());
            preparedStatement.setString(7, exam.getGrade());
            preparedStatement.executeUpdate();
            try (ResultSet keys = preparedStatement.getGeneratedKeys()) {
                if (keys.next()) exam.setExamId(keys.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Exam getById(int id) {
        String sql = "select * from `exam` where exam_id = ?";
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

    public void deleteExam(int id) {
        String sql = "delete from `exam` where exam_id = ?";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateExam(Exam exam) {
        String sql = "update `exam` set student_id = ?, subject_id = ?, term_id = ?, exam_type = ?, exam_date = ?, score = ?, grade = ?, updated_at = now() where exam_id = ?";
        try (Connection connect = DBConnect.connect();
             PreparedStatement preparedStatement = connect.prepareStatement(sql)) {
            preparedStatement.setObject(1, exam.getStudentId());
            preparedStatement.setObject(2, exam.getSubjectId());
            preparedStatement.setObject(3, exam.getTermId());
            preparedStatement.setString(4, exam.getExamType() == null ? null : (exam.getExamType().name().equals("CA") ? "CA" : exam.getExamType().name().substring(0, 1) + exam.getExamType().name().substring(1).toLowerCase(java.util.Locale.ROOT)));
            preparedStatement.setDate(5, exam.getExamDate() == null ? null : Date.valueOf(exam.getExamDate()));
            preparedStatement.setBigDecimal(6, exam.getScore());
            preparedStatement.setString(7, exam.getGrade());
            preparedStatement.setInt(8, exam.getExamId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Exam> getAll() {
        String sql = "select * from `exam`";
        List<Exam> results = new ArrayList<>();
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

    private Exam mapRow(ResultSet resultSet) throws SQLException {
        Exam exam = new Exam();
        exam.setExamId((Integer) resultSet.getObject("exam_id"));
        exam.setStudentId((Integer) resultSet.getObject("student_id"));
        exam.setSubjectId((Integer) resultSet.getObject("subject_id"));
        exam.setTermId((Integer) resultSet.getObject("term_id"));
        exam.setExamType(resultSet.getString("exam_type") == null ? null : Exam.ExamType.valueOf(resultSet.getString("exam_type").toUpperCase(java.util.Locale.ROOT)));
        exam.setExamDate(resultSet.getDate("exam_date") == null ? null : resultSet.getDate("exam_date").toLocalDate());
        exam.setScore(resultSet.getBigDecimal("score"));
        exam.setGrade(resultSet.getString("grade"));
        if (resultSet.getTimestamp("created_at") != null) {
            exam.setCreatedAt(resultSet.getTimestamp("created_at").toLocalDateTime());
        }
        if (resultSet.getTimestamp("updated_at") != null) {
            exam.setUpdatedAt(resultSet.getTimestamp("updated_at").toLocalDateTime());
        }
        return exam;
    }
}
