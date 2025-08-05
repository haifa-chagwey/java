package com.haifachagwey;

import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Queue;

public class WorkingWithQueues {

//    Queue is an interface that has implementations
//    FIFO (First In First Out)

    public static void main(String[] args) {

//        One implementation of the Queue interface
       LinkedList<Person> linkedList = new LinkedList();
       linkedList.add(new Person("Alex", 21));
       linkedList.add(new Person("Bob", 22));
       linkedList.addFirst(new Person("Eric", 23));
       linkedList.addLast(new Person("Dan", 24));
       ListIterator<Person> personListIterator = linkedList.listIterator();
       while (personListIterator.hasNext()) {
           System.out.println(personListIterator.next());
       }
       while (personListIterator.hasPrevious()) {
           System.out.println(personListIterator.previous());
       }



    }

    private static void queues() {
        Queue<Person> supermarket = new LinkedList<>();
        System.out.println(supermarket.size());
        supermarket.add(new Person("Alex", 21));
        supermarket.add(new Person("Bob", 22));
        supermarket.add(new Person("Jack", 23));
        System.out.println(supermarket.peek()); // Person[name=Alex, age=21]
        System.out.println(supermarket.size());
        System.out.println(supermarket.poll());
        System.out.println(supermarket.size());
    }

    record Person(String name, int age) {}
}
