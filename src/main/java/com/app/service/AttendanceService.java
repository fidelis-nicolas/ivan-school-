package com.app.service;

import com.app.entity.Attendance;

import java.util.List;

public interface AttendanceService {
    void delete(int id);
    void update(Attendance attendance);
    void create(Attendance attendance);
    List<Attendance> getAll();
    Attendance getByID(int id);
}
