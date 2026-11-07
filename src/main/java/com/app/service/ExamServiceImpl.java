package com.app.service;

import com.app.dao.ExamDAO;
import com.app.entity.Exam;

import java.util.List;
import java.util.Objects;

public class ExamServiceImpl implements ExamService {
    private final ExamDAO examDAO;

    public ExamServiceImpl(ExamDAO examDAO) {
        this.examDAO = Objects.requireNonNull(examDAO);
    }

    @Override
    public void delete(int id) {
        if (getByID(id) == null) {
            throw new IllegalArgumentException("Exam with id = " + id + " does not exist.");
        }
        examDAO.deleteExam(id);
    }

    @Override
    public void update(Exam exam) {
        if (getByID(exam.getExamId()) == null) {
            throw new IllegalArgumentException("Exam with id = " + exam.getExamId() + " does not exist.");
        }
        examDAO.updateExam(exam);
    }

    @Override
    public void create(Exam exam) {
        examDAO.createExam(exam);
    }

    @Override
    public List<Exam> getAll() {
        return examDAO.getAll();
    }

    @Override
    public Exam getByID(int id) {
        return examDAO.getById(id);
    }
}
