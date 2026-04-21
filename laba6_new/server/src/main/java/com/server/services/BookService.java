package com.server.services;

import com.server.exceptions.ResponseException;
import com.server.interfaces.Service;
import com.server.model.entities.Author;
import com.server.model.entities.Book;
import com.server.repositories.AuthorBookDAO;
import com.server.repositories.AuthorDAO;
import com.server.repositories.BookDAO;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class BookService implements Service {

    private final BookDAO bookDAO = new BookDAO();
    private final AuthorDAO authorDAO = new AuthorDAO();
    private final AuthorBookDAO authorBookDAO = new AuthorBookDAO();

    public Book create(String title, int year) {
        if (title == null || title.isBlank()) throw new ResponseException("Название книги не может быть пустым");
        return bookDAO.save(new Book(null, title, year));
    }

    public List<Book> getAll() {
        return bookDAO.findAll();
    }

    public Book getByTitle(String title) {
        return bookDAO.findByTitle(title)
                .orElseThrow(() -> new ResponseException("Книга \"" + title + "\" не найдена"));
    }

    public Book getById(Long id) {
        return bookDAO.findById(id)
                .orElseThrow(() -> new ResponseException("Книга с id=" + id + " не найдена"));
    }

    public Book update(Long id, String newTitle, int newYear) {
        Book book = getById(id);
        book.setTitle(newTitle);
        book.setYear(newYear);
        return bookDAO.update(book);
    }

    public void delete(Long id) {
        bookDAO.deleteById(id);
    }

    public List<Author> getAuthorsByBook(Long bookId) {
        Set<Long> authorIds = authorBookDAO.getAuthorIdsByBook(bookId);
        return authorIds.stream()
                .map(aid -> authorDAO.findById(aid).orElse(null))
                .filter(a -> a != null)
                .collect(Collectors.toList());
    }
}
