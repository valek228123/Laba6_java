package com.server.controllers;

import com.server.model.entities.Author;
import com.server.network.Response;
import com.server.serializer.Serializer;
import com.server.services.AuthorService;

import java.util.List;

public class AuthorController {

    private final AuthorService authorService = new AuthorService();

    public Response getAllAuthors() {
        List<Author> authors = authorService.getAll();
        String json = Serializer.listToJson(authors, Serializer::authorToJson);
        return new Response(true, "Список авторов (" + authors.size() + " шт.)", json);
    }
}
