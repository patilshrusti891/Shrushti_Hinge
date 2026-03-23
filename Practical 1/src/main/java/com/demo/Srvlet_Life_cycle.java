package com.demo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/Srvlet_Life_cycle")
public class Srvlet_Life_cycle extends HttpServlet 
{
	public void init() throws ServletException
	{
		System.out.println("Init method called");
	}
	
	public void service(HttpServletRequest request, HttpServletResponse response) throws ServletException,IOException
	{
		System.out.println("service method called");
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		out.println("<h1>Servlet lifecycle</h1>");

	}
	
	public void destroy()
	{
		System.out.println("Destroy  method called");
	}
	

}
