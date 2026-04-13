package com.example.chatapp;

public class UserAuth {

    private user currentUser;

    // Check username
    public boolean isUsernameValid(String username) {
        if (username == null) {
            return false;
        }

        return username.contains("_") && username.length() <= 5;
    }

    // Check password
    public boolean isPasswordValid(String password) {

        if (password == null || password.length() < 8) {
            return false;
        }

        boolean upperFound = false;
        boolean digitFound = false;
        boolean symbolFound = false;

        for (char letter : password.toCharArray()) {

            if (Character.isUpperCase(letter)) {
                upperFound = true;
            }

            if (Character.isDigit(letter)) {
                digitFound = true;
            }

            if (!Character.isLetterOrDigit(letter)) {
                symbolFound = true;
            }
        }

        return upperFound && digitFound && symbolFound;
    }

    // Check cellphone
    public boolean isPhoneValid(String cellphone) {
        return cellphone != null && cellphone.matches("^\\+27\\d{9}$");
    }

    // Register
    public String signUp(String username, String password, String cellphone) {

        if (!isUsernameValid(username)) {
            return "Username format is invalid.";
        }

        if (!isPasswordValid(password)) {
            return "Password does not meet requirements.";
        }

        if (!isPhoneValid(cellphone)) {
            return "Phone number is invalid.";
        }

        currentUser = new user(username, password, cellphone);

        return "Account created successfully.";
    }

    // Login
    public boolean signIn(String username, String password) {

        if (currentUser == null) {
            return false;
        }

        boolean sameUsername = currentUser.getUsername().equals(username);
        boolean samePassword = currentUser.getPassword().equals(password);

        return sameUsername && samePassword;
    }

    // Login message
    public String displayLoginMessage(boolean loginStatus, String username) {

        if (!loginStatus) {
            return "Login unsuccessful. Please check your details.";
        }

        String welcomeName = username.replace("_", " ");

        return "Welcome back, " + welcomeName + "!";
    }
}