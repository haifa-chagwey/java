package com.haifachagwey;

import java.awt.*;

// Lesson 024 - 042
public class Main {
    public static void main(String[] args) {

        System.out.println("************** Reserved keywords (Lesson 024) **************");
        System.out.println("************** Comments (Lesson 025) **************");
        System.out.println("************** Variables (Lesson 026) **************");
        System.out.println("************** Primitive data types difference (Lesson 027) **************");

        System.out.println("************** Numeric literals with underscore (Lesson 028) **************");
        int amount = 1_000_000_008;
        System.out.println(amount); // 1000000008
        double doubleAmount = 1_000_000.08;
        System.out.println(doubleAmount); // 1000000.08


        System.out.println("************** Arithmetic operators (Lesson 029) **************");
        System.out.println("************** Increment and decrement operators (Lesson 030) **************");
        System.out.println("Increment operator");
        int number = 0;
//        Print the value then increment it by one
        System.out.println(number++);
        System.out.println(number);
        int numberTwo = 0;
//        Increment the value by one then print it
        System.out.println(++numberTwo);
        System.out.println(numberTwo);
        System.out.println("Decrement operator");
        int numberThree = 0;
//        Print the value then decrement it by one
        System.out.println(numberThree--);
        System.out.println(numberThree);
        int numberFour = 0;
//        Decrement the value by one then print it
        System.out.println(--numberFour);
        System.out.println(numberFour);

        System.out.println("************** Comparison operators (Lesson 031) **************");
        System.out.println("************** Shorthand re-assignment (Lesson 032) **************");
//        x += y is x = x + y
//        x -= y is x = x - y
//        x *= y is x = x * y
//        x /= y is x = x / y
//        x %= y is x = x % y
//        x ^= y is x = x ^ y



        System.out.println("************** Naming variables (Lesson 033) **************");


        System.out.println("************** Working with strings (Lesson 034) **************");
        System.out.println("   ".isEmpty()); // false because it length > 0
        System.out.println("   ".isBlank()); // true because there is no text
        System.out.println(" a ".trim()); // "a"

        System.out.println("************** String API documentation (Lesson 035) **************");


        System.out.println("************** Reference types and primitives (Lesson 036) **************");
        int myAge = 25; // Primitive types hold simple values
        Point pointA = new Point(10, 10); // Reference types hold complex values
        System.out.println("pointA = " + pointA); // soutv
//        pointA.move(10,11);

        System.out.println("************** Reference types and primitives differences (Lesson 037) **************");
//        Primitive variables are stored inside the stack and reference variables are stored inside the heap
        Point pointB = new Point(20, 20);
        String brand = "Amigoscode";
//        Check doc folder

        System.out.println("************** Pass by value with primitives (Lesson 038) **************");
        int age = 21;
        int ageCopy = age;
//        We assigned 21 to age then we assigned the value of age to ageCopy, this means ageCopy value becomes 21;
        System.out.println(age); // 21
        System.out.println(ageCopy); // 21
        ageCopy = 30;
        System.out.println(age); // 21
        System.out.println(ageCopy); // 30
//        We Passed the value of age to the increment method
        incrementNumber(age);
        System.out.println(age); // 21

        System.out.println("************** Pass by value with reference types (Lesson 039) **************");
//        Supposing that pointA contains 00001(a reference/address) then pointB will take the value of pointA, this means pointB will contain 00001
        Point pointC = pointA;
        pointC.x = 100;
        System.out.println(pointA); // java.awt.Point[x=100,y=11]
        System.out.println(pointC); // java.awt.Point[x=100,y=11]
        System.out.println(System.identityHashCode(pointA)); // 245257410
        System.out.println(System.identityHashCode(pointC)); // 245257410

//        We passed the value (memory address) of pointC to the incrementPoint method
        incrementPoint(pointC);
        System.out.println(pointA); // java.awt.Point[x=101,y=12]
        System.out.println(pointC); // java.awt.Point[x=101,y=12]
        System.out.println(System.identityHashCode(pointA)); // 245257410
        System.out.println(System.identityHashCode(pointC)); // 245257410

//        A new object is created and a new reference is assigned for pointC
        pointC = new Point(100, 90);
        pointC.y = 55;
        System.out.println(pointA); // java.awt.Point[x=101,y=12]
        System.out.println(pointC); // java.awt.Point[x=100,y=55]
        System.out.println(System.identityHashCode(pointA)); // 245257410
        System.out.println(System.identityHashCode(pointC)); // 1705736037
//        => Java is always pass by value

        System.out.println("************** Arrays (Lesson 040) **************");
        System.out.println("************** 0 and null values for arrays (Lesson 041) **************");
//        By default, the array is filled with 0 when working with primitives and null when working with objects
    }


    static void incrementNumber(int age) {
//        age is a local variable that belongs to the incrementNumber method, it is different from the age variable in the main method
        System.out.println("age inside increment function = " + age); // 21
        ++age;
        System.out.println("age inside increment function = " + age); // 22
    }

    private static void incrementPoint(Point pointC) {
//        pointC is a local variable that belongs to the incrementPoint method, it is different from the pointC variable in the main method, but they both contain the same memory address
        System.out.println(System.identityHashCode(pointC)); // 245257410
        ++pointC.x;
        ++pointC.y;
    }
}