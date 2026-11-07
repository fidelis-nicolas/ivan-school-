package com.app.service;

import com.app.dao.StudentDAO;
import com.app.entity.Student;

import java.util.List;
import java.util.Objects;

public class StudentServiceImpl implements StudentService {
    private final StudentDAO studentDAO;

    public StudentServiceImpl(StudentDAO studentDAO) {
        this.studentDAO = Objects.requireNonNull(studentDAO);
    }

    @Override
    public void delete(int id) {
        if (getByID(id) == null) {
            throw new IllegalArgumentException("Student with id = " + id + " does not exist.");
        }
        studentDAO.deleteStudent(id);
    }

    @Override
    public void update(Student student) {
        if (getByID(student.getStudentId()) == null) {
            throw new IllegalArgumentException("Student with id = " + student.getStudentId() + " does not exist.");
        }
        studentDAO.updateStudent(student);
    }

    @Override
    public void create(Student student) {
        studentDAO.createStudent(student);
    }

    @Override
    public List<Student> getAll() {
        return studentDAO.getAll();
    }

    @Override
    public Student getByID(int id) {
        return studentDAO.getById(id);
    }
}
