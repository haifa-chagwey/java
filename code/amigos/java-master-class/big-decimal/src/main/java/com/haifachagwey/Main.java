package com.haifachagwey;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        double numberOne = 0.2;
        double numberTwo = 0.3;
        System.out.println(numberTwo - numberOne);

        BigDecimal number1 = new BigDecimal("0.2");
        BigDecimal number2 = new BigDecimal("0.3");
        System.out.println(number2.subtract(number1));

        System.out.println(BigDecimal.TEN);
        System.out.println(BigDecimal.TEN.add(BigDecimal.ONE));
        System.out.println(BigDecimal.TEN.max(BigDecimal.ZERO));
        System.out.println(BigDecimal.TEN.compareTo(new BigDecimal("11")));
        
    }
}