package org.example;

import org.example.controller.PersonController;
import org.example.model.Gender;
import org.example.model.Person;
import org.example.repository.InMemoryPersonRepository;
import org.example.repository.PersonRepository;
import org.example.service.PersonService;
import org.example.view.ConsolePersonView;
import org.example.view.PersonView;

public class Main {

    static void main() {

        // Repository (persistencia en memoria)
        PersonRepository repository = new InMemoryPersonRepository();

        // Service (lógica de negocio)
        PersonService service = new PersonService(repository);

        // ===== Precarga de datos =====
        service.save(new Person(null, "Juan", "Pérez", 28, Gender.MALE));
        service.save(new Person(null, "María", "López", 34, Gender.FEMALE));
        service.save(new Person(null, "Carlos", "Ramírez", 41, Gender.MALE));
        service.save(new Person(null, "Ana", "Gómez", 22, Gender.FEMALE));
        service.save(new Person(null, "Alex", "Torres", 30, Gender.OTHER));
        // =============================

        // View
        PersonView view = new ConsolePersonView();

        // Controller
        PersonController controller = new PersonController(service, view);

        // Iniciar aplicación
        controller.start();
    }
}
