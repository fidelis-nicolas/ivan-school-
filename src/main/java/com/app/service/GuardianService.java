package com.app.service;

import com.app.entity.Guardian;

import java.util.List;

public interface GuardianService {
    void delete(int id);
    void update(Guardian guardian);
    void create(Guardian guardian);
    List<Guardian> getAll();
    Guardian getByID(int id);
}
