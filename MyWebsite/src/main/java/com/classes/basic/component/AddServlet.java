package com.classes.basic.component;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.http.HttpServlet;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AddServlet extends HttpServlet{
	public void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
		res.setContentType("text/html");
		PrintWriter out = res.getWriter();
//		out.println("<html>");
//		out.println("<body>");
//		out.println("<h1>First Example</h1>");
//		out.println("<a href='index.html'>Home</a>");
//		out.println("</body>");
//		out.println("</html>");
		
		Integer num1= Integer.parseInt(req.getParameter("num"));
		for(int i=1;i<=10;i++) {
			out.println(num1 + "x" + i+"="+num1*i+"<br>");
		}
		out.println("<hr><br>");
		out.println("<a href='index.html'>Back</a>");
		
		
	}
}
