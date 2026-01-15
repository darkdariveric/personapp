package org.example.view;

import org.example.model.Person;
import java.util.List;

public interface PersonView {

    int showMenuAndGetOption();

    Person readPerson();

    boolean askToCaptureMore();

    void showPerson(Person person);

    void showAllPersons(List<Person> persons);

    void showMessage(String message);

    void showError(String message);
}
