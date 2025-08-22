package com.train.basic.dao;

import java.sql.SQLException;
import java.util.List;
import com.train.basic.model.Employee;

public interface EmployeeDao {
    String addRecord(Employee employee) throws SQLException;
    List<Employee> findAllRecord() throws SQLException;
    String deleteRecord(int empNo) throws SQLException;
    String updateRecord(Employee employee) throws SQLException;
    Employee findRecord(int empNo) throws SQLException;
}
