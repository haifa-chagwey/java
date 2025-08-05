package com.haifachagwey;

import java.util.ArrayList;
import java.util.List;

public class WorkingWithLists {

//    Collection: a collection of elements, you can add , remove elements from it
//    List: has one more information

//    An ordered collection aka(also known as) sequence
//    Allow duplicates
//    Not Fixed in size like arrays
//    Fast for data retrievals
//    Various implementations (ArrayList, Stack, Vector, Others)

    public static void main(String[] args) {

//        List objects = new ArrayList();
//        objects.add("blue");
//        objects.add(1);
//        objects.add(2);
//        objects.add(new Date());

        List<String> colors = new ArrayList<>();
        colors.add("red");
        colors.add("green");
        colors.add("blue");
        System.out.println("colors = " + colors);
        System.out.println("colors.size() = " + colors.size());
        System.out.println("colors.contains(\"blue\") = " + colors.contains("blue"));
        System.out.println("colors.contains(\"pink\") = " + colors.contains("pink"));
        System.out.println("colors.get(1) = " + colors.get(1));
        for (String color : colors) {
            System.out.println(color);
        }
        colors.forEach(System.out::println);
        for (int i = 0; i < colors.size(); i++) {
            System.out.println(colors.get(i));
        }
    }

    List<String> unmodifiableColorsList = List.of("red", "green", "blue");
//    Immutable list
}
