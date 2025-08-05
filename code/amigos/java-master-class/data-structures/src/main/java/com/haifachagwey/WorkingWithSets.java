package com.haifachagwey;

import java.util.*;

public class WorkingWithSets {

//    A collection that contains no duplicate elements
//    Does not guarantee order
//    A bag of balls
    public static void main(String[] args) {
//        Order is not applied with HashSets
//        We can use TreeSet to apply order
        Set<Ball> balls = new LinkedHashSet<>();
        balls.add(new Ball("Blue"));
        balls.add(new Ball("Yellow"));
        balls.add(new Ball("Red"));
        balls.forEach(System.out::println);
/*
        Ball[color=Red]
        Ball[color=Blue]
        Ball[color=Yellow]
 */
        System.out.println(balls.size()); // 3
        balls.add(new Ball("Blue")); // Not allowed
//        Duplicates are not allowed with sets => this is why we use sets
        System.out.println(balls.size()); // 3

        balls.remove(new Ball("Red"));
        System.out.println(balls.size()); // 2
    }

//    record Ball(String color) {}

    static class Ball {

        private String color;

        public Ball(String color) {
            this.color = color;
        }

//        We have to override equals and hashcode in order to work with sets
        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Ball ball = (Ball) o;
            return Objects.equals(color, ball.color);
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(color);
        }

        @Override
        public String toString() {
            return "Ball{" +
                    "color='" + color + '\'' +
                    '}';
        }
    }
}
