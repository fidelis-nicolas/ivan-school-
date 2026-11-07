package com.app.service;

import com.app.entity.Class;

import java.util.List;

public interface ClassService {
    void delete(int id);
    void update(Class schoolClass);
    void create(Class schoolClass);
    List<Class> getAll();
    Class getByID(int id);
}
