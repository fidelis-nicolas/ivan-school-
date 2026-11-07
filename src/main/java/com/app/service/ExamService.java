package com.app.service;

import com.app.entity.Exam;

import java.util.List;

public interface ExamService {
    void delete(int id);
    void update(Exam exam);
    void create(Exam exam);
    List<Exam> getAll();
    Exam getByID(int id);
}
