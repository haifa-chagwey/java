package com.haifachagwey.benumconstructor.example;

public class Main {
    public static void main(String[] args) {
        Size size = Size.SMALL;
//        Since the constructor is private, we cannot access it from outside the class.
//        However, we can use enum constants to call the constructor.
        System.out.println(size.getSize()); // The size is small
        System.out.println("String value of SMALL is " + Size.SMALL.toString());
        System.out.println("String value of MEDIUM is " + Size.MEDIUM.name());
    }
}