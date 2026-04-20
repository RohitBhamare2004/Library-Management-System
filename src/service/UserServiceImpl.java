package service;

import model.LibraryData;
import model.User;


public class UserServiceImpl implements I_UserService {

    @Override
    public void addUser(User user) {

        if (LibraryData.users.containsKey(user.getUserId())) {
            System.out.println("User already exists!");
            return;
        }

        LibraryData.users.put(user.getUserId(), user);
        System.out.println("User added successfully!");
    }

    @Override
    public void viewUsers() {

        if (LibraryData.users.isEmpty()) {
            System.out.println("No users available.");
            return;
        }

        for (User u : LibraryData.users.values()) {
            System.out.println(u);
        }
    }
}