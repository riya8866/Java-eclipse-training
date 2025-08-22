<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Employee Management</title>
    <style>
    body { text-align: center; font-family: Arial, sans-serif; }
	form { display: inline-block; margin: 20px auto; text-align: left; }
	button { padding: 8px 15px; margin-top: 10px; border: none; cursor: pointer; }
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
    <h2>Add New Employee</h2>
    <form action="EmployeeServlet" method="post">
        <input type="hidden" name="action" value="add"/>
        Employee No: <input type="text" name="empNo" required><br><br>
        Name: <input type="text" name="empName" required><br><br>
        Salary: <input type="text" name="empSal" required><br><br>
        <button type="submit" style="background-color:black; color:white;">Save Record</button>
    </form>
    <br>
    <form action="EmployeeServlet" method="get">
        <input type="hidden" name="action" value="fetch"/>
        <button type="submit" style="background-color:blue; color:white;">Fetch Data</button>
    </form>
    </div>
</body>
</html>
