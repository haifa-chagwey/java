package com.haifachagwey.functionalinterfaces;

import java.util.function.Function;

public class _Function {

    public static void main(String[] args) {

//        **** Function ****
//        Function<T,R> Represents a function that accepts one argument and produces a result.

//        Imperative approach
//        Instead of this code we can create an implementation of the Function interface using a lambda expression (or an anonymous class)
        System.out.println(incrementByOne(0));

//        Declarative approach
//        Defining an implementation of the Function interface then returning an instance of this implementation
        Function<Integer, Integer> incrementByOneFunction = ((number) -> number + 1);
        Integer incrementByOneFunctionResult = incrementByOneFunction.apply(0);
        System.out.println(incrementByOneFunctionResult);

        Function<Integer, Integer> multiplyByTenFunction = ((number) -> number * 10);
        Integer multiply = multiplyByTenFunction.apply(incrementByOneFunctionResult);
        System.out.println(multiply);

//      Chaining functions
        Function<Integer, Integer> incrementByOneAndThenMultiplyByTenFunction = incrementByOneFunction.andThen(multiplyByTenFunction);
        Integer incrementByOneAndThenMultiplyByTenFunctionResult = incrementByOneAndThenMultiplyByTenFunction.apply(0);
        System.out.println(incrementByOneAndThenMultiplyByTenFunctionResult);

    }

    static int incrementByOne(int number) {
        return number + 1;
    }


}
