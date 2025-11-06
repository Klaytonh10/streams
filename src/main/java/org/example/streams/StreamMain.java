package org.example.streams;

import org.example.Person;

import java.util.ArrayList;
import java.util.List;

public class StreamMain {
    public static void main(String[] args) {

        List<Person> people = new ArrayList<>();

        people.add(new Person("Alice", "Johnson", 28));
        people.add(new Person("Brian", "Smith", 34));
        people.add(new Person("Carla", "Nguyen", 22));
        people.add(new Person("David", "Martinez", 45));

        people.forEach(p -> p.getAge());

    }
}
