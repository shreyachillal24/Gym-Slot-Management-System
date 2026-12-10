
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import model.User;
import util.DBConnection;

public class AdminDAO {

    // READ: View all members
    public List<User> getAllMembers() throws SQLException {

        List<User> members = new ArrayList<>();

        String sql = "SELECT USER_ID, NAME, EMAIL, ROLE, CREATED_AT "
                   + "FROM USERS "
                   + "WHERE ROLE = 'MEMBER' "
                   + "ORDER BY USER_ID";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                User user = mapMember(rs);

                members.add(user);
            }
        }

        return members;
    }

    // READ: Search member by ID
    public Optional<User> getMemberById(int userId)
            throws SQLException {

        String sql = "SELECT USER_ID, NAME, EMAIL, ROLE, CREATED_AT "
                   + "FROM USERS "
                   + "WHERE USER_ID = ? AND ROLE = 'MEMBER'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return Optional.of(mapMember(rs));
                }
            }
        }

        return Optional.empty();
    }

    // UPDATE: Update member details
    public boolean updateMember(
            int userId, String name, String email)
            throws SQLException {

        String sql = "UPDATE USERS "
                   + "SET NAME = ?, EMAIL = ? "
                   + "WHERE USER_ID = ? AND ROLE = 'MEMBER'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setInt(3, userId);

            return ps.executeUpdate() > 0;
        }
    }

    // DELETE: Delete member
    public boolean deleteMember(int userId)
            throws SQLException {

        String sql = "DELETE FROM USERS "
                   + "WHERE USER_ID = ? AND ROLE = 'MEMBER'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            return ps.executeUpdate() > 0;
        }
    }

    // Convert ResultSet into User object
    private User mapMember(ResultSet rs) throws SQLException {

        User user = new User();

        user.setUserId(rs.getInt("USER_ID"));
        user.setName(rs.getString("NAME"));
        user.setEmail(rs.getString("EMAIL"));
        user.setRole(rs.getString("ROLE"));
        user.setCreatedAt(rs.getTimestamp("CREATED_AT"));

        return user;
    }
}
