package ro.emanuel.bib.helpers;

import java.sql.*;
import java.util.*;

public class DBHelper {
	
	private static Connection conn;

	public static Connection getConnection() throws SQLException {

		if (conn == null ||conn.isClosed()) {
			Properties connectionProps = new Properties();
			connectionProps.put("user", "root");
			connectionProps.put("password", "");
			
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/oop2025", connectionProps);
		}
		return conn;
	}

	public static void closeConnection() {
		try {
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
