package main;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import model.User;
import service.AuthService;
import service.AdminService;
import session.Session;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    private static final AuthService authService =
            new AuthService();

    private static final AdminService adminService =
            new AdminService();

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== GYM SLOT MANAGEMENT SYSTEM =====");
            System.out.println("1. Member Signup");
            System.out.println("2. Member Login");
            System.out.println("3. Admin Login");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");

            int choice = readInt();

            try {

                switch (choice) {

                    case 1:
                        signup();
                        break;

                    case 2:
                        memberLogin();
                        break;

                    case 3:
                        adminLogin();
                        break;

                    case 4:
                        System.out.println("Application closed.");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (SQLException e) {

                System.out.println(
                        "Database error: " + e.getMessage());

            } catch (IllegalArgumentException
                     | SecurityException e) {

                System.out.println(e.getMessage());
            }
        }
    }

    // MEMBER SIGNUP
    private static void signup() throws SQLException {

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        boolean success =
                authService.signup(name, email, password);

        if (success) {
            System.out.println(
                    "Member registered successfully!");
        } else {
            System.out.println("Registration failed.");
        }
    }

    // MEMBER LOGIN
    private static void memberLogin() throws SQLException {

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        Optional<User> result =
                authService.login(email, password);

        if (result.isPresent()) {

            Session.setCurrentUser(result.get());

            System.out.println("Member login successful!");

            memberMenu();

        } else {
            System.out.println("Invalid member credentials.");
        }
    }

    // ADMIN LOGIN
    private static void adminLogin() throws SQLException {

        System.out.print("Enter admin email: ");
        String email = sc.nextLine();

        System.out.print("Enter admin password: ");
        String password = sc.nextLine();

        Optional<User> result =
                authService.adminLogin(email, password);

        if (result.isPresent()) {

            Session.setCurrentUser(result.get());

            System.out.println("Admin login successful!");

            adminMenu();

        } else {
            System.out.println("Invalid admin credentials.");
        }
    }

    // MEMBER MENU
    private static void memberMenu() {

        while (Session.isLoggedIn()) {

            System.out.println("\n===== MEMBER MENU =====");
            System.out.println("1. View My Profile");
            System.out.println("2. Logout");

            System.out.print("Enter choice: ");

            int choice = readInt();

            switch (choice) {

                case 1:
                    System.out.println(
                            Session.getCurrentUser());
                    break;

                case 2:
                    Session.logout();

                    System.out.println(
                            "Member logged out successfully.");

                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // ADMIN MENU
    private static void adminMenu() {

        while (Session.isLoggedIn()) {

            System.out.println("\n===== ADMIN MENU =====");
            System.out.println("1. View All Members");
            System.out.println("2. Search Member By ID");
            System.out.println("3. Update Member");
            System.out.println("4. Delete Member");
            System.out.println("5. Logout");

            System.out.print("Enter choice: ");

            int choice = readInt();

            User admin = Session.getCurrentUser();

            try {

                switch (choice) {

                    case 1:
                        viewAllMembers(admin);
                        break;

                    case 2:
                        viewMemberById(admin);
                        break;

                    case 3:
                        updateMember(admin);
                        break;

                    case 4:
                        deleteMember(admin);
                        break;

                    case 5:
                        Session.logout();

                        System.out.println(
                                "Admin logged out successfully.");

                        return;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (SQLException e) {

                System.out.println(
                        "Database error: " + e.getMessage());

            } catch (IllegalArgumentException
                     | SecurityException e) {

                System.out.println(e.getMessage());
            }
        }
    }

    // ADMIN: VIEW ALL MEMBERS
    private static void viewAllMembers(User admin)
            throws SQLException {

        List<User> members =
                adminService.getAllMembers(admin);

        if (members.isEmpty()) {
            System.out.println("No members found.");
            return;
        }

        for (User member : members) {
            System.out.println("-----------------------");
            System.out.println(member);
        }
    }

    // ADMIN: SEARCH MEMBER BY ID
    private static void viewMemberById(User admin)
            throws SQLException {

        System.out.print("Enter member ID: ");
        int id = readInt();

        Optional<User> result =
                adminService.getMemberById(admin, id);

        if (result.isPresent()) {
            System.out.println(result.get());
        } else {
            System.out.println("Member not found.");
        }
    }

    // ADMIN: UPDATE MEMBER
    private static void updateMember(User admin)
            throws SQLException {

        System.out.print("Enter member ID: ");
        int id = readInt();

        Optional<User> existing =
                adminService.getMemberById(admin, id);

        if (existing.isEmpty()) {
            System.out.println("Member not found.");
            return;
        }

        System.out.print("Enter new name: ");
        String name = sc.nextLine();

        System.out.print("Enter new email: ");
        String email = sc.nextLine();

        boolean success =
                adminService.updateMember(
                        admin, id, name, email);

        if (success) {
            System.out.println(
                    "Member updated successfully!");
        } else {
            System.out.println("Member update failed.");
        }
    }

    // ADMIN: DELETE MEMBER
    private static void deleteMember(User admin)
            throws SQLException {

        System.out.print("Enter member ID: ");
        int id = readInt();

        Optional<User> existing =
                adminService.getMemberById(admin, id);

        if (existing.isEmpty()) {
            System.out.println("Member not found.");
            return;
        }

        System.out.print(
                "Are you sure you want to delete this member? (yes/no): ");

        String confirmation = sc.nextLine();

        if (!confirmation.equalsIgnoreCase("yes")) {
            System.out.println("Deletion cancelled.");
            return;
        }

        boolean success =
                adminService.deleteMember(admin, id);

        if (success) {
            System.out.println(
                    "Member deleted successfully!");
        } else {
            System.out.println("Member deletion failed.");
        }
    }

    // INPUT HANDLING
    private static int readInt() {

        while (true) {

            String input = sc.nextLine();

            try {
                return Integer.parseInt(input.trim());

            } catch (NumberFormatException e) {

                System.out.print(
                        "Enter a valid number: ");
            }
        }
    }
}