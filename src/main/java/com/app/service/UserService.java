package com.app.service;

import com.app.entity.User;

import java.util.List;

public interface UserService {
    void delete(int id);
    void update(User user);
    void create(User user);
    List<User> getAll();
    User getByID(int id);
}
