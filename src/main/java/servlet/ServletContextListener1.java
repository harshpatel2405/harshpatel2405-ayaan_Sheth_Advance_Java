package servlet;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;


@WebListener
public class ServletContextListener1 implements ServletContextListener{
	public void contextInitialized(ServletContextEvent e)
	{
		System.out.println("Application Started .. ");
	}
	
	public void contextDestroyed(ServletContextEvent e)
	{
		System.out.println("Application Destroyed .. ");
	}
}
                                                                                                                                                                                                                                                                        