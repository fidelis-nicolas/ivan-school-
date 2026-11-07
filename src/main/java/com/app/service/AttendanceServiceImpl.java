package com.app.service;

import com.app.dao.AttendanceDAO;
import com.app.entity.Attendance;

import java.util.List;
import java.util.Objects;

public class AttendanceServiceImpl implements AttendanceService {
    private final AttendanceDAO attendanceDAO;

    public AttendanceServiceImpl(AttendanceDAO attendanceDAO) {
        this.attendanceDAO = Objects.requireNonNull(attendanceDAO);
    }

    @Override
    public void delete(int id) {
        if (getByID(id) == null) {
            throw new IllegalArgumentException("Attendance with id = " + id + " does not exist.");
        }
        attendanceDAO.deleteAttendance(id);
    }

    @Override
    public void update(Attendance attendance) {
        if (getByID(attendance.getAttendanceId()) == null) {
            throw new IllegalArgumentException("Attendance with id = " + attendance.getAttendanceId() + " does not exist.");
        }
        attendanceDAO.updateAttendance(attendance);
    }

    @Override
    public void create(Attendance attendance) {
        attendanceDAO.createAttendance(attendance);
    }

    @Override
    public List<Attendance> getAll() {
        return attendanceDAO.getAll();
    }

    @Override
    public Attendance getByID(int id) {
        return attendanceDAO.getById(id);
    }
}
