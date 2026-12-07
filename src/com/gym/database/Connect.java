package com.gym.database;

import java.sql.Connection;
import java.sql.DriverManager;
public class Connect {


    private static Connection con = null;

    public static Connection getConnection() {
    	String url="jdbc:mysql://localhost:3306/student_app";
    	String user="root";
    	String password="ganavi";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Loading and registering Driver class");
            con = DriverManager.getConnection(url,user,password);

            System.out.println("Database connected successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}

