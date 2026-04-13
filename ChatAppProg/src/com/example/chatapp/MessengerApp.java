package com.example.chatapp;

import java.util.Scanner;

public class MessengerApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserAuth auth = new UserAuth();

        System.out.println("====== CHAT SYSTEM ======");

        // Register
        System.out.println("\nCreate Account");

        System.out.print("Username: ");
        String user = sc.nextLine();

        System.out.print("Password: ");
        String pass = sc.nextLine();

        System.out.print("Phone (+27): ");
        String cell = sc.nextLine();

        String result = auth.signUp(user, pass, cell);
        System.out.println(result);

        // Login
        System.out.println("\nUser Login");

        System.out.print("Enter username: ");
        String loginUser = sc.nextLine();

        System.out.print("Enter password: ");
        String loginPass = sc.nextLine();

        boolean status = auth.signIn(loginUser, loginPass);

        System.out.println(auth.displayLoginMessage(status, loginUser));

        sc.close();
    }
}