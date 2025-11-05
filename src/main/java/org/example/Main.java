package org.example;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ArrayList<Person> people = new ArrayList<>();

        Person p1 = new Person("Alice", "Johnson", 28);
        Person p2 = new Person("Brian", "Smith", 34);
        Person p3 = new Person("Carla", "Nguyen", 22);
        Person p4 = new Person("David", "Martinez", 45);
        Person p5 = new Person("Ella", "Thompson", 19);
        Person p6 = new Person("Frank", "Watanabe", 52);
        Person p7 = new Person("Grace", "O'Connor", 31);
        Person p8 = new Person("Henry", "Patel", 27);
        Person p9 = new Person("Isabel", "Kim", 40);
        Person p10 = new Person("Jack", "Rodriguez", 36);

        people.add(p1);
        people.add(p2);
        people.add(p3);
        people.add(p4);
        people.add(p5);
        people.add(p6);
        people.add(p7);
        people.add(p8);
        people.add(p9);
        people.add(p10);

        System.out.println("Enter a name: ");
        String name = scanner.nextLine();
        ArrayList<Person> matchingPeople = new ArrayList<>();

        for (Person person : people) {
            if (person.getFirstName().equalsIgnoreCase(name) || person.getLastName().equalsIgnoreCase(name)) {
                matchingPeople.add(person);
            }
        }

        for (Person person : matchingPeople) {
            System.out.println(person.getFirstName() + " " + person.getLastName());
        }

        int ageTotal = 0;

        for (Person person : people) {
            ageTotal += person.getAge();
        }

        int averageAge = +ageTotal / people.size();

        System.out.println("average age: " + averageAge);

        Collections.sort(people);
        System.out.println(people.get(0).getAge());
        System.out.println(people.get(people.size() - 1).getAge());
    }
}