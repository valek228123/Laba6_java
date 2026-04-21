package com.server.controllers;

import com.server.enums.Operation;
import com.server.network.Request;
import com.server.network.Response;
import com.server.repositories.AuthorBookDAO;
import com.server.serializer.Deserializer;

public class AuthorBookController {

    private final AuthorBookDAO authorBookDAO = new AuthorBookDAO();

    public Response processAuthorBookRelationship(Request request) {
        String data = request.getData();
        Long bookId = Deserializer.getLong(data, "bookId");
        Long authorId = Deserializer.getLong(data, "authorId");
        if (bookId == null || authorId == null) {
            return new Response(false, "Не указан bookId или authorId", null);
        }
        if (request.getOperation() == Operation.JOIN_AUTHOR_BOOK) {
            authorBookDAO.link(bookId, authorId);
            return new Response(true, "Автор id=" + authorId + " привязан к книге id=" + bookId, null);
        } else {
            authorBookDAO.unlink(bookId, authorId);
            return new Response(true, "Автор id=" + authorId + " отвязан от книги id=" + bookId, null);
        }
    }
}
