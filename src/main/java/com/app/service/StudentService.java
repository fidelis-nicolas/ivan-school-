package com.app.service;

import com.app.entity.Student;

import java.util.List;

public interface StudentService {
    void delete(int id);
    void update(Student student);
    void create(Student student);
    List<Student> getAll();
    Student getByID(int id);
}
