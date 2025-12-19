package org.java.studentportal.StudentManagementPortal;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestDBConnection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		try {
			Connection DBConnection=DriverManager.getConnection(
					  "jdbc:postgresql://localhost:5432/school_db",
					  "postgres",
					  "admin123"
					);
			System.out.println("Connected");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println("Not Connected");
		}
	}

}
