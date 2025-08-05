package com.haifachagwey;

import java.util.Objects;

public class HashFunction {

    public static void main(String[] args) {
        Person person = new Person("John");
        Person person2 = new Person("John");
        System.out.println(person.equals(person2));
        System.out.println(person.hashCode());
        System.out.println(person2.hashCode());
    }

    static class Person {

        private String name;

        public Person(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return "Person{" +
                    "name='" + name + '\'' +
                    '}';
        }

//        @Override
//        public boolean equals(Object o) {
//            if (this == o) return true;
//            if (!(o instanceof Person)) return false;
//            Person person = (Person) o;
//            return Objects.equals(name, person.name);
//        }
//
//        @Override
//        public int hashCode() {
//            return Objects.hash(name);
//        }
    }
}
