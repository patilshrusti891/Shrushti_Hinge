package demo.com;

import jakarta.servlet.ServletException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.*;

@WebServlet("/User_servlet")
public class User_servlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public User_servlet() 
    {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		
		String Name=request.getParameter("Name");
		String Email=request.getParameter("Email");
		String Age=request.getParameter("Age");
		
		PrintWriter out=response.getWriter();
		out.println("<html><body bgcolor=skyblue>");
		out.println("<h1>User Details</h1>");
		out.println("Name-"+Name+"<br><br>");
		out.println("Email-"+Email+"<br><br>");
		out.println("Age-"+Age+"<br>");
		out.println("</body></html>");
	}

}
