package com.haifachagwey.functionalinterfaces;

import java.util.function.BiPredicate;

public class _BiPredicate {

    public static void main(String[] args) {

//        BiPredicate<T,U> Represents a predicate (boolean-valued function) of two arguments.
        BiPredicate<String, String> areBothEqual = (string1, string2) -> string1.equals(string2);
    }
}
