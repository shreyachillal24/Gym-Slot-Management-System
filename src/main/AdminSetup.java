package main;

import java.sql.SQLException;
import java.util.Scanner;

import service.AuthService;

public class AdminSetup {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AuthService authService = new AuthService();

        try {

            System.out.println("===== CREATE ADMIN ACCOUNT =====");

            System.out.print("Enter admin name: ");
            String name = sc.nextLine();

            System.out.print("Enter admin email: ");
            String email = sc.nextLine();

            System.out.print("Enter admin password: ");
            String password = sc.nextLine();

            boolean success =
                    authService.createAdminAccount(
                            name, email, password);

            if (success) {
                System.out.println(
                        "Admin account created successfully!");
            } else {
                System.out.println(
                        "Admin account creation failed.");
            }

        } catch (SQLException | IllegalArgumentException e) {

            System.out.println("Error: " + e.getMessage());

        } finally {
            sc.close();
        }
    }
}