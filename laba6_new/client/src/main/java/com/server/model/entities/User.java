package com.server.model.entities;

import java.io.Serializable;
import java.util.Objects;

public class User implements Serializable {
    private Long id;
    private String login;
    private String passwordHash;
    private Long roleId;

    public User() {}
    public User(Long id, String login, String passwordHash, Long roleId) { this.id = id; this.login = login; this.passwordHash = passwordHash; this.roleId = roleId; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
    public Long getRoleId() { return roleId; }
    public void setRoleId(Long roleId) { this.roleId = roleId; }

    @Override public String toString() { return "User{id=" + id + ", login='" + login + "', roleId=" + roleId + "}"; }
    @Override public boolean equals(Object o) { if (this == o) return true; if (!(o instanceof User u)) return false; return Objects.equals(id, u.id); }
    @Override public int hashCode() { return Objects.hash(id); }
}
