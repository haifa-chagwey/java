package com.haifachagwey.functionalinterfaces;

import java.util.function.BiFunction;

public class _BiFunction {

    public static void main(String[] args) {
//        BiFunction<T,U,R> Represents a function that accepts two arguments and produces a result.

//        Imperative approach
        System.out.println(multiplyBy(2, 3));

//        Declarative approach
//        Defining an implementation of the BiFunction interface then returning an instance of this implementation
        BiFunction<Integer, Integer, Integer> multiplyByBiFunction = (number, numberToMultiplyBy) -> number * numberToMultiplyBy;
        System.out.println(multiplyByBiFunction.apply(2, 3));
    }
    static Integer multiplyBy(int number, int numberTomultiplyBy) {
        return number * numberTomultiplyBy;
    }

}
