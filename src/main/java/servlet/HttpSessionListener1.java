package servlet;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

public class HttpSessionListener1 implements HttpSessionListener{
	public void sessionCreated(HttpSessionEvent e)
	{
		System.out.println("Session Created .. ");
	}
	
	public void sessionDestroyed(HttpSessionEvent e)
	{
		System.out.println("Session Destroyed .. ");
	}
}
