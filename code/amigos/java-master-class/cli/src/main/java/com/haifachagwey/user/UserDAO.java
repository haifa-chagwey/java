package com.haifachagwey.user;

import java.util.UUID;


public class UserDAO {

    private static User[] users;

    static {
        users = new User[]{
                new User(UUID.randomUUID(), "James", "Bond"),
                new User(UUID.randomUUID(), "Jamila", "Smith"),
        };
    }
    public User[] getUsers() {
        return users;
    }
}
