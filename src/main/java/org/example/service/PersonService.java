package org.example.service;

import org.example.model.Person;
import org.example.repository.PersonRepository;

import java.util.List;

public class PersonService {

    private final PersonRepository repository;

    public PersonService(PersonRepository repository) {
        this.repository = repository;
    }

    public Person save(Person person) {
        return repository.save(person);
    }

    public List<Person> findAll() {
        return repository.findAll();
    }
}
