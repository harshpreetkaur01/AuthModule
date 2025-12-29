package com.components;

import org.example.UserLoginDao;
import org.example.UserRegisterDao;
import org.example.model.*;

import java.io.BufferedReader;
import java.io.IOException;

public class AuthModule {

    private BufferedReader br;
    private boolean isLoggedIn = false;
    private User loggedInUser;
    private LoginResult loginResult;

    public AuthModule(BufferedReader br) {
        this.br = br;
    }

    public void registerUser() throws IOException {
        String email = promptForEmail();
        String username = promptForUsername();
        String password = promptForPassword();

        User user = new User(email, username, password);
        boolean result = UserRegisterDao.registerUser(user);

        if (result) {
            System.out.println("User registered successfully!!!");
        } else {
            System.out.println("Something went wrong!! Try again!!");
        }
    }

    public LoginResult loginUser() throws IOException {
        String email = promptForEmail();
        String password = promptForPassword();

        User user = new User(email, password);
        loginResult = UserLoginDao.LoginUser(user);

        if (loginResult.isSuccess()) {
            isLoggedIn = true;
            loggedInUser = loginResult.getUser();
            System.out.println("User logged in successfully!!!");
            return loginResult;
        } else {
            System.out.println("Authentication failed!!");
            return null;
        }
    }

    public void logout() {
        isLoggedIn = false;
        loggedInUser = null;
        loginResult = null;
        System.out.println("Logged out successfully!!!");
    }

    public boolean isLoggedIn() {
        return isLoggedIn;
    }

    public boolean isAdmin() {
        return loginResult != null && loginResult.isAdmin();
    }

    private String promptForEmail() throws IOException {
        while (true) {
            System.out.println("Enter email:");
            String email = br.readLine();
            if (InputValidator.isValidEmail(email)) {
                return email;
            } else {
                System.out.println("Invalid email format. Please try again.");
            }
        }
    }

    private String promptForPassword() throws IOException {
        while (true) {
            System.out.println("Enter password:");
            String password = br.readLine();
            if (InputValidator.isValidPassword(password)) {
                return password;
            } else {
                System.out.println("Invalid password. Password must be at least 8 characters long, with at least one letter and one number. Please try again.");
            }
        }
    }

    private String promptForUsername() throws IOException {
        while (true) {
            System.out.println("Enter username:");
            String username = br.readLine();
            if (InputValidator.isValidString(username)) {
                return username;
            } else {
                System.out.println("Username cannot be empty. Please enter a valid username.");
            }
        }
    }
}
