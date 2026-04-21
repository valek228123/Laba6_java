package com.server.controllers;

import com.server.model.entities.User;
import com.server.network.Request;
import com.server.network.Response;
import com.server.serializer.Deserializer;
import com.server.serializer.Serializer;
import com.server.services.UserService;

import java.util.List;

public class UserController {

    private final UserService userService = new UserService();

    public Response login(Request request) {
        String data = request.getData();
        String login = Deserializer.getString(data, "login");
        String password = Deserializer.getString(data, "password");
        if (login == null || password == null) return new Response(false, "Не указан логин или пароль", null);
        User user = userService.login(login, password);
        return new Response(true, "Добро пожаловать, " + user.getLogin() + "!", Serializer.userToJson(user));
    }

    public Response register(Request request) {
        String data = request.getData();
        String login = Deserializer.getString(data, "login");
        String password = Deserializer.getString(data, "password");
        Long roleId = Deserializer.getLong(data, "roleId");
        if (login == null || password == null) return new Response(false, "Не указан логин или пароль", null);
        if (roleId == null) roleId = 2L;
        User user = userService.register(login, password, roleId);
        return new Response(true, "Пользователь зарегистрирован", Serializer.userToJson(user));
    }

    public Response getAllUsers() {
        List<User> users = userService.getAll();
        String json = Serializer.listToJson(users, Serializer::userToJson);
        return new Response(true, "Список пользователей (" + users.size() + " шт.)", json);
    }

    public Response readEntity(Request request) {
        Long id = Deserializer.getLong(request.getData(), "id");
        if (id == null) return new Response(false, "Не указан id", null);
        User user = userService.getById(id);
        return new Response(true, "Пользователь найден", Serializer.userToJson(user));
    }

    public Response updateEntity(Request request) {
        String data = request.getData();
        Long id = Deserializer.getLong(data, "id");
        String login = Deserializer.getString(data, "login");
        String password = Deserializer.getString(data, "password");
        Long roleId = Deserializer.getLong(data, "roleId");
        if (id == null) return new Response(false, "Не указан id", null);
        if (login == null) return new Response(false, "Не указан логин", null);
        if (password == null) return new Response(false, "Не указан пароль", null);
        if (roleId == null) roleId = 2L;
        User user = userService.update(id, login, password, roleId);
        return new Response(true, "Пользователь обновлён", Serializer.userToJson(user));
    }

    public Response deleteUser(Request request) {
        Long id = Deserializer.getLong(request.getData(), "id");
        if (id == null) return new Response(false, "Не указан id", null);
        userService.delete(id);
        return new Response(true, "Пользователь id=" + id + " удалён", null);
    }
}
