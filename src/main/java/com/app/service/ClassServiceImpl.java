package com.app.service;

import com.app.dao.ClassDAO;
import com.app.entity.Class;

import java.util.List;
import java.util.Objects;

public class ClassServiceImpl implements ClassService {
    private final ClassDAO schoolClassDAO;

    public ClassServiceImpl(ClassDAO schoolClassDAO) {
        this.schoolClassDAO = Objects.requireNonNull(schoolClassDAO);
    }

    @Override
    public void delete(int id) {
        if (getByID(id) == null) {
            throw new IllegalArgumentException("Class with id = " + id + " does not exist.");
        }
        schoolClassDAO.deleteClass(id);
    }

    @Override
    public void update(Class schoolClass) {
        if (getByID(schoolClass.getClassId()) == null) {
            throw new IllegalArgumentException("Class with id = " + schoolClass.getClassId() + " does not exist.");
        }
        schoolClassDAO.updateClass(schoolClass);
    }

    @Override
    public void create(Class schoolClass) {
        schoolClassDAO.createClass(schoolClass);
    }

    @Override
    public List<Class> getAll() {
        return schoolClassDAO.getAll();
    }

    @Override
    public Class getByID(int id) {
        return schoolClassDAO.getById(id);
    }
}
