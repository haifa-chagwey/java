package com.haifachagwey.imperative;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

import static com.haifachagwey.imperative.Main.Gender.*;

public class Main {
    public static void main(String[] args) {

        List<Person> people = List.of(
                new Person("John", MALE),
                new Person("Maria", FEMALE),
                new Person("Aisha", FEMALE),
                new Person("Alex", MALE),
                new Person("Alice", FEMALE)
        );
        // Imperative approach
        List<Person> females = new ArrayList<>();
        for (Person person : people) {
            if (FEMALE.equals(person.gender)) {
                females.add(person);
            }
        }
        for (Person female : females) {
            System.out.println(female);
        }

        // Declarative approach
//        To implement the Predicate interface, the test method of the implementation should return a boolean value
//        => the equals method returns a boolean

//        Implement the Predicate interface using a lambda expression
        Predicate<Person> personPredicate = person -> FEMALE.equals(person.gender); // Implements the Predicate interface and returns an instance of this implementation

//        Implement the Predicate interface using an anonymous class
//        Predicate<Person> personPredicate = new Predicate<Person>() {
//            @Override
//            public boolean test(Person person) {
//                return FEMALE.equals(person.gender);
//            }
//        };

        Consumer<Person> println = System.out::println;
        people.stream()
//        The filter function takes an instance of an implementation of the Predicate interface
                .filter(person -> FEMALE.equals(person.gender))
                .toList()
                .forEach(println);
    }

    static class Person {
        private final String name;
        private final Gender gender;

        Person(String name, Gender gender) {
            this.name = name;
            this.gender = gender;
        }

        @Override
        public String toString() {
            return "Person{" +
                    "name='" + name + '\'' +
                    ", Gender=" + gender +
                    '}';
        }
    }

    enum Gender {
        MALE, FEMALE
    }

}