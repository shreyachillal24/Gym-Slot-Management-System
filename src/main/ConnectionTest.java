package main;

import java.sql.Connection;
import java.sql.SQLException;

import util.DBConnection;

public class ConnectionTest {

	public static void main(String[] args) {
		try (Connection con = DBConnection.getConnection()) {

            if (con != null && !con.isClosed()) {
                System.out.println(
                    "JDBC CONNECTION SUCCESSFUL!"
                );

                System.out.println(
                    "Database: " +
                    con.getCatalog()
                );
            }

        } catch (SQLException e) {

            System.out.println(
                "JDBC CONNECTION FAILED!"
            );

            e.printStackTrace();
        }

	}

}
