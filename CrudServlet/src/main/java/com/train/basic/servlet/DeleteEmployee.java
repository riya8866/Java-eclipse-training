package com.train.basic.servlet;

import com.train.basic.dao.EmployeeDao;
import com.train.basic.dao.EmployeeDaoImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/delete")
public class DeleteEmployee extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        PrintWriter out = response.getWriter();
        response.setContentType("text/html");
        out.println("<form action='delete' method='post'>");
        out.println("Enter Emp No to Delete: <input type='text' name='empNo' required><br>");
        out.println("<input type='submit' value='Delete Employee'>");
        out.println("</form>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int empNo = Integer.parseInt(request.getParameter("empNo"));

        try {
            EmployeeDao dao = new EmployeeDaoImpl();
            String result = dao.deleteRecord(empNo);

            response.setContentType("text/html");
            PrintWriter out = response.getWriter();
            out.println("<p>" + result + "</p>");
            out.println("<a href='home'>Back to Home</a>");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
