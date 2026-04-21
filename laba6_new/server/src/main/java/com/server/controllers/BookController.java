package com.server.controllers;

import com.server.model.entities.Author;
import com.server.model.entities.Book;
import com.server.network.Request;
import com.server.network.Response;
import com.server.serializer.Deserializer;
import com.server.serializer.Serializer;
import com.server.services.BookService;

import java.util.List;

public class BookController {

    private final BookService bookService = new BookService();

    public Response createBook(Request request) {
        String data = request.getData();
        String title = Deserializer.getString(data, "title");
        Integer year = Deserializer.getInt(data, "year");
        if (title == null) return new Response(false, "Не указано название книги", null);
        if (year == null) year = 0;
        Book book = bookService.create(title, year);
        return new Response(true, "Книга создана", Serializer.bookToJson(book));
    }

    public Response getAllBooks() {
        List<Book> books = bookService.getAll();
        String json = Serializer.listToJson(books, Serializer::bookToJson);
        return new Response(true, "Список книг (" + books.size() + " шт.)", json);
    }

    public Response getBookByTitle(Request request) {
        String title = Deserializer.getString(request.getData(), "title");
        if (title == null) return new Response(false, "Не указано название", null);
        Book book = bookService.getByTitle(title);
        return new Response(true, "Книга найдена", Serializer.bookToJson(book));
    }

    public Response updateBook(Request request) {
        String data = request.getData();
        Long id = Deserializer.getLong(data, "id");
        String title = Deserializer.getString(data, "title");
        Integer year = Deserializer.getInt(data, "year");
        if (id == null) return new Response(false, "Не указан id книги", null);
        if (title == null) return new Response(false, "Не указано название", null);
        if (year == null) year = 0;
        Book book = bookService.update(id, title, year);
        return new Response(true, "Книга обновлена", Serializer.bookToJson(book));
    }

    public Response deleteBook(Request request) {
        Long id = Deserializer.getLong(request.getData(), "id");
        if (id == null) return new Response(false, "Не указан id книги", null);
        bookService.delete(id);
        return new Response(true, "Книга id=" + id + " удалена", null);
    }

    public Response getAuthors(Request request) {
        Long bookId = Deserializer.getLong(request.getData(), "bookId");
        if (bookId == null) return new Response(false, "Не указан bookId", null);
        List<Author> authors = bookService.getAuthorsByBook(bookId);
        String json = Serializer.listToJson(authors, Serializer::authorToJson);
        return new Response(true, "Авторы книги id=" + bookId + " (" + authors.size() + " шт.)", json);
    }
}
