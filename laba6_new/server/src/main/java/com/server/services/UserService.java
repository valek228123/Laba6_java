package com.server.services;

import com.server.exceptions.ResponseException;
import com.server.interfaces.Service;
import com.server.model.entities.User;
import com.server.repositories.UserDAO;

import java.util.List;

public class UserService implements Service {

    private final UserDAO userDAO = new UserDAO();

    public User login(String login, String password) {
        User user = userDAO.findByLogin(login)
                .orElseThrow(() -> new ResponseException("Пользователь \"" + login + "\" не найден"));
        if (!user.getPasswordHash().equals(password)) {
            throw new ResponseException("Неверный пароль");
        }
        return user;
    }

    public User register(String login, String password, Long roleId) {
        if (userDAO.findByLogin(login).isPresent()) {
            throw new ResponseException("Пользователь \"" + login + "\" уже существует");
        }
        return userDAO.save(new User(null, login, password, roleId));
    }

    public List<User> getAll() {
        return userDAO.findAll();
    }

    public User getById(Long id) {
        return userDAO.findById(id)
                .orElseThrow(() -> new ResponseException("Пользователь с id=" + id + " не найден"));
    }

    public User update(Long id, String newLogin, String newPassword, Long newRoleId) {
        User user = getById(id);
        user.setLogin(newLogin);
        user.setPasswordHash(newPassword);
        user.setRoleId(newRoleId);
        return userDAO.update(user);
    }

    public void delete(Long id) {
        userDAO.deleteById(id);
    }
}
