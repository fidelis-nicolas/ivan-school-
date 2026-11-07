package com.app.service;

import com.app.dao.UserDAO;
import com.app.entity.User;

import java.util.List;
import java.util.Objects;

public class UserServiceImpl implements UserService {
    private final UserDAO userDAO;

    public UserServiceImpl(UserDAO userDAO) {
        this.userDAO = Objects.requireNonNull(userDAO);
    }

    @Override
    public void delete(int id) {
        if (getByID(id) == null) {
            throw new IllegalArgumentException("User with id = " + id + " does not exist.");
        }
        userDAO.deleteUser(id);
    }

    @Override
    public void update(User user) {
        if (getByID(user.getUserId()) == null) {
            throw new IllegalArgumentException("User with id = " + user.getUserId() + " does not exist.");
        }
        userDAO.updateUser(user);
    }

    @Override
    public void create(User user) {
        userDAO.createUser(user);
    }

    @Override
    public List<User> getAll() {
        return userDAO.getAll();
    }

    @Override
    public User getByID(int id) {
        return userDAO.getById(id);
    }
}
