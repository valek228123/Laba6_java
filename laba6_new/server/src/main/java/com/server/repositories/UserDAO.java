package com.server.repositories;

import com.server.interfaces.DAO;
import com.server.model.entities.User;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class UserDAO implements DAO<User, Long> {

    private static final Map<Long, User> storage = new LinkedHashMap<>();
    private static final AtomicLong idCounter = new AtomicLong(1);

    static {
        // login: admin, password: admin
        storage.put(1L, new User(1L, "admin", "admin", 1L));
        // login: user, password: user
        storage.put(2L, new User(2L, "user", "user", 2L));
        idCounter.set(3);
    }

    @Override
    public User save(User entity) {
        long id = idCounter.getAndIncrement();
        entity.setId(id);
        storage.put(id, entity);
        return entity;
    }

    @Override
    public Optional<User> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public Optional<User> findByLogin(String login) {
        return storage.values().stream()
                .filter(u -> u.getLogin().equals(login))
                .findFirst();
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public User update(User entity) {
        if (!storage.containsKey(entity.getId())) {
            throw new NoSuchElementException("Пользователь с id=" + entity.getId() + " не найден");
        }
        storage.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public void deleteById(Long id) {
        if (!storage.containsKey(id)) {
            throw new NoSuchElementException("Пользователь с id=" + id + " не найден");
        }
        storage.remove(id);
    }
}
