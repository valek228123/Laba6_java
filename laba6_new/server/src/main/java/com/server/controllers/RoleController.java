package com.server.controllers;

import com.server.model.entities.Role;
import com.server.network.Response;
import com.server.serializer.Serializer;
import com.server.services.RoleService;

import java.util.List;

public class RoleController {

    private final RoleService roleService = new RoleService();

    public Response getAllRoles() {
        List<Role> roles = roleService.getAll();
        String json = Serializer.listToJson(roles, Serializer::roleToJson);
        return new Response(true, "Список ролей (" + roles.size() + " шт.)", json);
    }
}
