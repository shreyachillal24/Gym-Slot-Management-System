package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	private static final String url="jdbc:mysql://localhost:3306/gym_slot_management";
	private static final String user="root";
	public static Connection getConnection() throws SQLException {
		
		String password = System.getenv("DB_PASSWORD");
		if(password == null || password.isEmpty()){
			throw new SQLException("DB_PASSWORD environment variable is not congiguried.");
			
		}
		return DriverManager.getConnection(url,user,password);
	}
}
