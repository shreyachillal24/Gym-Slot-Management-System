package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.Optional;

import model.User;
import util.DBConnection;

public class UserDAO {
	
	    // CREATE: Register user
	    public boolean register(User user) throws SQLException {

	        String sql = "INSERT INTO USERS "
	                   + "(NAME, EMAIL, PASSWORD, ROLE) "
	                   + "VALUES (?, ?, ?, ?)";

	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setString(1, user.getName());
	            ps.setString(2, user.getEmail());
	            ps.setString(3, user.getPassword());
	            ps.setString(4, user.getRole());

	            return ps.executeUpdate() > 0;
	        }
	    }

	    // READ: Find user by email
	    public Optional<User> findByEmail(String email)
	            throws SQLException {

	        String sql = "SELECT * FROM USERS WHERE EMAIL = ?";

	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setString(1, email);

	            try (ResultSet rs = ps.executeQuery()) {

	                if (rs.next()) {
	                    return Optional.of(mapUser(rs));
	                }
	            }
	        }

	        return Optional.empty();
	    }

	    // READ: Find user by ID
	    public Optional<User> findById(int userId)
	            throws SQLException {

	        String sql = "SELECT * FROM USERS WHERE USER_ID = ?";

	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setInt(1, userId);

	            try (ResultSet rs = ps.executeQuery()) {

	                if (rs.next()) {
	                    return Optional.of(mapUser(rs));
	                }
	            }
	        }

	        return Optional.empty();
	    }

	    // Check duplicate email
	    public boolean emailExists(String email)
	            throws SQLException {

	        String sql = "SELECT 1 FROM USERS WHERE EMAIL = ?";

	        try (Connection con = DBConnection.getConnection();
	             PreparedStatement ps = con.prepareStatement(sql)) {

	            ps.setString(1, email);

	            try (ResultSet rs = ps.executeQuery()) {
	                return rs.next();
	            }
	        }
	    }

	    // Convert ResultSet to User object
	    private User mapUser(ResultSet rs) throws SQLException {

	        User user = new User();

	        user.setUserId(rs.getInt("USER_ID"));
	        user.setName(rs.getString("NAME"));
	        user.setEmail(rs.getString("EMAIL"));
	        user.setPassword(rs.getString("PASSWORD"));
	        user.setRole(rs.getString("ROLE"));
	        user.setCreatedAt(rs.getTimestamp("CREATED_AT"));

	        return user;
	    }
	}
