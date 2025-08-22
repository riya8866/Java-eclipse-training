package com.train.basic.servlet;

import com.train.basic.dao.EmployeeDao;
import com.train.basic.dao.EmployeeDaoImpl;
import com.train.basic.model.Employee;


import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/EmployeeServlet")
public class EmployeeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private EmployeeDao dao;

    @Override
    public void init() throws ServletException {
        try {
            dao = new EmployeeDaoImpl();
        } catch (Exception e) {
            throw new ServletException("Error initializing DAO: " + e.getMessage());
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        try {
            if (action == null) {
                request.getRequestDispatcher("index.jsp").forward(request, response);
            } else {
                switch (action) {
                    case "fetch":
                        fetchRecords(request, response);
                        break;
                    case "delete":
                        deleteRecord(request, response);
                        break;
                    case "edit":
                        editRecord(request, response);
                        break;
                    default:
                        request.getRequestDispatcher("index.jsp").forward(request, response);
                        break;
                }
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        try {
            if ("add".equals(action)) {
                addRecord(request, response);
            } else if ("update".equals(action)) {
                updateRecord(request, response);
            } else {
                response.sendRedirect("index.jsp");
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    private void addRecord(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int empNo = Integer.parseInt(request.getParameter("empNo"));
        String empName = request.getParameter("empName");
        double empSal = Double.parseDouble(request.getParameter("empSal"));

        Employee employee = new Employee(empNo, empName, empSal);
        dao.addRecord(employee);
        response.sendRedirect("EmployeeServlet?action=fetch");
    }

    private void fetchRecords(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        List<Employee> employees = dao.findAllRecord();
        request.setAttribute("employeeList", employees);
        request.getRequestDispatcher("view.jsp").forward(request, response);
    }

    private void deleteRecord(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int empNo = Integer.parseInt(request.getParameter("empNo"));
        dao.deleteRecord(empNo);
        response.sendRedirect("EmployeeServlet?action=fetch");
    }

    private void editRecord(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        int empNo = Integer.parseInt(request.getParameter("empNo"));
        Employee employee = dao.findRecord(empNo);
        request.setAttribute("employee", employee);
        request.getRequestDispatcher("update.jsp").forward(request, response);
    }

    private void updateRecord(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int empNo = Integer.parseInt(request.getParameter("empNo"));
        String empName = request.getParameter("empName");
        double empSal = Double.parseDouble(request.getParameter("empSal"));

        Employee employee = new Employee(empNo, empName, empSal);
        dao.updateRecord(employee);
        response.sendRedirect("EmployeeServlet?action=fetch");
    }
}
