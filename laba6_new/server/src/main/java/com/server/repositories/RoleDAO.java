package com.server.repositories;

import com.server.interfaces.DAO;
import com.server.model.entities.Role;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class RoleDAO implements DAO<Role, Long> {

    private static final Map<Long, Role> storage = new LinkedHashMap<>();
    private static final AtomicLong idCounter = new AtomicLong(1);

    static {
        storage.put(1L, new Role(1L, "ADMIN"));
        storage.put(2L, new Role(2L, "USER"));
        idCounter.set(3);
    }

    @Override
    public Role save(Role entity) {
        long id = idCounter.getAndIncrement();
        entity.setId(id);
        storage.put(id, entity);
        return entity;
    }

    @Override
    public Optional<Role> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Role> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Role update(Role entity) {
        if (!storage.containsKey(entity.getId())) {
            throw new NoSuchElementException("Роль с id=" + entity.getId() + " не найдена");
        }
        storage.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public void deleteById(Long id) {
        if (!storage.containsKey(id)) {
            throw new NoSuchElementException("Роль с id=" + id + " не найдена");
        }
        storage.remove(id);
    }
}
