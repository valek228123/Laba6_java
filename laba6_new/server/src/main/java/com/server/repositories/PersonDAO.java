package com.server.repositories;

import com.server.interfaces.DAO;
import com.server.model.entities.Person;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class PersonDAO implements DAO<Person, Long> {

    @Override
    public Person save(Person entity) {
        return entity;
    }

    @Override
    public Optional<Person> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public List<Person> findAll() {
        return Collections.emptyList();
    }

    @Override
    public Person update(Person entity) {
        return entity;
    }

    @Override
    public void deleteById(Long id) {
    }
}
