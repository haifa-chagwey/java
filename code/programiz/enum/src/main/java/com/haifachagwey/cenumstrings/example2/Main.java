package com.haifachagwey.cenumstrings.example2;

public class Main {
    public static void main(String[] args) {
//        We can get the string representation of enum constants using the toString() method or
//        the name() method.
        System.out.println("string value of SMALL is " + Size.SMALL.toString());
        System.out.println("string value of MEDIUM is " + Size.MEDIUM.name());
    }
}
