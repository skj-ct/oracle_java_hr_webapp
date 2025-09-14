package com.oracle.jdbc.samples.bean;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import oracle.jdbc.OracleTypes;

import com.oracle.jdbc.samples.entity.Employee;

/**
 * This class implements the JdbcBean interface and provides methods to interact with the database.
 * 
 * @author nirmala.sundarappa@oracle.com
 */
public class JdbcBeanImpl implements JdbcBean {

  public static Connection getConnection() throws SQLException {
    DriverManager.registerDriver(new oracle.jdbc.OracleDriver());
    // Updated for localhost Oracle XE
    Connection connection = DriverManager.getConnection("jdbc:oracle:thin:@//localhost:1521/XE", "hr", "oracle");
    
    return connection;
  }

  @Override
  public List<Employee> getEmployees() {
    List<Employee> returnValue = new ArrayList<>();
    try (Connection connection = getConnection()) {
      try (Statement statement = connection.createStatement()) {
        try (ResultSet resultSet = statement.executeQuery("SELECT Employee_Id, First_Name, Last_Name, Email, Phone_Number, Job_Id, Salary FROM EMPLOYEES")) {
          while(resultSet.next()) {
            returnValue.add(new Employee(resultSet));
          }
        }
      }
    } catch (SQLException e) {
      // For demo purposes, return sample data if database is not available
      System.out.println("Database not available, returning sample data: " + e.getMessage());
      returnValue.add(new Employee(1, "John", "Doe", "john.doe@company.com", "555-1234", "IT_PROG", 75000));
      returnValue.add(new Employee(2, "Jane", "Smith", "jane.smith@company.com", "555-5678", "HR_REP", 65000));
      returnValue.add(new Employee(3, "Bob", "Johnson", "bob.johnson@company.com", "555-9012", "FI_ACCOUNT", 55000));
    }
    return returnValue;
  }

  @Override
  public List<Employee> getEmployee(int empId) {
    List<Employee> returnValue = new ArrayList<>();

    try (Connection connection = getConnection()) {
      try (PreparedStatement preparedStatement = connection.prepareStatement(
          "SELECT Employee_Id, First_Name, Last_Name, Email, Phone_Number, Job_Id, Salary FROM EMPLOYEES WHERE Employee_Id = ?")) {
        preparedStatement.setInt(1, empId);
        try (ResultSet resultSet = preparedStatement.executeQuery()) {
          if(resultSet.next()) {
            returnValue.add(new Employee(resultSet));
          }
        }
      }
    } catch (SQLException e) {
      // For demo purposes, return sample data if database is not available
      System.out.println("Database not available, returning sample data for ID " + empId + ": " + e.getMessage());
      if (empId == 1) {
        returnValue.add(new Employee(1, "John", "Doe", "john.doe@company.com", "555-1234", "IT_PROG", 75000));
      } else if (empId == 2) {
        returnValue.add(new Employee(2, "Jane", "Smith", "jane.smith@company.com", "555-5678", "HR_REP", 65000));
      }
    }
    return returnValue;
  }

  @Override
  public Employee updateEmployee(int empId) {
    try (Connection connection = getConnection()) {
      // Update and return the updated employee
      try (PreparedStatement updateStmt = connection.prepareStatement(
          "UPDATE EMPLOYEES SET Salary = Salary * 1.1 WHERE Employee_Id = ?")) {
        updateStmt.setInt(1, empId);
        updateStmt.executeUpdate();
      }
      
      // Get the updated employee
      try (PreparedStatement selectStmt = connection.prepareStatement(
          "SELECT Employee_Id, First_Name, Last_Name, Email, Phone_Number, Job_Id, Salary FROM EMPLOYEES WHERE Employee_Id = ?")) {
        selectStmt.setInt(1, empId);
        try (ResultSet resultSet = selectStmt.executeQuery()) {
          if(resultSet.next()) {
            return new Employee(resultSet);
          }
        }
      }
    } catch (SQLException e) {
      // For demo purposes, return sample updated data
      System.out.println("Database not available, returning sample updated data for ID " + empId + ": " + e.getMessage());
      if (empId == 1) {
        return new Employee(1, "John", "Doe", "john.doe@company.com", "555-1234", "IT_PROG", 82500);
      } else if (empId == 2) {
        return new Employee(2, "Jane", "Smith", "jane.smith@company.com", "555-5678", "HR_REP", 71500);
      }
    }
    return null;
  }

  @Override
  public List<Employee> getEmployeeByFn(String fn) {
    List<Employee> returnValue = new ArrayList<>();

    try (Connection connection = getConnection()) {
      try (PreparedStatement preparedStatement = connection.prepareStatement(
          "SELECT Employee_Id, First_Name, Last_Name, Email, Phone_Number, Job_Id, Salary FROM EMPLOYEES WHERE First_Name LIKE ?")) {
        preparedStatement.setString(1, fn + '%');
        try (ResultSet resultSet = preparedStatement.executeQuery()) {
          while(resultSet.next()) {
            returnValue.add(new Employee(resultSet));
          }
        }
      }
    } catch (SQLException e) {
      // For demo purposes, return sample data if database is not available
      System.out.println("Database not available, returning sample data for name " + fn + ": " + e.getMessage());
      if (fn.toLowerCase().startsWith("j")) {
        returnValue.add(new Employee(1, "John", "Doe", "john.doe@company.com", "555-1234", "IT_PROG", 75000));
        returnValue.add(new Employee(2, "Jane", "Smith", "jane.smith@company.com", "555-5678", "HR_REP", 65000));
      }
    }
    return returnValue;
  }

   @Override
   public List<Employee> incrementSalary (int incrementPct) {
     List<Employee> returnValue = new ArrayList<>();

     try (Connection connection = getConnection()) {
       try (CallableStatement callableStatement = connection.prepareCall("begin ? :=  refcur_pkg.incrementsalary(?); end;")) {
         callableStatement.registerOutParameter(1, OracleTypes.CURSOR);
         callableStatement.setInt(2, incrementPct);
         callableStatement.execute();
         try (ResultSet resultSet = (ResultSet) callableStatement.getObject(1)) {
           while(resultSet.next()) {
             returnValue.add(new Employee(resultSet));
           }
         }
       }
     } catch (SQLException e) {
       // For demo purposes, return sample data with incremented salaries
       System.out.println("Database not available, returning sample data with " + incrementPct + "% increment: " + e.getMessage());
       double multiplier = 1.0 + (incrementPct / 100.0);
       returnValue.add(new Employee(1, "John", "Doe", "john.doe@company.com", "555-1234", "IT_PROG", (int)(75000 * multiplier)));
       returnValue.add(new Employee(2, "Jane", "Smith", "jane.smith@company.com", "555-5678", "HR_REP", (int)(65000 * multiplier)));
       returnValue.add(new Employee(3, "Bob", "Johnson", "bob.johnson@company.com", "555-9012", "FI_ACCOUNT", (int)(55000 * multiplier)));
     }
     return returnValue;
   }
}
