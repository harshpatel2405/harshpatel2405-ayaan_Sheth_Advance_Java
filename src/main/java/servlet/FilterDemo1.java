package servlet;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter("/filterCheck")
//@WebFilter(urlPatterns = { "/login.jsp", "/dashboard.html", "/SecureServlet" })
//Intercepts only these three exact files

public class FilterDemo1 implements Filter{

	@Override
	public void doFilter(ServletRequest arg0, ServletResponse arg1, FilterChain arg2)
			throws IOException, ServletException {
		
HttpSession hs = ((HttpServletRequest) arg0).getSession(false);
		
		if(hs == null)
		{
			System.out.println("User not logged in ");
			
			((HttpServletResponse)arg1).sendRedirect("/HTML/LoginSession.html");
		}else
		{
			
		
		System.out.println("User is Logged in ..  redirecting to ... filter Check");
		arg2.doFilter(arg0, arg1);
		}
	}

}
