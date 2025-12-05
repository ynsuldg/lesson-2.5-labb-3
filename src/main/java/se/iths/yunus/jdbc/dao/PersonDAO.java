package se.iths.yunus.jdbc.dao;

import se.iths.yunus.jdbc.model.Person;

import java.util.List;

public interface PersonDAO {

    void insert(Person person);

    List<Person> findAll();
}