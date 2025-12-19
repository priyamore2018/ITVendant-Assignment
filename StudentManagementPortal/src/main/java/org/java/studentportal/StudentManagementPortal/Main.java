package org.java.studentportal.StudentManagementPortal;

import java.util.Iterator;
import java.util.List;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		StudentDAO studentDAO = new StudentDAO();
		
		List<Student> studentList=studentDAO.getStudentRecord();
		
		Iterator<Student> studentData=studentList.iterator();
		
		while(studentData.hasNext())
		{
			Student student=studentData.next();
			student.display();
			System.out.println("");
		}
		
		
		
	}

}
