package org.java.studentportal.StudentManagementPortal;

import java.util.Date;

public class Student {
	
	// Declare variables as private
	//variables -  studentId  firstName  lastName  email  phone  course  dob  gender
	
	private int studentId;
	private String firstName;
	private String lastName;
	private String email;
	private String phone;
	private String course;
	private Date dob;
	private String gender;

	
	//Declare constructor
	Student(int studentId, String firstName, String lastName, String email, String phone, String course, Date dob, String gender){
		this.studentId=studentId ;
		this.firstName=firstName ;
		this.lastName=lastName;
		this.email=email;
		this.phone=phone;
		this.course=course;
		this.dob=dob;
		this.gender=gender;
	}
	

	//studentId getters/setters
	public int getStudentId() {
		return studentId;
	}
	
	public void setStudentId(int studentId) {
		this.studentId=studentId;
	}
	
	//firstName getters/setters
	public String getFirstName() {
		return firstName;
	}
	
	public void setFirstName(String firstName) {
		this.firstName=firstName;
	}
	
	//lastName getters/setters
	public String getLastName() {
		return lastName;
	}
	
	public void setLastName(String lastName) {
		this.lastName=lastName;
	}
	
	//email getters/setters
	public String getEmail() {
		return email;
	}
	
	public void setEmail(String email) {
		this.email=email;
	}
	
	//phone getters/setters
	public String getPhone() {
		return phone;
	}
	
	public void setPhone(String phone) {
		this.phone=phone;
	}
	
	//course getters/setters
	public String getCourse() {
		return course;
	}
	
	public void setCourse(String course) {
		this.course=course;
	}
	
	//dob getters/setters
	public Date getDob() {
		return dob;
	}
	
	public void setDob(Date dob) {
		this.dob=dob;
	}
	
	//gender getters/setters
	public String getGender() {
		return gender;
	}
	
	public void setGender(String gender) {
		this.gender=gender;
	}

	public void display() {
		

		System.out.println("studentId = "+studentId);
		System.out.println("firstName = "+firstName);
		System.out.println("lastName = "+lastName);
		System.out.println("email = "+email);
		System.out.println("phone = "+phone);
		System.out.println("course = "+course);
		System.out.println("dob = "+dob);
		System.out.println("gender = "+gender);
	}
	
	
}