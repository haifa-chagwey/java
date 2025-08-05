package com.haifachagwey;

import java.util.Arrays;

public class WorkingWithArrays {
//    Fixed size
//    Fast for data retrievals
//    Compact memory usage if size is known
//    Delete operation is very hard
//    2D arrays

    public static void main(String[] args) {

//        Size of the array
        String[] colors = new String[5];
        colors[0] = "red";
        colors[1] = "green";
//        Display the content of the array
        System.out.println(Arrays.toString(colors)); // [red, green, null, null, null]
        System.out.println(colors[0]); // red
        System.out.println(colors[1]); // green
        System.out.println(colors[2]); // null
        System.out.println(colors[3]); // null
        System.out.println(colors[4]); // null
        colors[2] = "blue";
        System.out.println(Arrays.toString(colors)); // [red, green, blue, null, null]

        int[] numbers = {1, 2, 3, 4, 5};
//        Once you define the array, you are no longer able to change the size
        System.out.println(Arrays.toString(numbers));
//        Loop through the array
        System.out.println(numbers.length);
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }
        for (int number : numbers) {
            System.out.println(number);
        }
//        Using streams
        Arrays.stream(numbers).forEach(System.out::println);
//        Utility class = Arrays

    }
}
