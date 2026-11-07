package com.app.service;

import com.app.entity.Subject;

import java.util.List;

public interface SubjectService {
    void delete(int id);
    void update(Subject subject);
    void create(Subject subject);
    List<Subject> getAll();
    Subject getByID(int id);
}
