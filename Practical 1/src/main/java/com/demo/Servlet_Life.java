package com.demo;

import jakarta.servlet.ServletException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/Servlet_Life")
public class Servlet_Life extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
  
    public Servlet_Life() {
        super();
        
    }
    public void init() throws ServletException
    {
    	
   System.out.println(" servlet is initilize init() method is called");
  
   
    }

	
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{ 
		
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		out.println("<h2>servlet lifecycle demonstration</h2>");
		 out.println("<h2> Service Method Executed</h2>");	
		
	}

	public void destroy()
	{
		
		System.out.println("server destroy method called");
	}
	
	

}
