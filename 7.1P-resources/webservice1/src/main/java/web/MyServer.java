package web;

import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.servlet.ServletContextHandler;

public class MyServer {

	public static final int PORT = 8082;

	public static void main(String[] args) throws Exception {
		Server server = new Server(PORT);

		ServletContextHandler context = new ServletContextHandler(ServletContextHandler.SESSIONS);
		context.setContextPath("/");

		server.setHandler(context);

		context.addServlet("web.handler.WelcomeServlet", "/");
		context.addServlet("web.handler.LoginServlet", "/login");
		context.addServlet("web.handler.RegistrationServlet", "/reg");

		server.start();

		System.out.println("Server started at http://127.0.0.1:" + PORT);
		System.out.println("Keep this running before Selenium test.");

		server.join();
	}
}