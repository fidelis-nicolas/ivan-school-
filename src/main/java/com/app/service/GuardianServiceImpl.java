package com.app.service;

import com.app.dao.GuardianDAO;
import com.app.entity.Guardian;

import java.util.List;
import java.util.Objects;

public class GuardianServiceImpl implements GuardianService {
    private final GuardianDAO guardianDAO;

    public GuardianServiceImpl(GuardianDAO guardianDAO) {
        this.guardianDAO = Objects.requireNonNull(guardianDAO);
    }

    @Override
    public void delete(int id) {
        if (getByID(id) == null) {
            throw new IllegalArgumentException("Guardian with id = " + id + " does not exist.");
        }
        guardianDAO.deleteGuardian(id);
    }

    @Override
    public void update(Guardian guardian) {
        if (getByID(guardian.getGuardianId()) == null) {
            throw new IllegalArgumentException("Guardian with id = " + guardian.getGuardianId() + " does not exist.");
        }
        guardianDAO.updateGuardian(guardian);
    }

    @Override
    public void create(Guardian guardian) {
        guardianDAO.createGuardian(guardian);
    }

    @Override
    public List<Guardian> getAll() {
        return guardianDAO.getAll();
    }

    @Override
    public Guardian getByID(int id) {
        return guardianDAO.getById(id);
    }
}
