package com.haifachagwey;

public class ThrowingExceptions {

    public static void main(String[] args) {

//        The responsibility of handling the exception is shifted to the main function
        try {
            anna();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    static void anna() throws Exception {
        jamila();
    }

    static void jamila() throws Exception {
        john();
    }

    static void john() throws Exception {
//        john does not want to take the responsibility of handling the exception so he throws it
        divide(10,0);
    }

    public static double divide(int a, int b) throws Exception {
        if (b == 0) {
//            Checked exception
            throw new Exception("Cannot divide by zero");
        }
        return a / b;
    }

    /*
        We should not swallow the exception
         try {
            anna();
        } catch (Exception e) {
        }
    */
}
