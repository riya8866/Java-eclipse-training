package com.trainings.mvc.middleware;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;

@WebFilter("/userController")
public class MyFilter implements Filter{
	
	@Override
	public void doFilter(ServletRequest req, ServletResponse res, FilterChain fc) throws IOException, ServletException{
		System.out.println("Filter In");
		
		res.setContentType("text/html");
		PrintWriter out = res.getWriter();
		
		String userPassword=req.getParameter("userPassword");
		if(userPassword.length()<3 || userPassword.length()>6) {
			out.println("<h1>check your length</h1>");
			RequestDispatcher rd = req.getRequestDispatcher("error");
			//rd.forward(req, res);
			rd.include(req, res);
		}
		else {
			fc.doFilter(req,res);        //if filter is passes then move forward or return back to login page
			System.out.println("Filter Out");

		}
		

	}

}
