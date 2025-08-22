package com.train.basic.servlet;

import com.train.basic.dao.EmployeeDao;
import com.train.basic.dao.EmployeeDaoImpl;
import com.train.basic.model.Employee;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/find")
public class FindEmployee extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        PrintWriter out = response.getWriter();
        response.setContentType("text/html");
        out.println("<form action='find' method='post'>");
        out.println("Enter Emp No: <input type='text' name='empNo' required><br>");
        out.println("<input type='submit' value='Find Employee'>");
        out.println("</form>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int empNo = Integer.parseInt(request.getParameter("empNo"));
        try {
            EmployeeDao dao = new EmployeeDaoImpl();
            Employee emp = dao.findRecord(empNo);

            response.setContentType("text/html");
            PrintWriter out = response.getWriter();
            if (emp != null) {
                out.println("<p>Employee Found: " + emp + "</p>");
            } else {
                out.println("<p>No employee found with empNo " + empNo + "</p>");
            }
            out.println("<a href='home'>Back to Home</a>");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
