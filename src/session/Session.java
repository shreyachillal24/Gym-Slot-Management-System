package session;

import model.User;

public class Session {

    private static User currentUser;

    // Set logged-in user
    public static void setCurrentUser(User user) {
        currentUser = user;
    }

    // Get logged-in user
    public static User getCurrentUser() {
        return currentUser;
    }

    // Check login status
    public static boolean isLoggedIn() {
        return currentUser != null;
    }

    // Logout
    public static void logout() {
        currentUser = null;
    }
}