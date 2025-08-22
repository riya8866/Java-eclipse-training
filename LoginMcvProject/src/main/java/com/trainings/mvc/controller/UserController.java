package com.trainings.mvc.controller;
import com.trainings.mvc.model.User;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.trainings.mvc.dao.UserDao;
import com.trainings.mvc.dao.UserDaoImpl;


@WebServlet("/userController")
public class UserController  extends HttpServlet{
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
		res.setContentType("text.html");
		PrintWriter out=res.getWriter();
		
		String userName=req.getParameter("userName");
		String userPassword=req.getParameter("userPassword");
		
		User user=new User();
		user.setUserName(userName);
		user.setUserPassword(userPassword);
		
		try {
			UserDao userDao = new UserDaoImpl();
			Boolean response = userDao.validate(user);
			if(response==true) {
				ServletContext sc =  getServletContext();
				//session traking: login-logout-->to get username on login
				sc.setAttribute("uname",userName);
				res.sendRedirect("welcome");
//				res.sendRedirect("http:///www.yahoo.com");
			}
			else {
				res.sendRedirect("error");
				
			}
		}
		catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		
		
	}

}
