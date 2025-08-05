package com.haifachagwey;

// Lesson 096
public class Main {
    public static void main(String[] args) {

//        *** Working with strings ***
        String message = "Hello World " + "!!";
        System.out.println(message.endsWith("!!")); // true
        System.out.println(message.startsWith("!!")); // false
        System.out.println(message.length()); // 14
        System.out.println(message.indexOf("H")); // 0
        System.out.println(message.indexOf("e")); // 1
        System.out.println(message.indexOf("sky")); // -1
        System.out.println(message.replace("!", "*")); // Hello World **
        System.out.println(message.toLowerCase()); // hello world !!
        System.out.println(message.toUpperCase()); // HELLO WORLD !!
        System.out.println(" Hello  ".trim());  // Hello
        System.out.println(message.contains("Hello")); // true

//        *** How Strings are stored in memory ***
        System.out.println("How Strings are stored in memory");
        String name = "Jamila";
        String name2 = "Jamila";
//        Instead of creating a new object "Jamila" in memory, Java will reuse the existing object
        System.out.println(System.identityHashCode(name)); // 455659002
        System.out.println(System.identityHashCode(name2)); // 455659002
//        Strings are stored in a special memory area called the String pool

//        *** Strings are immutable ***
//        str contains the memory address of the string object "Jamila"
        String str = "Jamila";
//        str2 contains also the memory address of the string object "Jamila"
        String str2 = str;
        System.out.println(System.identityHashCode(str)); // 455659002
        System.out.println(System.identityHashCode(str2)); // 455659002
//        str2 contains now the memory address of the new string object "Alex"
        str2 = "Alex";
        System.out.println(System.identityHashCode(str)); // 455659002
        System.out.println(System.identityHashCode(str2)); // 250421012


//        *** String Literal vs String Object ***
        String name3 = "Jamila"; // This is a String literal stored in the String pool
        String name4 = new String("Jamila"); // This is a String object stored in the heap memory

//        *** Comparing Strings with == ***
        String s = "Hello";
        String s2 = "Hello";
        String s3 = new String("Hello");
        System.out.println("String equality with == ");
//        We are comparing the memory address
        System.out.println(s == s2); // true
        System.out.println(s == s3); // false

//        *** Comparing Strings with equals() ***
        System.out.println("String equality with equals() ");
//        We are comparing the content
        System.out.println(s.equals(s2)); // true
        System.out.println(s.equals(s3)); // true

//        *** Useful String static methods ***
        String number = String.valueOf(1);
        System.out.println(number); // 1
        String format = String.format("Number %s", number);
        System.out.println(format); // Number 1
        String[] names = { "Jamila", "Alex", "John" };
        String joined = String.join(", ", names);
        System.out.println(joined); // Jamila, Alex, John

    }
}