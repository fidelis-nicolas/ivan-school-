package com.app.service;

import com.app.dao.SubjectDAO;
import com.app.entity.Subject;

import java.util.List;
import java.util.Objects;

public class SubjectServiceImpl implements SubjectService {
    private final SubjectDAO subjectDAO;

    public SubjectServiceImpl(SubjectDAO subjectDAO) {
        this.subjectDAO = Objects.requireNonNull(subjectDAO);
    }

    @Override
    public void delete(int id) {
        if (getByID(id) == null) {
            throw new IllegalArgumentException("Subject with id = " + id + " does not exist.");
        }
        subjectDAO.deleteSubject(id);
    }

    @Override
    public void update(Subject subject) {
        if (getByID(subject.getSubjectId()) == null) {
            throw new IllegalArgumentException("Subject with id = " + subject.getSubjectId() + " does not exist.");
        }
        subjectDAO.updateSubject(subject);
    }

    @Override
    public void create(Subject subject) {
        subjectDAO.createSubject(subject);
    }

    @Override
    public List<Subject> getAll() {
        return subjectDAO.getAll();
    }

    @Override
    public Subject getByID(int id) {
        return subjectDAO.getById(id);
    }
}
