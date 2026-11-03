package com.shu.library.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
	
	public static final String URL = "jdbc:mysql://localhost:3306/library_db";
	public static final String USERNAME = "root";
	public static final String PASSWORD = "buffy";
	
	public static Connection requestConnection() throws SQLException {
		
		return DriverManager.getConnection(URL, USERNAME, PASSWORD);
	}
}
