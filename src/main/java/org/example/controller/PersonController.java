package org.example.controller;

import org.example.model.Person;
import org.example.service.PersonService;
import org.example.view.PersonView;

public class PersonController {

    private final PersonService service;
    private final PersonView view;

    public PersonController(PersonService service, PersonView view) {
        this.service = service;
        this.view = view;
    }

    public void start() {
        boolean running = true;

        while (running) {
            switch (view.showMenuAndGetOption()) {
                case 1 -> capturePersons();
                case 2 -> view.showAllPersons(service.findAll());
                case 3 -> {
                    view.showMessage("Saliendo...");
                    running = false;
                }
                default -> view.showError("Opción inválida");
            }
        }
    }

    private void capturePersons() {
        do {
            try {
                Person person = view.readPerson();
                view.showPerson(service.save(person));
            } catch (Exception e) {
                view.showError(e.getMessage());
            }
        } while (view.askToCaptureMore());
    }
}
