package com.market.dao;

import com.market.model.User;

public class UserDAO {

    private User[] users = new User[100];
    private int count = 0;

    public void save(User user) {
        if (count < users.length) {
            users[count] = user;
            count++;
            System.out.println("User added successfully!");
        } else {
            System.out.println("User storage is full!");
        }
    }

    public void printAllUsers() {
        if (count == 0) {
            System.out.println("No users found.");
            return;
        }

        for (int i = 0; i < count; i++) {
            System.out.println(
                    users[i].getId() + " | " +
                            users[i].getName() + " | " +
                            users[i].getEmail()
            );
        }
    }
}