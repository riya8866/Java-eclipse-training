package com.train.basic.presentation;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import com.train.basic.dao.EmployeeDao;
import com.train.basic.dao.EmployeeDaoImpl;
import com.train.basic.model.Employee;

public class TestApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EmployeeDao employeeDao = null;

        try {
            employeeDao = new EmployeeDaoImpl();
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Database connection failed.");
            e.printStackTrace();
            scanner.close();
            return;
        }

        while (true) {
            System.out.println("\n===== Employee Management Menu =====");
            System.out.println("1. Add Record");
            System.out.println("2. View All Records");
            System.out.println("3. Find Record by Employee No");
            System.out.println("4. Update Record");
            System.out.println("5. Delete Record");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter Employee No: ");
                        int empNo = scanner.nextInt();
                        scanner.nextLine(); 
                        System.out.print("Enter Employee Name: ");
                        String empName = scanner.nextLine();
                        System.out.print("Enter Employee Salary: ");
                        double empSal = scanner.nextDouble();

                        Employee newEmp = new Employee(empNo, empName, empSal);
                        System.out.println(employeeDao.addRecord(newEmp));
                        break;

                    case 2:
                        List<Employee> employees = employeeDao.findAllRecord();
                        if (employees.isEmpty()) {
                            System.out.println("No records found.");
                        } else {
                            printTableHeader();
                            for (Employee emp : employees) {
                                printEmployeeRow(emp);
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Enter Employee No to Find: ");
                        int findNo = scanner.nextInt();
                        Employee foundEmp = employeeDao.findRecord(findNo);
                        if (foundEmp != null) {
                            printTableHeader();
                            printEmployeeRow(foundEmp);
                        } else {
                            System.out.println("Employee not found.");
                        }
                        break;

                    case 4:
                        System.out.print("Enter Employee No to Update: ");
                        int updateNo = scanner.nextInt();
                        scanner.nextLine(); 
                        System.out.print("Enter New Name: ");
                        String newName = scanner.nextLine();
                        System.out.print("Enter New Salary: ");
                        double newSal = scanner.nextDouble();

                        Employee updatedEmp = new Employee(updateNo, newName, newSal);
                        System.out.println(employeeDao.updateRecord(updatedEmp));
                        break;

                    case 5:
                        System.out.print("Enter Employee No to Delete: ");
                        int deleteNo = scanner.nextInt();
                        System.out.println(employeeDao.deleteRecord(deleteNo));
                        break;

                    case 6:
                        System.out.println("Exiting application.");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (SQLException e) {
                System.out.println("Database operation failed.");
                e.printStackTrace();
            }
        }
    }

   
    private static void printTableHeader() {
        System.out.printf("%-10s %-20s %-10s%n", "EmpNo", "EmpName", "EmpSal");
        System.out.println("------------------------------------------------");
    }

    
    private static void printEmployeeRow(Employee emp) {
        System.out.printf("%-10d %-20s %-10.2f%n",
                emp.getEmpNo(), emp.getEmpName(), emp.getEmpSal());
    }
}
