package com.haifachagwey.enumeration;

import java.util.Arrays;

//  Lesson 091 - 092: enum
//  Enum allows us to define constants
public class Main {
    public static void main(String[] args) {

//        Using a class
//        String small = SizeConstants.SMALL;
//        System.out.println(small);
//        String medium = SizeConstants.MEDIUM;
//        System.out.println(medium);
//        String large = SizeConstants.LARGE;
//        System.out.println(large);

//        Using an enum
        Size small1 = Size.SMALL;
        System.out.println(small1);
        Size medium1 = Size.MEDIUM;
        System.out.println(medium1);
        Size large1 = Size.LARGE;
        System.out.println(large1);

        System.out.println(Size.valueOf("SMALL"));
        System.out.println(Size.valueOf("MEDIUM"));
        System.out.println(Size.valueOf("LARGE"));

        System.out.println(Arrays.toString(Size.values()));
        for (Size size : Size.values()) {
            System.out.println(size);
        }
    }
}