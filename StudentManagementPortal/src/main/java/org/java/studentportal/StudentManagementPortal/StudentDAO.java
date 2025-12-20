package org.java.studentportal.StudentManagementPortal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

	// Called from RegisterHandler.
	public void saveStudent(Student student) {

		String insertQuery = "INSERT INTO students"
				+ "(student_id, first_name, last_name, email, phone, course, gender)" + "VALUES (?, ?, ?, ?, ?, ?, ?)";

		try {
			Connection connetion = DBConnection.getDBConnection();
			PreparedStatement preparedStatement = connetion.prepareStatement(insertQuery);

			preparedStatement.setInt(1, student.getStudentId());
			preparedStatement.setString(2, student.getFirstName());
			preparedStatement.setString(3, student.getLastName());
			preparedStatement.setString(4, student.getEmail());
			preparedStatement.setString(5, student.getPhone());
			preparedStatement.setString(6, student.getCourse());
			preparedStatement.setString(7, student.getGender());

			preparedStatement.executeUpdate();

		} catch (Exception e) {
			System.out.println(e);
		}
	}

	// select query
	// Called from ViewStudentsHandler
	public List<Student> getStudentRecord() {

		List<Student> studentList = new ArrayList<>();

		String sqlQuery = "select * from students";

		try {

			Connection connetion = DBConnection.getDBConnection();
			PreparedStatement prepareStatement = connetion.prepareStatement(sqlQuery);
			ResultSet queryResult = prepareStatement.executeQuery();

			while (queryResult.next()) {

				// SQL columns- student_id , first_name , last_name , email , phone , course ,
				// gender

				Student student = new Student(queryResult.getInt("student_id"), queryResult.getString("first_name"),
						queryResult.getString("last_name"), queryResult.getString("email"),
						queryResult.getString("phone"), queryResult.getString("course"),
						queryResult.getString("gender"));

				studentList.add(student);
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return studentList;

	}

}
