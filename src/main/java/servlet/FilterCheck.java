package servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/filterCheck")
public class FilterCheck extends HttpServlet{
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest req , HttpServletResponse res)
	{
		HttpSession hs = req.getSession(false);
		
		System.out.println("Name : " + hs.getAttribute("uname"));
	}
}	
