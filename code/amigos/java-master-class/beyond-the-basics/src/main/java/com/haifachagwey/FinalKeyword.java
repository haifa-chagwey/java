package com.haifachagwey;

import java.awt.*;

public class FinalKeyword {

    public static String NAME = "Alex";


    public static void main(String[] args) {
//        Create constants
//        prevent inheritance
//        prevents method overriding
//        final var name = "Alex";
//        Not allowed
//        name = "Jamila";
        System.out.println(NAME);
        final Point p = new Point();
        p.x = 10;
        p.y = 40;
//        Not allowed
//        p = new Point(20, 50);
        System.out.println(Math.PI);
    }
}
