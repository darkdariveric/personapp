package org.example.view;

import org.example.model.Gender;
import org.example.model.Person;

import java.util.List;
import java.util.Scanner;

public class ConsolePersonView implements PersonView {

    private final Scanner scanner = new Scanner(System.in);

    @Override
    public int showMenuAndGetOption() {
        System.out.println("\nDuckCompany, S. A. de C. V.");
        System.out.println("1. Capturar Persona");
        System.out.println("2. Mostrar Personas");
        System.out.println("3. Salir");
        System.out.print("Opción: ");
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    @Override
    public Person readPerson() {
        System.out.print("First name: ");
        String firstName = scanner.nextLine();

        System.out.print("Last name: ");
        String lastName = scanner.nextLine();

        System.out.print("Age: ");
        int age = Integer.parseInt(scanner.nextLine());

        System.out.print("Gender (MALE, FEMALE, OTHER): ");
        Gender gender = Gender.valueOf(scanner.nextLine().toUpperCase());

        return new Person(null, firstName, lastName, age, gender);
    }

    @Override
    public boolean askToCaptureMore() {
        System.out.print("¿Capturar otra persona? (S/N): ");
        return scanner.nextLine().trim().equalsIgnoreCase("S");
    }

    @Override
    public void showPerson(Person person) {
        System.out.println("Persona guardada: " + person);
    }

    @Override
    public void showAllPersons(List<Person> persons) {
        persons.forEach(System.out::println);
    }

    @Override
    public void showMessage(String message) {
        System.out.println(message);
    }

    @Override
    public void showError(String message) {
        System.out.println("Error: " + message);
    }
}
