package com.haifachagwey;

import java.util.*;

public class WorkingWithMaps {

    public static void main(String[] args) {

//        maps();

        System.out.println(new Person("Jamila")); // com.haifachagwey.WorkingWithMaps$Person@83d0a9e8, Person{name='Jamila'} if we override the toString function
        System.out.println(new Person("Jamila").hashCode()); // -2083477016
        System.out.println(new Person("Jamila").hashCode()); // -2083477016
//        => We get always the same hashcode

        System.out.println("********************************");

        Map<Integer, String> map = new HashMap<>();
        map.put(1, "Hello");
        System.out.println(map.get(1));
//        Output: Hello

        System.out.println("********************************");

//        *********** Custom objects as a key ***********
        Map<Person, Diamond> secondMap = new HashMap<>();
        secondMap.put(new Person("Jamila"), new Diamond("African Diamond"));
        secondMap.put(new Person("Jamila"), new Diamond("New Diamond"));
        secondMap.forEach((key, value) -> System.out.println(key + " -> " + value));

//        Output: null
//        => We get null, this means that no one with this key exists
//        =>  We have to override the equals and hashcode function in Person class in order to get the value of this key
//        Output: Diamond[name=African Diamond]
    }

    private static void maps() {
        Map<Integer, Person> map = new HashMap<>();
//        map.put(key, value);
        map.put(1, new Person("Alex"));
        map.put(2, new Person("Bob"));
        map.put(3, new Person("Eric"));
//        Override the pair with key 3
        map.put(3, new Person("Jack"));
        System.out.println(map); // {1=Person[name=Alex], 2=Person[name=Bob], 3=Person[name=Jack]}
        System.out.println(map.size());
        System.out.println(map.get(1)); // key = 1
        System.out.println(map.containsKey(4)); // false
        System.out.println(map.keySet()); // [1, 2, 3]
        System.out.println(map.values());
        System.out.println(map.entrySet());
        map.entrySet().stream().forEach(x -> System.out.println(x.getKey() + " " + x.getValue()));
        map.remove(3);
        map.forEach((key, person) -> System.out.println(key + " " + person));
    }

    //    record Person(String name) {}
    static class Person {
        //
        String name;

        public Person(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return "Person{" +
                    "name='" + name + '\'' +
                    '}';
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Person person = (Person) o;
            return Objects.equals(name, person.name);
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(name);
        }
    }

    record Diamond(String name) {
    }
}
