package servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/loginSession")
public class SessionDemo  extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		try 
		{
			String username = req.getParameter("uname");
			String Password = req.getParameter("password");
			
			if(username.equals("admin") && Password.equals("admin@123"))
			{
				HttpSession hs = req.getSession();
				
				hs.setAttribute("uname", username);
				
				
				RequestDispatcher rs = req.getRequestDispatcher("/HTML/login.html");
				rs.forward(req, res);
			}else
			{
				res.sendRedirect("/HTML/JSSignup.html");
			}
		}catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
