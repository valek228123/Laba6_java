package com.server.repositories;

import com.server.interfaces.DAO;
import com.server.model.entities.Author;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class AuthorDAO implements DAO<Author, Long> {

    private static final Map<Long, Author> storage = new LinkedHashMap<>();
    private static final AtomicLong idCounter = new AtomicLong(1);

    static {
        storage.put(1L, new Author(1L, "Лев Толстой"));
        storage.put(2L, new Author(2L, "Михаил Булгаков"));
        storage.put(3L, new Author(3L, "Фёдор Достоевский"));
        idCounter.set(4);
    }

    @Override
    public Author save(Author entity) {
        long id = idCounter.getAndIncrement();
        entity.setId(id);
        storage.put(id, entity);
        return entity;
    }

    @Override
    public Optional<Author> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Author> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Author update(Author entity) {
        if (!storage.containsKey(entity.getId())) {
            throw new NoSuchElementException("Автор с id=" + entity.getId() + " не найден");
        }
        storage.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public void deleteById(Long id) {
        if (!storage.containsKey(id)) {
            throw new NoSuchElementException("Автор с id=" + id + " не найден");
        }
        storage.remove(id);
    }
}
