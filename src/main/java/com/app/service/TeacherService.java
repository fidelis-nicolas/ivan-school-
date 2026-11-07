package com.app.service;

import com.app.entity.Teacher;

import java.util.List;

public interface TeacherService {
    void delete(int id);
    void update(Teacher teacher);
    void create(Teacher teacher);
    List<Teacher> getAll();
    Teacher getByID(int id);
}
