package com.app.service;

import com.app.entity.Timetable;

import java.util.List;

public interface TimetableService {
    void delete(int id);
    void update(Timetable timetable);
    void create(Timetable timetable);
    List<Timetable> getAll();
    Timetable getByID(int id);
}
