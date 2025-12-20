package org.java.studentportal.StudentManagementPortal;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.InputStream;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

//RegisterHandler class handles /register HTTP requests.
public class RegisterHandler implements HttpHandler {

	@Override
	public void handle(HttpExchange exchange) throws IOException {

		try {

			if (!"POST".equalsIgnoreCase(exchange.getRequestMethod())) {
				exchange.sendResponseHeaders(405, -1);
				return;
			}

			// Read form data register.html
			InputStream is = exchange.getRequestBody();

			String body = new String(is.readAllBytes(), StandardCharsets.UTF_8);

			/*
			 * Example body content:
			 * studentId=101&firstName=John&lastName=Doe&email=john%40mail.com
			 */

			// Converts raw form text into a structured map.
			Map<String, String> params = parseFormData(body);

			// Extract Form Fields : [Note:Field names must match the name attribute in
			// HTML.]
			// Reads each HTML form field.
			String studentIdStr = params.get("studentId");
			int studentId = Integer.parseInt(studentIdStr);
			String firstName = params.get("firstName");
			String lastName = params.get("lastName");
			String email = params.get("email");
			String phoneNo = params.get("phoneNo");
			String course = params.get("course");
			String gender = params.get("gender");

			// DEBUG (optional – remove later)
			// System.out.println("Received: " + firstName + ", " + email);
			System.out.println("Received: " + studentId + ", " + firstName + ", " + lastName + ", " + email + ", "
					+ phoneNo + course + ", " + gender);

			// passing html data by creating student object
			Student student = new Student();// Creates a Java object to represent a student.

			// Transfers data from the HTML form into the Java object.
			student.setStudentId(studentId);
			student.setFirstName(firstName);
			student.setLastName(lastName);
			student.setEmail(email);
			student.setPhone(phoneNo);
			student.setCourse(course);
			student.setGender(gender);

			// Save to DB
			StudentDAO dao = new StudentDAO();
			dao.saveStudent(student);

			// REDIRECT (SUCCESS)
			exchange.getResponseHeaders().add("Location", "/view_students"); // Browser automatically loads
																				// /view_students
			exchange.sendResponseHeaders(302, -1); // 302 → HTTP Redirect

		} catch (Exception e) {
			e.printStackTrace(); // VERY IMPORTANT

			// Displays error message in browser
			String error = "Registration failed";
			exchange.sendResponseHeaders(500, error.length());// Sends 500 Internal Server Error
			exchange.getResponseBody().write(error.getBytes());
			exchange.close();
		}
	}

	private Map<String, String> parseFormData(String formData) throws IOException {

		// formData: studentId=101&firstName=John&lastName=Doe&email=john%40mail.com

		// Creates a map for storing form values.
		Map<String, String> map = new HashMap<>();

		System.out.println(formData); // Prints raw form data for debugging.

		for (String pair : formData.split("&")) // Splits form data into key-value pairs:
		/*
		 * studentId=101 email=john%40mail.com
		 */
		{
			String[] keyValue = pair.split("="); // Separates key and value.

			// Decodes URL-encoded characters:
			String key = URLDecoder.decode(keyValue[0], "UTF-8");
			String value = URLDecoder.decode(keyValue[1], "UTF-8");
			/*
			 * Decodes URL-encoded characters: %40 → @ + → space
			 */

			map.put(key, value); // Stores decoded values in the map.
		}
		return map; // Returns parsed form data to handle().
	}
}
