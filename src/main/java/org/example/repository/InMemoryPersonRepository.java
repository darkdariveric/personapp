package org.example.repository;

import org.example.model.Person;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

public class InMemoryPersonRepository implements PersonRepository {

    private final List<Person> people = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public Person save(Person person) {
        Person withId = new Person(
                idGenerator.getAndIncrement(),
                person.firstName(),
                person.lastName(),
                person.age(),
                person.gender()
        );
        people.add(withId);
        return withId;
    }

    @Override
    public List<Person> findAll() {
        return List.copyOf(people);
    }
}
