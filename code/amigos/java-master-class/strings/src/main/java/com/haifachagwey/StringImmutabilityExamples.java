package com.haifachagwey;

import java.awt.*;

public class StringImmutabilityExamples {
    public static void main(String[] args) {

        String str1 = "Hello";
        str1.concat(" World");
//        Since strings are immutable, the concat function created a new String object "Hello World" and returned its memory address
//        We did not assign the result to a new variable
        System.out.println(str1); // Output: Hello (unchanged)
//        To modify the value, we need to assign the result to a new variable
        String str2 = str1.concat(" World");
//        Since strings are immutable, the concat function created a new String object "Hello World" and returned its memory address
//        We assigned the result to a new variable
        System.out.println(str2); // Output: Hello World


        StringBuilder builder = new StringBuilder("Java");
        builder.append(" Programming");
        System.out.println(builder); // Java Programming
//        *****************************************************

        System.out.println();

        Point p3 = new Point(1, 1);
        Point p4 = p3;
        System.out.println(p3); // java.awt.Point[x=1,y=1]
        System.out.println(p4); // java.awt.Point[x=1,y=1]
        System.out.println(System.identityHashCode(p3)); // 245257410
        System.out.println(System.identityHashCode(p4)); // 245257410
        p4.x = 2;
        System.out.println(p3); // java.awt.Point[x=2,y=1]
        System.out.println(p4); // java.awt.Point[x=2,y=1]
        System.out.println(System.identityHashCode(p3)); // 245257410
        System.out.println(System.identityHashCode(p4)); // 245257410

        System.out.println();

        String s1 = "Hello";
        String s2 = s1;
        System.out.println(s1); // Hello
        System.out.println(s2); // Hello
        System.out.println(System.identityHashCode(s1)); // 455659002
        System.out.println(System.identityHashCode(s2)); // 455659002
        s2 = "Hello World";
        System.out.println(s1); // Hello
        System.out.println(s2); // Hello World
//        Because string are immutable in Java,
//        he does not change the object with reference 455659002 that s2 points to, instead
//        he creates a new object "Hello world" in memory and assigned its memory address to s2

        System.out.println(System.identityHashCode(s1)); // 455659002
        System.out.println(System.identityHashCode(s2)); // 250421012

//        *****************************************************
//          Difference
        Point p = new Point(1, 1);
        changePoint(p); // The reference is passed to the changePoint method
        System.out.println(p); // java.awt.Point[x=2,y=1]

        System.out.println();

        String name = "Jamila";
        System.out.println(System.identityHashCode(name)); // 455659002
        changeName(name); // The reference is passed to the changeName method
//        changeName(455659002);
        System.out.println(System.identityHashCode(name)); // 455659002
        System.out.println(name); // Jamila
    }

    private static void changePoint(Point p) {
        p.x = 2;
    }

    private static void changeName(String name) {
        System.out.println(System.identityHashCode(name)); // 455659002
//        Java will create a new String object "Alex" and assign its memory address to name
        name = "Alex";
        System.out.println(System.identityHashCode(name)); // 250421012
    }

}

