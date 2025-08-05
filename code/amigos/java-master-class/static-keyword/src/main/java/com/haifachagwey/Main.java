package com.haifachagwey;

import static java.lang.Math.max;
import static java.lang.Math.min;

//  Lesson 154 - 158
public class Main {

//    Static blocks run only once when the class is first loaded
    static {
        System.out.println("Start static initialization in Main class");
        System.out.println("End static initialization in Main class");
    }
    public static void main(String[] args) {
        System.out.println("Number of persons = " + Person.getNbOfPersons());
//        We can use the static keyword on an attribute, method, block, and nested class.
        new Person();
        new Person();
//        System.out.println(Math.max);
//        System.out.println(max(1, 2));
    }
}

// Output:
//        Start static initialization in Main class
//        End static initialization in Main class
//        Start static initialization block
//        End static initialization block
//        Number of persons = 0
//        Start instance initialization block
//        End instance initialization block
//        Invoking default constructor
//        Start instance initialization block
//        End instance initialization block
//        Invoking default constructor