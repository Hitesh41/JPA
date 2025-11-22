package com.interviewcodebuffer.jpaexploration.service;

import com.interviewcodebuffer.jpaexploration.entity.EmployeeEntity;
import com.interviewcodebuffer.jpaexploration.model.Employee;
import com.interviewcodebuffer.jpaexploration.repository.EmployeeRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    @Autowired
    private EmployeeRepository employeeRepository;
    @Override
    public Employee createEmployee(Employee employee) {
        EmployeeEntity entity= new EmployeeEntity();
        BeanUtils.copyProperties(employee,entity);
        employeeRepository.save(entity);
        BeanUtils.copyProperties(entity,employee);
        return employee;
    }

    @Override
    public List<Employee> getAllEmployee() {
        List<EmployeeEntity> employees=employeeRepository.findAll();
        List<Employee> employeesList= employees.stream().map(employeeEntity -> {
            Employee employee=new Employee();
            BeanUtils.copyProperties(employeeEntity,employee);
            return employee;
        }).collect(Collectors.toList());
        return employeesList;
    }

    @Override
    public Employee getEmployeeById(int employeeId) {
        EmployeeEntity employeeEntity=employeeRepository.findById(employeeId).get();
        Employee employee=new  Employee();
        BeanUtils.copyProperties(employeeEntity,employee);
        return employee;
    }

    @Override
    public String deleteEmployeeById(int employeeId) {
        employeeRepository.deleteById(employeeId);
        return "employee deleted with employee id "+employeeId;
    }
}
