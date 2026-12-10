package service;
import java.sql.SQLException;
import java.util.Optional;
import dao.UserDAO;
import model.User;
public class AuthService {
	private final UserDAO userDAO = new UserDAO();

	    // MEMBER SIGNUP
	    public boolean signup(
	            String name, String email, String password)
	            throws SQLException {

	        // Validate input
	        if (name == null || name.trim().isEmpty()
	                || email == null || email.trim().isEmpty()
	                || password == null || password.isEmpty()) {

	            throw new IllegalArgumentException(
	                    "All fields are required.");
	        }

	        name = name.trim();
	        email = email.trim().toLowerCase();

	        // Check duplicate email
	        if (userDAO.emailExists(email)) {
	            throw new IllegalArgumentException(
	                    "Email already registered.");
	        }

	        // Public signup always creates MEMBER
	        User user = new User(
	                name,
	                email,
	                password,
	                "MEMBER"
	        );

	        return userDAO.register(user);
	    }

	    // MEMBER LOGIN
	    public Optional<User> login(
	            String email, String password)
	            throws SQLException {

	        if (email == null || password == null) {
	            return Optional.empty();
	        }

	        // Find user using email
	        Optional<User> result =
	                userDAO.findByEmail(
	                        email.trim().toLowerCase());

	        if (result.isPresent()) {

	            User user = result.get();

	            // Check password
	            if (user.getPassword().equals(password)
	                    && "MEMBER".equals(user.getRole())) {

	                return Optional.of(user);
	            }
	        }

	        return Optional.empty();
	    }

	    // ADMIN LOGIN
	    public Optional<User> adminLogin(
	            String email, String password)
	            throws SQLException {

	        if (email == null || password == null) {
	            return Optional.empty();
	        }

	        Optional<User> result =
	                userDAO.findByEmail(
	                        email.trim().toLowerCase());

	        if (result.isPresent()) {

	            User user = result.get();

	            if (user.getPassword().equals(password)
	                    && "ADMIN".equals(user.getRole())) {

	                return Optional.of(user);
	            }
	        }

	        return Optional.empty();
	    }

	    // CREATE ADMIN ACCOUNT
	    public boolean createAdminAccount(
	            String name, String email, String password)
	            throws SQLException {

	        if (name == null || name.trim().isEmpty()
	                || email == null || email.trim().isEmpty()
	                || password == null || password.isEmpty()) {

	            throw new IllegalArgumentException(
	                    "All fields are required.");
	        }

	        name = name.trim();
	        email = email.trim().toLowerCase();

	        if (userDAO.emailExists(email)) {
	            throw new IllegalArgumentException(
	                    "Email already registered.");
	        }

	        User admin = new User(
	                name,
	                email,
	                password,
	                "ADMIN"
	        );

	        return userDAO.register(admin);
	    }
	}

