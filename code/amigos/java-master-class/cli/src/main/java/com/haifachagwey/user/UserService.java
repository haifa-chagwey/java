package com.haifachagwey.user;

public class UserService {

    private final UserDAO userDAO;

    public UserService() {
        userDAO = new UserDAO();
    }

    public User[] getUsers() {
      return userDAO.getUsers();
    }
}
