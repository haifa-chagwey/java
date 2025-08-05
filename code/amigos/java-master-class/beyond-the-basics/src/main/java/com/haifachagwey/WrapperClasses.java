package com.haifachagwey;

public class WrapperClasses {
    public static void main(String[] args) {
//        Primitive Data Type Wrapper Class
//        - byte -> Byte
//        - short -> Short
//        - int -> Integer
//        - long -> Long
//        - float -> Float
//        - double -> Double
//        - boolean -> Boolean
//        - char -> Char
//        Primitives are stored within the stack and objects are stored within the heap
//        Wrapper classes have a big advantages when using generics

        Integer age = 20;
        Double price = 206.33;
        var agestr = "55";
//        Convert it to an integer
        int a = Integer.parseInt(agestr);
        System.out.println(a);
        double b = Double.parseDouble(agestr);
        System.out.println(b);

        System.out.println(Integer.max(-1, 5));
    }
}
