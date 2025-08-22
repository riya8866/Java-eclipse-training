package com.train.basic.servlet;

import com.train.basic.dao.EmployeeDao;
import com.train.basic.dao.EmployeeDaoImpl;
import com.train.basic.model.Employee;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/view")
public class ViewEmployee extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            EmployeeDao dao = new EmployeeDaoImpl();
            List<Employee> employees = dao.findAllRecord();

            response.setContentType("text/html");
            PrintWriter out = response.getWriter();

            out.println("<h2>Employee List</h2>");
            out.println("<table border='1' cellspacing='0' cellpadding='8'>");
            out.println("<tr><th>EmpNo</th><th>Name</th><th>Salary</th></tr>");

            for (Employee emp : employees) {
                out.println("<tr>");
                out.println("<td>" + emp.getEmpNo() + "</td>");
                out.println("<td>" + emp.getEmpName() + "</td>");
                out.println("<td>" + emp.getEmpSal() + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");

            out.println("<br><a href='index.html' " +
                    "style='display:inline-block; background-color:#d3d3d3; color:black; " +
                    "padding:8px 16px; text-decoration:none; border-radius:5px;'>Back to Home</a>");

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
