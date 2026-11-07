package com.app.service;

import com.app.entity.Enrollment;

import java.util.List;

public interface EnrollmentService {
    void delete(int id);
    void update(Enrollment enrollment);
    void create(Enrollment enrollment);
    List<Enrollment> getAll();
    Enrollment getByID(int id);
}
