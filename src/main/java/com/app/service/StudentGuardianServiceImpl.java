package com.app.service;

import com.app.dao.StudentGuardianDAO;
import com.app.entity.StudentGuardian;
import java.util.List;
import java.util.Objects;

public class StudentGuardianServiceImpl implements StudentGuardianService {
    private final StudentGuardianDAO studentGuardianDAO;

    public StudentGuardianServiceImpl(StudentGuardianDAO studentGuardianDAO) {
        this.studentGuardianDAO = Objects.requireNonNull(studentGuardianDAO);
    }

    @Override
    public void delete(int studentId, int guardianId) {
        if (getByID(studentId, guardianId) == null) {
            throw new IllegalArgumentException("Student guardian link does not exist.");
        }
        studentGuardianDAO.deleteStudentGuardian(studentId, guardianId);
    }

    @Override
    public void update(StudentGuardian link) {
        if (getByID(link.getStudentId(), link.getGuardianId()) == null) {
            throw new IllegalArgumentException("Student guardian link does not exist.");
        }
        studentGuardianDAO.updateStudentGuardian(link);
    }

    @Override
    public void create(StudentGuardian link) {
        studentGuardianDAO.createStudentGuardian(link);
    }

    @Override
    public List<StudentGuardian> getAll() {
        return studentGuardianDAO.getAll();
    }

    @Override
    public StudentGuardian getByID(int studentId, int guardianId) {
        return studentGuardianDAO.getById(studentId, guardianId);
    }
}
