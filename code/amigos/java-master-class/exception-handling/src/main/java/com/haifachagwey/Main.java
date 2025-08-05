package com.haifachagwey;

import java.io.File;
import java.io.IOException;

// 114 - 127
public class Main {
    public static void main(String[] args) {
//        We don't want the application to crash
//        If it fails, it catches the exception, and it does not care for the rest of code
        try {
            int number = Integer.parseInt("1x");
            System.out.println(number);
            for (int i = 10; i > 0; i--) {
                System.out.println(10 / i);
            }
            System.out.println("end");

//        } catch (NumberFormatException e) {
//            System.out.println("Failed to parse");
//        } catch (ArithmeticException e) {
//            System.out.println("Cannot divide by zero");
//        }

//        Or we can combine them
//        } catch (NumberFormatException | ArithmeticException e) {
//            System.out.println(e.getMessage());
//            e.printStackTrace();
//        }

//        When you do not know the type of exception that is being thrown
        } catch (Exception e) {
            System.out.println(e.getMessage());;

//        This section will get executed regardless
//        Mainly used for clean up purposes (ex: DB connection)
        } finally {
            System.out.println("Finally always run");
        }
/*
            Output:
            For input string: "1x"
            Finally always run
        */
//        ***** Checked and Unchecked exceptions *****

//      Unchecked Exceptions / Runtime Exceptions: thrown during the execution of the program
//      It is not necessary to dealt with them
        try {
//            The parseInt throws NumberFormatException during the execution of the program if the string does not contain a parsable integer
            int number = Integer.parseInt("1x");
            System.out.println(number);
            System.out.println("End");
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
//      Checked Exception / Compile Time Exception: the exception must be dealt before code compilation otherwise
//      you can't run your code.
//      All classes that are not subclasses of RuntimeException are Checked exceptions
//      We should deal with the checked exception: either we handle it (surround it with try/catch) or
//      we throw the exception (add exception to method signature ) and shift the responsibility
//      of handling it to another one
        try {
            File file = new File("src/foo.txt");
            if (!file.exists()) {
                file.createNewFile();
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
//        Custom Exceptions
        try {
            divide(10, 0);
        } catch (MyCheckedException e) {
            System.out.println(e.getMessage());
        }
    }

    public static double divide(int a, int b) throws MyCheckedException {
        if (b == 0) {
            throw new MyCheckedException("Cannot divide by zero");
        }
        return a / b;
    }
}




