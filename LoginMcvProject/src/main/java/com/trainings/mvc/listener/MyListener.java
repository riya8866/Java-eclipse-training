package com.trainings.mvc.listener;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class MyListener implements ServletContextListener{
	@Override
	public void contextInitialized(ServletContextEvent sce) {
		System.out.println("Load data...");
	}
	
	@Override
	public void contextDestroyed(ServletContextEvent sce) {
		System.out.println("UnLoad data...");
	}

}
