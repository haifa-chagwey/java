package com.haifachagwey.functionalinterfaces;

import java.util.function.BiPredicate;
import java.util.function.Predicate;

public class _Predicate {

    public static void main(String[] args) {

//        **** Predicate ****
//        Predicate<T> Represents a predicate (boolean-valued function) of one argument.

//        Imperative approach
        System.out.println(startsWith07("07000000000")); // true
        System.out.println(startsWith07("08000000000")); // false
        System.out.println(startsWith07("0700000000")); // false

//        Declarative approach
        Predicate<String> startsWith07Predicate = phoneNumber -> phoneNumber.startsWith("07");
        System.out.println(startsWith07Predicate.test("07000000000")); // true
        System.out.println(startsWith07Predicate.test("08000000000")); // false
        System.out.println(startsWith07Predicate.test("0700000000")); // false

//        Chaining Predicates
        Predicate<String> containsNumber3 = phoneNumber -> phoneNumber.contains("3");

        Predicate<String> startsWith07AndContainsNumber3Predicate = containsNumber3.and(containsNumber3);
        System.out.println(startsWith07AndContainsNumber3Predicate.test("07000000000"));

        Predicate<String> startsWith07OrContainsNumber3Predicate = containsNumber3.or(containsNumber3);
        System.out.println(startsWith07OrContainsNumber3Predicate.test("07000000000"));

    }

//    We use the functional style, we can create an implementation of the Predicate interface using a lambda expression
    static boolean startsWith07(String phoneNumber) {
        return phoneNumber.startsWith("07");
    }
    static boolean containsNumber(String phoneNumber) {
        return phoneNumber.contains("3");
    }
}
