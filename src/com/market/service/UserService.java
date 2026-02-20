package com.market.service;

import com.market.dao.UserDAO;
import com.market.model.User;

public class UserService {

    private UserDAO userDAO = new UserDAO();
    private int userIdCounter = 1;

    public void createUser(String name, String email) {
        User user = new User(userIdCounter++, name, email);
        userDAO.save(user);
    }

    public void showAllUsers() {
        userDAO.printAllUsers();
    }
}