<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.train.basic.model.Employee" %>
<!DOCTYPE html>
<html>
<head>
    <title>Employee Records</title>
    <style>
    body { text-align: center; font-family: Arial, sans-serif; }
	table { margin: 20px auto; border-collapse: collapse; }
	table, th, td { border: 1px solid black; padding: 10px; }
	th { background-color: #f2f2f2; }
	a {
    padding: 5px 10px;
    text-decoration: none;
    color: white;
    border-radius: 3px;
    background-color: blue;   /* Add this line */
    display: inline-block;    /* Makes padding work properly */
	}
    .page-container {
    border: 3px solid black;   
    width: 80%;               
    margin: 30px auto;         
    padding: 20px;            
    box-sizing: border-box;
    background-color: #fff;   
	}
    </style>
</head>
<body>
<div class="page-container">
    <h2>Employee Records</h2>
    
    <a href="index.jsp" 
       style="background-color:black; color:white; padding:8px 15px; 
              text-decoration:none; border-radius:3px; display:inline-block; margin-bottom:15px;">
       + Add Record
    </a>
    
    <table border="1" cellpadding="10">
        <tr>
            <th>No</th>
            <th>Name</th>
            <th>Salary</th>
            <th>Remove</th>
            <th>Modify</th>
        </tr>
        <%
            List<Employee> list = (List<Employee>) request.getAttribute("employeeList");
            if (list != null) {
                for (Employee e : list) {
        %>
        <tr>
            <td><%= e.getEmpNo() %></td>
            <td><%= e.getEmpName() %></td>
            <td><%= e.getEmpSal() %></td>
            <td>
                <a href="EmployeeServlet?action=delete&empNo=<%= e.getEmpNo() %>" 
                   style="color:white; background-color:red; padding:5px; text-decoration:none;">Delete</a>
            </td>
            <td>
                <a href="EmployeeServlet?action=edit&empNo=<%= e.getEmpNo() %>" 
                   style="color:white; background-color:green; padding:5px; text-decoration:none;">Update</a>
            </td>
        </tr>
        <%
                }
            }
        %>
    </table>
    <br>
    <a href="index.jsp">Back</a>
    </div>
</body>
</html>
