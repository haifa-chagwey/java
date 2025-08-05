package com.haifachagwey;

import java.awt.*;

public class StringsStorage {

    public static void main(String[] args) {

        Point p = new Point(1, 1);
        Point p2 = new Point(1, 1);
        System.out.println(System.identityHashCode(p)); // 245257410
        System.out.println(System.identityHashCode(p2)); // 1705736037
//        => p and p2 contain different memory addresses
//        p and p2 are different objects, and they are stored in the heap memory

        System.out.println();

//        String also is a class in Java
//        Check this !!!
        String name = "Jamila";
        String name2 = "Jamila";
        System.out.println(System.identityHashCode(name)); // 455659002
        System.out.println(System.identityHashCode(name2)); // 455659002
//        => name and name2 contain the same memory address
        String name3 = new String("Jamila");
        System.out.println(System.identityHashCode(name3)); // 250421012
//        name3 contains a different memory address

//        name and name2 are String literals stored in the String pool
//        name3 is a String object stored in the heap memory
    }
}
