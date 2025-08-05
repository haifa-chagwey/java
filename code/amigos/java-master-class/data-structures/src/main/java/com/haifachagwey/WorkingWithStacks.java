package com.haifachagwey;
import java.util.Stack;

public class WorkingWithStacks {
//    LIFO (last-in-first-out) stack of objects

    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
//        Get the element that is on the top of the stack
        System.out.println(stack.peek()); // 3
        System.out.println(stack.size()); // 3
//        Remove the element that is on the top of the stack
        System.out.println(stack.pop());
        System.out.println(stack.size()); // 2
        System.out.println(stack.empty());
    }

}
