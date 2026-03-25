package demo.com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.*;


@WebServlet("/User_details")
public class User_details extends HttpServlet {
	private static final long serialVersionUID = 1L;

    
    public User_details() 
    {
      
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
	{
		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String age = request.getParameter("age");

		out.println("<html>");
		out.println("<body>");

		out.println("<h2>User Details Submitted Successfully</h2>");

		out.println("<p><b>Name:</b> " + name + "</p>");
		out.println("<p><b>Email:</b> " + email + "</p>");
		out.println("<p><b>Age:</b> " + age + "</p>");

		out.println("</body>");
		out.println("</html>");
		//doGet(request, response);
		}
		
	}


