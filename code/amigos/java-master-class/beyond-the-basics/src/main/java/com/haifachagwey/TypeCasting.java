package com.haifachagwey;

public class TypeCasting {

    public static void main(String[] args) {

//        TypeCasting - Convert one data type to another

        System.out.println("Implicit Type (Widening) Casting");
        int balance = 100;
        double balanceInDouble = balance;
        System.out.println(balance); // 100
        System.out.println(balanceInDouble); // 100.00
//        We do not have a loss of data

        System.out.println("Explicit Type (Narrowing) Casting");
        double remainingBalance = 100.55;
        int remainingBalanceInt = (int) remainingBalance;
        System.out.println(remainingBalance); // 100.55
        System.out.println(remainingBalanceInt); // 100
//        We have a loss of data (0.55)

    }
}
