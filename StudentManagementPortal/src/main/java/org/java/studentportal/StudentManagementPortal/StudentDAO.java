package org.java.studentportal.StudentManagementPortal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
	
	public static List<Student> getStudentRecord() {
		
		List<Student> studentList=new ArrayList<Student>();
		
		try {
			
			Connection connetion=DBConnection.getDBConnection();
			
			String sqlQuery="select * from students1";
			PreparedStatement prepareStatement=connetion.prepareStatement(sqlQuery);
			ResultSet queryResult=prepareStatement.executeQuery();
			
			while(queryResult.next())
			{
				//SQL columns- student_id , first_name , last_name , email , phone , course , dob , c
				
				Student student=new Student(
						queryResult.getInt("student_id"),
						queryResult.getString("first_name"),
						queryResult.getString("last_name"),
						queryResult.getString("email"),
						queryResult.getString("phone"),
						queryResult.getString("course"),
						queryResult.getDate("dob"),
						queryResult.getString("gender")
						);
				
				studentList.add(student);
			}
		
			
		
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		return studentList;
		
	}

}
