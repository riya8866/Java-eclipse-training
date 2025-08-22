package com.trainings.mvc.view;
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/welcome")
public class WelcomeView extends HttpServlet{
	public void doGet(HttpServletRequest req, HttpServletResponse res)  throws ServletException, IOException{
		res.setContentType("text/html");
		PrintWriter out = res.getWriter();
		
		ServletContext sc = getServletContext(); 
		String uname=(String)sc.getAttribute("uname");
		out.println("<h1>Welcome: "+uname+"</h1>");
		
		
	}

}
