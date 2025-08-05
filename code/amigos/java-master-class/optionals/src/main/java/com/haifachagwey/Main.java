package com.haifachagwey;

/* Lesson 206 - 208 */

import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;

public class Main {
    public static void main(String[] args) {

        String lesson = "Optionals";
//        String lesson = null;

//        Handling null pointer exception

//        Method 1:
//        if (lesson == null) {
//            System.out.println("Lesson is null");
//        } else {
//            System.out.println(lesson.toUpperCase());
//        }
//        Method 2:
//        try {
//            System.out.println(lesson.toUpperCase());
//        } catch (NullPointerException e) {
//            System.out.println("Lesson cannot be null");
//        }
//        Method 3:
//        printInUpperCase(lesson);



        Optional<String> lessonOptional = Optional.ofNullable(lesson);
//        System.out.println(lessonOptional.isEmpty());
//        System.out.println(lessonOptional.isPresent());
//        if (lessonOptional.isPresent()) {
//            System.out.println(lessonOptional.get().toUpperCase());
//        } else {
//            System.out.println("Lesson is empty");
//        }
        Consumer<String> stringConsumer = l -> System.out.println(l.toUpperCase());
        Runnable lessonIsEmpty = () -> System.out.println("Lesson is empty");
        lessonOptional.ifPresentOrElse(stringConsumer, lessonIsEmpty);
        String result = lessonOptional
//              If the value is present, return it, otherwise return the default value
                .orElse("Default value");
        System.out.println(result.toUpperCase());
    }

//    public static void printInUpperCase(String input) {
//        Objects.requireNonNull(input, "Input cannot be null");
//        System.out.println(input.toUpperCase());
//    }


}