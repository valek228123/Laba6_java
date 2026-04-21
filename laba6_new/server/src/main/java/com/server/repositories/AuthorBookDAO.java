package com.server.repositories;

import java.util.*;

public class AuthorBookDAO {

    // bookId -> set of authorIds
    private static final Map<Long, Set<Long>> bookAuthors = new HashMap<>();

    static {
        // Война и мир -> Толстой
        bookAuthors.computeIfAbsent(1L, k -> new HashSet<>()).add(1L);
        // Мастер и Маргарита -> Булгаков
        bookAuthors.computeIfAbsent(2L, k -> new HashSet<>()).add(2L);
        // Преступление и наказание -> Достоевский
        bookAuthors.computeIfAbsent(3L, k -> new HashSet<>()).add(3L);
    }

    public void link(Long bookId, Long authorId) {
        bookAuthors.computeIfAbsent(bookId, k -> new HashSet<>()).add(authorId);
    }

    public void unlink(Long bookId, Long authorId) {
        Set<Long> authors = bookAuthors.get(bookId);
        if (authors != null) authors.remove(authorId);
    }

    public Set<Long> getAuthorIdsByBook(Long bookId) {
        return bookAuthors.getOrDefault(bookId, Collections.emptySet());
    }
}
