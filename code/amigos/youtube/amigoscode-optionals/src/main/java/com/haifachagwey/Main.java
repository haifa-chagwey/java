package com.haifachagwey;


import java.util.Optional;

public class Main {
    public static void main(String[] args) {

//        Optional<String> empty = Optional.empty();
        Optional<String> optional = Optional.ofNullable("Lesson");
        System.out.println(optional.isEmpty());
        System.out.println(optional.isPresent());

        Optional<String> orElse = optional
                .map(s -> s.toUpperCase());

//                .orElse("World");
//                .orElseGet(() -> {
//                    System.out.println("Generating default value");
//                    return "World";
//                });
//                .orElseThrow(() -> new IllegalStateException("No value present"));
        System.out.println(orElse);

        optional.ifPresentOrElse(
                s -> System.out.println("Value is present: " + s),
                () -> System.out.println("Value is absent")
        );
        Person person = new Person("Alice", null);
        System.out.println(person.getEmail().map(String::toLowerCase).orElse("email is not provided"));

        if (person.getEmail().isPresent()) {
            System.out.println(person.getEmail().get().toLowerCase());
        } else {
            System.out.println("email is not provided");
        }
    }

    static class Person {
        private String name;
        private String email;

        public Person(String name, String email) {
            this.name = name;
            this.email = email;
        }
        String getName() {
            return name;
        }
        Optional<String> getEmail() {
            return Optional.ofNullable(email);
        }
    }

}