package com.app.service;

import com.app.dao.TimetableDAO;
import com.app.entity.Timetable;

import java.util.List;
import java.util.Objects;

public class TimetableServiceImpl implements TimetableService {
    private final TimetableDAO timetableDAO;

    public TimetableServiceImpl(TimetableDAO timetableDAO) {
        this.timetableDAO = Objects.requireNonNull(timetableDAO);
    }

    @Override
    public void delete(int id) {
        if (getByID(id) == null) {
            throw new IllegalArgumentException("Timetable with id = " + id + " does not exist.");
        }
        timetableDAO.deleteTimetable(id);
    }

    @Override
    public void update(Timetable timetable) {
        if (getByID(timetable.getTimetableId()) == null) {
            throw new IllegalArgumentException("Timetable with id = " + timetable.getTimetableId() + " does not exist.");
        }
        timetableDAO.updateTimetable(timetable);
    }

    @Override
    public void create(Timetable timetable) {
        timetableDAO.createTimetable(timetable);
    }

    @Override
    public List<Timetable> getAll() {
        return timetableDAO.getAll();
    }

    @Override
    public Timetable getByID(int id) {
        return timetableDAO.getById(id);
    }
}
