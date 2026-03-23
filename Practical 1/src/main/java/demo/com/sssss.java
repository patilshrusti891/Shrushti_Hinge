package demo.com;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/sssss")
public class sssss extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public sssss() {
        super();
        // TODO Auto-generated constructor stub
    }

	/
	public void init(ServletConfig config) throws ServletException {
		 System.out.println(" servlet is initilize init() method is called");
	}

	/**
	 * @see Servlet#destroy()
	 */
	

	/**
	 * @see HttpServlet#service(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		out.println("<h2>servlet lifecycle demonstration</h2>");
		out.println("<h2> Service Method Executed</h2>");
	}
	public void destroy() {
		System.out.println(" destroy() method is called");
	}

}
