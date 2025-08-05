package com.haifachagwey.denuminheritance;

public class Main {

//    An enum class inherits another class => not allowed
//    A class inherits an enum class => not allowed
//    An enum class implements an interface => allowed

    public static void main(String[] args) {
        Size.MEDIUM.displaySize();
    }
}
