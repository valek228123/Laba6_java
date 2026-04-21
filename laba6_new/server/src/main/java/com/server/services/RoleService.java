package com.server.services;

import com.server.interfaces.Service;
import com.server.model.entities.Role;
import com.server.repositories.RoleDAO;

import java.util.List;

public class RoleService implements Service {

    private final RoleDAO roleDAO = new RoleDAO();

    public List<Role> getAll() {
        return roleDAO.findAll();
    }
}
