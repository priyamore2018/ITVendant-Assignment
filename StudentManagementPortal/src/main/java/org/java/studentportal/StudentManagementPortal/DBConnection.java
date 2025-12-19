package org.java.studentportal.StudentManagementPortal;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

 public static Connection getDBConnection() throws SQLException {
	 
		Connection DBconnection=DriverManager.getConnection(
				  "jdbc:postgresql://localhost:5432/school_db",
				  "postgres",
				  "admin123"
				  );
	 	return DBconnection;
	}


}
