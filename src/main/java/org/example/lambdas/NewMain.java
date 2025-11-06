package org.example.lambdas;

import org.example.Person;

import java.util.ArrayList;
import java.util.List;

public class NewMain {
    public static void main(String[] args) {

        String lastName = "Smith";

        ArrayList<Person> people = new ArrayList<>();

        people.add(new Person("Alice", "Johnson", 28));
        people.add(new Person("Brian", "Smith", 34));
        people.add(new Person("Carla", "Nguyen", 22));
        people.add(new Person("David", "Martinez", 45));

        List<Person> matchingEmps = people.stream()
                .filter(p -> p.getLastName().equalsIgnoreCase(lastName))
                .toList();

        System.out.println("Matching: " + matchingEmps);
    }
}
