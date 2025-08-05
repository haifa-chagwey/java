package com.haifachagwey;

import com.haifachagwey.user.User;
import com.haifachagwey.user.UserDAO;
import com.haifachagwey.user.UserService;

import java.util.Arrays;
import java.util.Scanner;

// Lesson 167 - 169
public class Main {

    public static void main(String[] args) {

        UserService userService = new UserService();

        System.out.println("1️⃣ Book a car");
        System.out.println("2️⃣ View all booked cars");
        System.out.println("3️⃣ View all bookings");
        System.out.println("4️⃣ View available cars");
        System.out.println("5️⃣ View available electric cars");
        System.out.println("6️⃣ View all users");
        System.out.println("7️⃣ Exit");

        Scanner scanner = new Scanner(System.in);
        int option = scanner.nextInt();
        switch(option) {
            case 5:
                displayAllUsers(userService);
                break;
            default:
                System.out.println("Invalid option");
        }
    }

    private static void displayAllUsers(UserService userService) {

        User[] users = userService.getUsers();
        if (users.length == 0) {
            System.out.println("❌ No users in the system");
            return;
        }
        for (User user : users) {
            System.out.println(user);
        }
    }
}