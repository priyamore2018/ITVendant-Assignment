package org.java.studentportal.StudentManagementPortal;

import java.io.IOException;
import java.net.InetSocketAddress;
import com.sun.net.httpserver.HttpServer;

public class StudentTestServer {

	private static final int PORT_NUMBER = 8080;
	private static final String INDEX_HTML = "index.html";
	private static final String REGISTER_HTML = "register.html";

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		HttpServer server = HttpServer.create(new InetSocketAddress(PORT_NUMBER), 0);

		server.createContext("/", new StaticFileHandler(INDEX_HTML));

		server.createContext("/register.html", new StaticFileHandler(REGISTER_HTML));

		server.createContext("/register", new RegisterHandler());

		server.createContext("/view_students", new ViewStudentsHandler());

		server.setExecutor(null);

		server.start();

		System.out.println("Server started at http://localhost:" + PORT_NUMBER);

	}
}
