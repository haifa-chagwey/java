package com.haifachagwey.functionalinterfaces;

import java.util.List;
import java.util.function.Supplier;

public class _Supplier {

    public static void main(String[] args) {
//        **** Supplier ****
//        Supplier<T> Represents a supplier of results.
        System.out.println(getDBConnectionUrl());
        System.out.println(getDBConnectionUrlSupplier.get());
        System.out.println(getDBConnectionUrlsSupplier.get());
    }
    static String getDBConnectionUrl() {
        return "jdbc:postgresql://localhost:5432/users";
    }

    static Supplier<String> getDBConnectionUrlSupplier = () -> "jdbc:postgresql://localhost:5432/users";
    static Supplier<List<String>> getDBConnectionUrlsSupplier = () -> List.of(
            "jdbc:postgresql://localhost:5432/users",
            "jdbc:postgresql://localhost:5432/countries"
            );

}
