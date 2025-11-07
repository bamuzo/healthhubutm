package com.example.healthhub.Repo;
import java.util.ArrayList;

import com.example.healthhub.model.User;
public class UsersRepo {
    private static ArrayList<User> usersList = new ArrayList<>();
    
    public static void main(String[] args) {

    }

    static{
         User user1 = new User("Admin", "AdminPass", "ADMIN");
        usersList.add(user1);

        User user2 = new User("User2", "pass2", "USER");
        usersList.add(user2);

        User user3 = new User("User3", "pass3", "USER");
        usersList.add(user3);
    }

    public static boolean validateUser(String username, String password) {
        // Dummy validation logic
        for (User user : usersList) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }

    public static String getRoleByUsername(String username) {
        for (User user : usersList) {
            if (user.getUsername().equals(username)) {
                return user.getRole();
            }
        }
        return null; // or throw an exception if user not found
    }

    public static boolean userExists(String username) {
    for (User user : usersList) {
        if (user.getUsername().equalsIgnoreCase(username)) {
            return true;
        }
    }
    return false;
}

}
