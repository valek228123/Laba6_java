package com.server.services;

import com.server.exceptions.ResponseException;
import com.server.interfaces.Service;
import com.server.model.entities.Author;
import com.server.repositories.AuthorDAO;

import java.util.List;

public class AuthorService implements Service {

    private final AuthorDAO authorDAO = new AuthorDAO();

    public List<Author> getAll() {
        return authorDAO.findAll();
    }

    public Author getById(Long id) {
        return authorDAO.findById(id)
                .orElseThrow(() -> new ResponseException("Автор с id=" + id + " не найден"));
    }

    public Author create(String name) {
        if (name == null || name.isBlank()) throw new ResponseException("Имя автора не может быть пустым");
        return authorDAO.save(new Author(null, name));
    }
}
