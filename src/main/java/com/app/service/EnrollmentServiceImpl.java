package com.app.service;

import com.app.dao.EnrollmentDAO;
import com.app.entity.Enrollment;

import java.util.List;
import java.util.Objects;

public class EnrollmentServiceImpl implements EnrollmentService {
    private final EnrollmentDAO enrollmentDAO;

    public EnrollmentServiceImpl(EnrollmentDAO enrollmentDAO) {
        this.enrollmentDAO = Objects.requireNonNull(enrollmentDAO);
    }

    @Override
    public void delete(int id) {
        if (getByID(id) == null) {
            throw new IllegalArgumentException("Enrollment with id = " + id + " does not exist.");
        }
        enrollmentDAO.deleteEnrollment(id);
    }

    @Override
    public void update(Enrollment enrollment) {
        if (getByID(enrollment.getEnrollmentId()) == null) {
            throw new IllegalArgumentException("Enrollment with id = " + enrollment.getEnrollmentId() + " does not exist.");
        }
        enrollmentDAO.updateEnrollment(enrollment);
    }

    @Override
    public void create(Enrollment enrollment) {
        enrollmentDAO.createEnrollment(enrollment);
    }

    @Override
    public List<Enrollment> getAll() {
        return enrollmentDAO.getAll();
    }

    @Override
    public Enrollment getByID(int id) {
        return enrollmentDAO.getById(id);
    }
}
