package servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/dashboardSession")
public class DashboardSession extends HttpServlet{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
	
		HttpSession hs = req.getSession(false);
		
		if(hs == null)
		{
			System.out.println("User not logged in ");
			
			res.sendRedirect("/HTML/LoginSession.html");
			
			
		}
		
		String username = (String)hs.getAttribute("uname");
		
		PrintWriter out = res.getWriter();
		
		out.println("<h1>"+username+"</h1>");
		
		
	}
}
