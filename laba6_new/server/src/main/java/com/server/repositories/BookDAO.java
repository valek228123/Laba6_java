package com.server.repositories;

import com.server.interfaces.DAO;
import com.server.model.entities.Book;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class BookDAO implements DAO<Book, Long> {

    private static final Map<Long, Book> storage = new LinkedHashMap<>();
    private static final AtomicLong idCounter = new AtomicLong(1);

    static {
        storage.put(1L, new Book(1L, "Война и мир", 1869));
        storage.put(2L, new Book(2L, "Мастер и Маргарита", 1967));
        storage.put(3L, new Book(3L, "Преступление и наказание", 1866));
        idCounter.set(4);
    }

    @Override
    public Book save(Book entity) {
        long id = idCounter.getAndIncrement();
        entity.setId(id);
        storage.put(id, entity);
        return entity;
    }

    @Override
    public Optional<Book> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public Optional<Book> findByTitle(String title) {
        return storage.values().stream()
                .filter(b -> b.getTitle().equalsIgnoreCase(title))
                .findFirst();
    }

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Book update(Book entity) {
        if (!storage.containsKey(entity.getId())) {
            throw new NoSuchElementException("Книга с id=" + entity.getId() + " не найдена");
        }
        storage.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public void deleteById(Long id) {
        if (!storage.containsKey(id)) {
            throw new NoSuchElementException("Книга с id=" + id + " не найдена");
        }
        storage.remove(id);
    }
}
