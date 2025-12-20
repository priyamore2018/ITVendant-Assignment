package org.java.studentportal.StudentManagementPortal;

import java.io.IOException;
import java.io.*;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

public class StaticFileHandler implements HttpHandler {

	// Stores the name of the HTML file to be served.
	private final String fileName;

	// Constructor
	public StaticFileHandler(String fileName) {
		this.fileName = fileName;
	}

	@Override
	public void handle(HttpExchange exchange) throws IOException {
		// TODO Auto-generated method stub

		// try -Wraps file and stream operations to avoid server crashes
		try {

			InputStream is = getClass().getClassLoader().getResourceAsStream(fileName);

			if (is == null) {
				String error = "File not found: " + fileName;
				exchange.sendResponseHeaders(404, error.length());
				exchange.getResponseBody().write(error.getBytes());
				exchange.close();
				return;
			}

			// Reads the entire HTML file into a byte array.
			byte[] bytes = is.readAllBytes();

			// Send Success Response
			exchange.sendResponseHeaders(200, bytes.length);

			// Writes HTML content to browser
			OutputStream os = exchange.getResponseBody();

			os.write(bytes);

			os.close();

		} catch (Exception e) {
			System.out.println("StaticFileHandler File error" + e);
		}

	}

}
