<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.train.basic.model.Employee" %>
<!DOCTYPE html>
<html>
<head>
    <title>Update Employee</title>
    <style>
    body { text-align: center; font-family: Arial, sans-serif; }
	form { display: inline-block; margin: 20px auto; text-align: left; }
	button { padding: 8px 15px; border: none; cursor: pointer; }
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
    <h2>Update Employee Record</h2>
    <%
        Employee emp = (Employee) request.getAttribute("employee");
        if (emp != null) {
    %>
    <form action="EmployeeServlet" method="post">
        <input type="hidden" name="action" value="update"/>
        Employee No: <input type="text" name="empNo" value="<%= emp.getEmpNo() %>" readonly><br><br>
        Name: <input type="text" name="empName" value="<%= emp.getEmpName() %>" required><br><br>
        Salary: <input type="text" name="empSal" value="<%= emp.getEmpSal() %>" required><br><br>
        <button type="submit" style="background-color:green; color:white;">Update Record</button>
    </form>
    <% } %>
    </div>
</body>
</html>
