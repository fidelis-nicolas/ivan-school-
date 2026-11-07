package com.app.service;

import com.app.entity.StudentGuardian;
import java.util.List;

public interface StudentGuardianService {
    void delete(int studentId, int guardianId);
    void update(StudentGuardian link);
    void create(StudentGuardian link);
    List<StudentGuardian> getAll();
    StudentGuardian getByID(int studentId, int guardianId);
}
