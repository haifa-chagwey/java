package com.haifachagwey;

public class BreakAndContinue {

    public static void main(String[] args) {
//        Using break when you want to break out of loop
        var numbers = new int[]{1, 2, 3, 4, 5};
        for (int number : numbers) {
            if (number == 3) {
//                Ending the execution of the entire loop
                break;
            }
            System.out.println(number);
        }

        var names = new String[] {"Andre", "Jamila", "Ali", "Jones", "Matt"};
        for (String name : names) {
            if (name.startsWith("A")) {
//                Ending the iteration moving on to the next one
                continue;
            }
            System.out.println(name);
        }
        System.out.println("End");

//        Return keyword: end the execution of a method that does not return anything (void method)
        for (String name : names) {
            if (name.startsWith("J")) {
                return;
            }
            System.out.println(name);
        }
        System.out.println("End of main method");
    }

}