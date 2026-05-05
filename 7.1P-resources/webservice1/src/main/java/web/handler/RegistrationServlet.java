package web.handler;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class RegistrationServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {

		resp.setContentType("text/html;charset=UTF-8");

		PrintWriter writer = resp.getWriter();
		writer.println("<html>");
		writer.println("<head><title>Registration</title></head>");
		writer.println("<body>");
		writer.println("<h2>Registration page is not required for this pass task.</h2>");
		writer.println("</body>");
		writer.println("</html>");
	}
}