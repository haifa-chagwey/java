package com.haifachagwey.inheritance;

public class Main {
    public static void main(String[] args) {

        Programmer programmer = new Programmer(
                "Jamal",
                21,
                "London",
                "Full Stack",
                new String[]{"Java", "Python", "JavaScript"});
        programmer.writeSomeCode();
    }
}