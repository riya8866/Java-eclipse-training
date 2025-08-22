package com.train.basic.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import com.train.basic.model.Employee;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDaoImpl implements EmployeeDao {
    private Connection connection;
    private String sql;
    private PreparedStatement preparedStatement;
    private ResultSet resultSet;

    public EmployeeDaoImpl() throws ClassNotFoundException, SQLException {
        String driverName = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/trainings";
        String userName = "root";
        String userPassword = "riya123";
        Class.forName(driverName);
        connection = DriverManager.getConnection(url, userName, userPassword);
    }

    @Override
    public String addRecord(Employee employee) throws SQLException {
        sql = "INSERT INTO employee VALUES(?,?,?)";
        preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1, employee.getEmpNo());
        preparedStatement.setString(2, employee.getEmpName());
        preparedStatement.setDouble(3, employee.getEmpSal());
        int count = preparedStatement.executeUpdate();
        return count + " record added";
    }

    @Override
    public List<Employee> findAllRecord() throws SQLException {
        sql = "SELECT * FROM employee";
        preparedStatement = connection.prepareStatement(sql);
        resultSet = preparedStatement.executeQuery();
        List<Employee> list = new ArrayList<>();
        while (resultSet.next()) {
            Employee employee = new Employee();
            employee.setEmpNo(resultSet.getInt(1));
            employee.setEmpName(resultSet.getString(2));
            employee.setEmpSal(resultSet.getDouble(3));
            list.add(employee);
        }
        return list;
    }

    @Override
    public String deleteRecord(int empNo) throws SQLException {
        sql = "DELETE FROM employee WHERE empNo = ?";
        preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1, empNo);
        int count = preparedStatement.executeUpdate();
        return count + " record deleted";
    }

    @Override
    public String updateRecord(Employee employee) throws SQLException {
        sql = "UPDATE employee SET empName = ?, empSal = ? WHERE empNo = ?";
        preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setString(1, employee.getEmpName());
        preparedStatement.setDouble(2, employee.getEmpSal());
        preparedStatement.setInt(3, employee.getEmpNo());
        int count = preparedStatement.executeUpdate();
        return count + " record updated";
    }

    @Override
    public Employee findRecord(int empNo) throws SQLException {
        sql = "SELECT * FROM employee WHERE empNo = ?";
        preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1, empNo);
        resultSet = preparedStatement.executeQuery();
        if (resultSet.next()) {
            Employee employee = new Employee();
            employee.setEmpNo(resultSet.getInt(1));
            employee.setEmpName(resultSet.getString(2));
            employee.setEmpSal(resultSet.getDouble(3));
            return employee;
        }
        return null;
    }
}
