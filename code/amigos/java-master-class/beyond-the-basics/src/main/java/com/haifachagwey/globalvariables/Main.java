package com.haifachagwey.globalvariables;

public class Main {

//    Global variable accessible only within the class
    private static final String BRAND = "Amigoscode";
//    Global variable accessible within and outside the class

    public static final double PI = 3.14;

    public static void main(String[] args) {
//        Local variable
        var country = "Tunisia";
        var BRAND = "Adidas";
        System.out.println(BRAND);
        foo();
    }

    private static void foo() {
//        System.out.println(country); // Not allowed
        System.out.println(BRAND);
    }
}
