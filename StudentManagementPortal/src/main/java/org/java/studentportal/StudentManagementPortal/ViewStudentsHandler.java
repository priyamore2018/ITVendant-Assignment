package org.java.studentportal.StudentManagementPortal;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

public class ViewStudentsHandler implements HttpHandler {

	//Automatically called when /view_students is requested.
	@Override
	public void handle(HttpExchange exchange) throws IOException {
		// TODO Auto-generated method stub
		
		try {
			StudentDAO studentDAO = new StudentDAO();
			
			List<Student> students= studentDAO.getStudentRecord();
	

			
			   StringBuilder html = new StringBuilder("<html> <head><title>Students</title></head> "
			   		+ "<body><h2>Student List</h2> "
			   		+ "<table border='1'>"
			   		+ "<tr><th>ID</th>"
			   		+ "<th>FirstName</th>"
			   		+ "<th>LastName</th>"
			   		+ "<th>Email</th>"
			   		+ "<th>phone</th>"
			   		+"<th>course</th>"
			   		+"<th>gender</th>"
			   		+ "</tr>");
		           

			   //Iterates over all students retrieved from the database.
			   for (Student s : students) {
				   //Add Table Rows //Dynamically generates one HTML table row per student.
	                html.append("<tr>")
	                	.append("<td>").append(s.getStudentId()).append("</td>")
	                    .append("<td>").append(s.getFirstName()).append("</td>")
	                    .append("<td>").append(s.getLastName()).append("</td>")
	                    .append("<td>").append(s.getEmail()).append("</td>")
	                    .append("<td>").append(s.getPhone()).append("</td>")
	                    .append("<td>").append(s.getCourse()).append("</td>")
	                    .append("<td>").append(s.getGender()).append("</td>")
	                    .append("</tr>");
	            }
		            		
			   html.append("</table><br><a href=\"/\">Back</a></body></html> ");
			   
			   //Converts HTML text into bytes.
			   byte[] response = html.toString().getBytes(StandardCharsets.UTF_8);
			   
			 
	            exchange.sendResponseHeaders(200, response.length);
	            
	            
	            //Sends the generated HTML to the client.
	       
			   try (OutputStream os = exchange.getResponseBody()) {
	                os.write(response);
	            }

	        } catch (Exception e) {
	        	System.out.println("ViewStudentsHandler Class" + e);
	        
		                
		                
		            
		          
	        }
	

		 
	}

}


