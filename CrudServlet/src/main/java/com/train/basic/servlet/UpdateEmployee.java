package com.train.basic.servlet;

import com.train.basic.dao.EmployeeDao;
import com.train.basic.dao.EmployeeDaoImpl;
import com.train.basic.model.Employee;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/update")
public class UpdateEmployee extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        PrintWriter out = response.getWriter();
        response.setContentType("text/html");
        out.println("<form action='update' method='post'>");
        out.println("Emp No: <input type='text' name='empNo' required><br>");
        out.println("New Name: <input type='text' name='empName' required><br>");
        out.println("New Salary: <input type='text' name='empSal' required><br>");
        out.println("<input type='submit' value='Update Employee'>");
        out.println("</form>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int empNo = Integer.parseInt(request.getParameter("empNo"));
        String empName = request.getParameter("empName");
        double empSal = Double.parseDouble(request.getParameter("empSal"));

        try {
            EmployeeDao dao = new EmployeeDaoImpl();
            Employee emp = new Employee(empNo, empName, empSal);
            String result = dao.updateRecord(emp);

            response.setContentType("text/html");
            PrintWriter out = response.getWriter();
            out.println("<p>" + result + "</p>");
            out.println("<a href='home'>Back to Home</a>");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
