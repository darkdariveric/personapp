package org.example.repository;

import org.example.model.Person;
import java.util.List;

public interface PersonRepository {
    Person save(Person person);
    List<Person> findAll();
}
