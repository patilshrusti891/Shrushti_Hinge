package demo.com;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet implementation class SServlet_lYF
 */
@WebServlet("/SServlet_lYF")
public class SServlet_lYF extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public SServlet_lYF() {
        super();
        // TODO Auto-generated constructor stub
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

	
	public
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
