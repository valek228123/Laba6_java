package com.server.model.entities;

import java.io.Serializable;
import java.util.Objects;

public class Person implements Serializable {
    private Long id;
    private String firstName;
    private String lastName;

    public Person() {}
    public Person(Long id, String firstName, String lastName) { this.id = id; this.firstName = firstName; this.lastName = lastName; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    @Override public String toString() { return "Person{id=" + id + ", firstName='" + firstName + "', lastName='" + lastName + "'}"; }
    @Override public boolean equals(Object o) { if (this == o) return true; if (!(o instanceof Person p)) return false; return Objects.equals(id, p.id); }
    @Override public int hashCode() { return Objects.hash(id); }
}
