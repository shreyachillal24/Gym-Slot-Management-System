
package service;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import dao.AdminDAO;
import model.User;

public class AdminService {

    private final AdminDAO adminDAO = new AdminDAO();

    // Check admin authorization
    private void checkAdmin(User admin) {

        if (admin == null ||
                !"ADMIN".equals(admin.getRole())) {

            throw new SecurityException(
                    "Access denied. Admin privileges required.");
        }
    }

    // READ: View all members
    public List<User> getAllMembers(User admin)
            throws SQLException {

        checkAdmin(admin);

        return adminDAO.getAllMembers();
    }

    // READ: Search member by ID
    public Optional<User> getMemberById(
            User admin, int userId) throws SQLException {

        checkAdmin(admin);

        if (userId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid member ID.");
        }

        return adminDAO.getMemberById(userId);
    }

    // UPDATE: Update member details
    public boolean updateMember(
            User admin,
            int userId,
            String name,
            String email) throws SQLException {

        checkAdmin(admin);

        if (userId <= 0 ||
                name == null || name.trim().isEmpty() ||
                email == null || email.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Please enter valid member details.");
        }

        return adminDAO.updateMember(
                userId,
                name.trim(),
                email.trim().toLowerCase()
        );
    }

    // DELETE: Delete member
    public boolean deleteMember(
            User admin, int userId) throws SQLException {

        checkAdmin(admin);

        if (userId <= 0) {
            throw new IllegalArgumentException(
                    "Invalid member ID.");
        }

        return adminDAO.deleteMember(userId);
    }
}
