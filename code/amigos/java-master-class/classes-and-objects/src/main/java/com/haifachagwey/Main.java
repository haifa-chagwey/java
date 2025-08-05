package com.haifachagwey;

// Lesson 132
public class Main {
    public static void main(String[] args) {

//        Creating classes for different purposes
//        1. Modeling the real world
//        2. Performing the business logic
//        3. Storing the data

//        *** ToString (Lesson 139) ***
//        Printing the string representation of the object

        System.out.println("************** Comparing objects with == (Lesson 144) **************");
        Cat cat = new Cat("Rosie", 2, "White");
        Cat cat2 = new Cat("Rosie", 2, "White");
        System.out.println(cat == cat2); // false, We are comparing the memory address of the objects

        System.out.println("************** Comparing objects with equals method (Lesson 145) **************");
        System.out.println(cat.equals(cat2)); // false, also the equals method compares the memory address of the objects
//    We have to override the equals method in the Cat class to compare the values of the objects

        System.out.println("************** Generating Equals method (Lesson 146) **************");
        System.out.println("************** Equals explained (Lesson 147) **************");
        System.out.println("************** Generating Code (Lesson 148) **************");
        System.out.println("************** Person and cats example (Lesson 149) **************");
        Cat[] cats = {cat, cat2};
        Person person = new Person(
                "John",
                "Doe",
                Gender.MALE,
                cats
        );

        System.out.println("************** POJOS (Lesson 150) **************");
//        plain old java objects
//        Ordinary java object
//        Does not have association with any framework
//        Does not extend any class
//        Does not implement any interface
//        Does not have any annotations

        System.out.println("************** Java Bean (Lesson 151) **************");
//        A java bean is a POJO that has the following characteristics
//        1. Private fields
//        2. Public getters and setters
//        3. A no-args constructor
//        4. Implements the serializable interface


    }


}