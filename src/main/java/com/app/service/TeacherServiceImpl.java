package com.app.service;

import com.app.dao.TeacherDAO;
import com.app.entity.Teacher;

import java.util.List;
import java.util.Objects;

public class TeacherServiceImpl implements TeacherService {
    private final TeacherDAO teacherDAO;

    public TeacherServiceImpl(TeacherDAO teacherDAO) {
        this.teacherDAO = Objects.requireNonNull(teacherDAO);
    }

    @Override
    public void delete(int id) {
        if (getByID(id) == null) {
            throw new IllegalArgumentException("Teacher with id = " + id + " does not exist.");
        }
        teacherDAO.deleteTeacher(id);
    }

    @Override
    public void update(Teacher teacher) {
        if (getByID(teacher.getTeacherId()) == null) {
            throw new IllegalArgumentException("Teacher with id = " + teacher.getTeacherId() + " does not exist.");
        }
        teacherDAO.updateTeacher(teacher);
    }

    @Override
    public void create(Teacher teacher) {
        teacherDAO.createTeacher(teacher);
    }

    @Override
    public List<Teacher> getAll() {
        return teacherDAO.getAll();
    }

    @Override
    public Teacher getByID(int id) {
        return teacherDAO.getById(id);
    }
}
