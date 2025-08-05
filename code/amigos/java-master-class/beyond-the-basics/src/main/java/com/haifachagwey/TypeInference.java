package com.haifachagwey;

public class TypeInference {

//    Not allowed
//    private var brand = "Amigoscode";
    public static void main(String[] args) {
//        Type Inference with var keyword
//        Automatic detection of variable datatype
        var name = "Jamila";
        var age = 22;
//        var keyword is only used for local variables
        printName(name);
    }

//    Not allowed
//    public static void printName(var name) {
//        System.out.println(name);
//    }
    public static void printName(String name) {
        System.out.println(name);
    }

}
