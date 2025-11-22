package com.interviewcodebuffer.jpaexploration.service;

import com.interviewcodebuffer.jpaexploration.model.Employee;

import java.util.List;

public interface EmployeeService {
    Employee createEmployee(Employee employee);


    List<Employee> getAllEmployee();

    Employee getEmployeeById(int employeeId);

    String deleteEmployeeById(int employeeId);
}
