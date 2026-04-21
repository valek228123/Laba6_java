package com.server.serializer;

import com.server.model.entities.Author;
import com.server.model.entities.Book;
import com.server.model.entities.Role;
import com.server.model.entities.User;

import java.util.List;
import java.util.stream.Collectors;

public final class Serializer {
    private Serializer() {}

    public static String bookToJson(Book b) {
        return "{\"id\":" + b.getId() + ",\"title\":\"" + b.getTitle() + "\",\"year\":" + b.getYear() + "}";
    }

    public static String authorToJson(Author a) {
        return "{\"id\":" + a.getId() + ",\"name\":\"" + a.getName() + "\"}";
    }

    public static String userToJson(User u) {
        return "{\"id\":" + u.getId() + ",\"login\":\"" + u.getLogin() + "\",\"roleId\":" + u.getRoleId() + "}";
    }

    public static String roleToJson(Role r) {
        return "{\"id\":" + r.getId() + ",\"name\":\"" + r.getName() + "\"}";
    }

    public static <T> String listToJson(List<T> list, java.util.function.Function<T, String> mapper) {
        return "[" + list.stream().map(mapper).collect(Collectors.joining(",")) + "]";
    }
}
