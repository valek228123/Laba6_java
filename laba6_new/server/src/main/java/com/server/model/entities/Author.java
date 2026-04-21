package com.server.model.entities;

import java.io.Serializable;
import java.util.Objects;

public class Author implements Serializable {
    private Long id;
    private String name;

    public Author() {}
    public Author(Long id, String name) { this.id = id; this.name = name; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @Override public String toString() { return "Author{id=" + id + ", name='" + name + "'}"; }
    @Override public boolean equals(Object o) { if (this == o) return true; if (!(o instanceof Author a)) return false; return Objects.equals(id, a.id); }
    @Override public int hashCode() { return Objects.hash(id); }
}
